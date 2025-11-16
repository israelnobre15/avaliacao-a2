package Nfe;


public class ValidadorSchemaXml extends AbstractValidadorNFe {

    public ValidadorSchemaXml(long timeoutMillis) {
        super(timeoutMillis);
    }

    @Override
    protected Boolean executarValidacao(NFeContext contexto) {
        System.out.println("[SchemaXml] Validando schema...");

        boolean ok = !contexto.getXml().contains("SCHEMA_FAIL");
        System.out.println("[SchemaXml] Resultado: " + ok);
        return ok;
    }

    @Override
    protected String getMensagemFalhaPadrao() {
        return "Falha na validacao de schema XML.";
    }
}