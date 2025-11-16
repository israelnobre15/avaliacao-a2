package Nfe;

import java.util.*;

public class NFeContext {
    private final String xml;
    private final String chaveAcesso;

    private int contadorFalhas = 0;
    private boolean circuitOpen = false;
    private final List<String> erros = new ArrayList<>();


    private final Set<Class<? extends ValidadorNFe>> validadoresParaPular = new HashSet<>();

    private final Deque<Runnable> rollbackActions = new ArrayDeque<>();
    private boolean registroBancoEfetuado = false;

    public NFeContext(String xml, String chaveAcesso) {
        this.xml = xml;
        this.chaveAcesso = chaveAcesso;
    }

    public String getXml() {
        return xml;
    }

    public String getChaveAcesso() {
        return chaveAcesso;
    }

    public int getContadorFalhas() {
        return contadorFalhas;
    }

    public boolean isCircuitOpen() {
        return circuitOpen;
    }

    public List<String> getErros() {
        return erros;
    }

    public boolean possuiFalhas() {
        return !erros.isEmpty();
    }

    public void registrarFalha(String mensagem) {
        contadorFalhas++;
        erros.add(mensagem);

        if (!circuitOpen && contadorFalhas >= 3) {
            circuitOpen = true;
            erros.add("Circuit breaker acionado apos " + contadorFalhas + " falhas.");
        }
    }

    public void adicionarValidadorParaPular(Class<? extends ValidadorNFe> clazz) {
        validadoresParaPular.add(clazz);
    }

    public boolean devePularValidador(Class<? extends ValidadorNFe> clazz) {
        return validadoresParaPular.contains(clazz);
    }

    public void registrarRollback(Runnable acao) {
        rollbackActions.push(acao);
    }

    public void executarRollbacks() {
        while (!rollbackActions.isEmpty()) {
            try {
                rollbackActions.pop().run();
            } catch (Exception e) {
                erros.add("Erro ao executar rollback: " + e.getMessage());
            }
        }
    }


    public void registrarBanco() {
        registroBancoEfetuado = true;
        System.out.println("[Contexto] Registro provisório no 'banco' efetuado para chave " + chaveAcesso);
    }

    public void desfazerRegistroBanco() {
        if (registroBancoEfetuado) {
            System.out.println("[Contexto] Rollback no 'banco' para chave " + chaveAcesso);
            registroBancoEfetuado = false;
        }
    }
}
