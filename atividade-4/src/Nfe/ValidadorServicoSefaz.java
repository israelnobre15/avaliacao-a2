package Nfe;

public class ValidadorServicoSefaz extends AbstractValidadorNFe {

    public ValidadorServicoSefaz(long timeoutMillis) {
        super(timeoutMillis);
    }

    @Override
    protected boolean deveExecutar(NFeContext contexto) {
        boolean deve = !contexto.possuiFalhas();
        System.out.println("[Sefaz] Deve executar? " + deve);
        return deve;
    }

    @Override
    protected Boolean executarValidacao(NFeContext contexto) throws Exception {
        System.out.println("[Sefaz] Chamando servico SEFAZ (dummy)...");


        if (contexto.getXml().contains("SEFAZ_TIMEOUT")) {
            Thread.sleep(3000);
        }

        boolean autorizado = !contexto.getXml().contains("SEFAZ_FAIL");
        System.out.println("[Sefaz] Autorizado? " + autorizado);
        return autorizado;
    }

    @Override
    protected String getMensagemFalhaPadrao() {
        return "Falha na consulta ao servico SEFAZ.";
    }
}