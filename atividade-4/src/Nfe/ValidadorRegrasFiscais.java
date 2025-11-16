package Nfe;

public class ValidadorRegrasFiscais extends AbstractValidadorNFe {

    public ValidadorRegrasFiscais(long timeoutMillis) {
        super(timeoutMillis);
    }

    @Override
    protected boolean deveExecutar(NFeContext contexto) {
        // Só executa se NÃO houver falhas anteriores
        boolean deve = !contexto.possuiFalhas();
        System.out.println("[RegrasFiscais] Deve executar? " + deve);
        return deve;
    }

    @Override
    protected Boolean executarValidacao(NFeContext contexto) {
        System.out.println("[RegrasFiscais] Validando regras fiscais...");
        // Dummy: se o XML contiver "FISCAL_FAIL", falha
        boolean ok = !contexto.getXml().contains("FISCAL_FAIL");
        System.out.println("[RegrasFiscais] Resultado: " + ok);
        return ok;
    }

    @Override
    protected String getMensagemFalhaPadrao() {
        return "Regras fiscais invalidas.";
    }
}