package Nfe;

import java.util.concurrent.*;

abstract class AbstractValidadorNFe implements ValidadorNFe {

    private ValidadorNFe proximo;
    private long timeoutMillis;

    protected AbstractValidadorNFe(long timeoutMillis) {
        this.timeoutMillis = timeoutMillis;
    }

    @Override
    public void setProximo(ValidadorNFe proximo) {
        this.proximo = proximo;
    }

    @Override
    public final ResultadoValidacao validar(NFeContext contexto) {

        if (contexto.isCircuitOpen()) {
            System.out.println("[" + getClass().getSimpleName() + "] Nao executado (circuit breaker aberto).");
            return finalizar(contexto);
        }

        if (contexto.devePularValidador(getClass())) {
            System.out.println("[" + getClass().getSimpleName() + "] PULADO por regra condicional.");
            return chamarProximo(contexto);
        }

        if (!deveExecutar(contexto)) {
            System.out.println("[" + getClass().getSimpleName() + "] Nao executa (regra de negocio).");
            return chamarProximo(contexto);
        }

        boolean sucesso = executarComTimeout(contexto);

        if (!sucesso) {
            contexto.registrarFalha(getMensagemFalhaPadrao());
        }

        if (contexto.isCircuitOpen()) {
            contexto.executarRollbacks();
            return ResultadoValidacao.falha(contexto.getErros());
        }

        return chamarProximo(contexto);
    }

    private ResultadoValidacao chamarProximo(NFeContext contexto) {
        if (proximo != null && !contexto.isCircuitOpen()) {
            return proximo.validar(contexto);
        }
        return finalizar(contexto);
    }

    private ResultadoValidacao finalizar(NFeContext contexto) {
        if (contexto.possuiFalhas()) {
            contexto.executarRollbacks();
            return ResultadoValidacao.falha(contexto.getErros());
        }
        return ResultadoValidacao.sucesso(contexto.getErros());
    }

    private boolean executarComTimeout(NFeContext contexto) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<Boolean> future = executor.submit(() -> executarValidacao(contexto));
            return future.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("[TIMEOUT] " + getClass().getSimpleName() + " excedeu " + timeoutMillis + " ms.");
            return false;
        } catch (Exception e) {
            System.out.println("[ERRO] " + getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        } finally {
            executor.shutdownNow();
        }
    }

    protected boolean deveExecutar(NFeContext contexto) {
        return true;
    }

    protected abstract Boolean executarValidacao(NFeContext contexto) throws Exception;

    protected abstract String getMensagemFalhaPadrao();
}
