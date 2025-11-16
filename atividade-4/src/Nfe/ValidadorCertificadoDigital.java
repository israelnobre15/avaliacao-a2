package Nfe;


public class ValidadorCertificadoDigital extends AbstractValidadorNFe {

    public ValidadorCertificadoDigital(long timeoutMillis) {
        super(timeoutMillis);
    }

    @Override
    protected Boolean executarValidacao(NFeContext contexto) {
        System.out.println("[Certificado] Validando certificado digital...");

        boolean valido = !contexto.getXml().contains("CERT_FAIL");
        System.out.println("[Certificado] Certificado valido? " + valido);


        if (!valido) {
            System.out.println("[Certificado] Marcando para pular SEFAZ.");
            contexto.adicionarValidadorParaPular(ValidadorServicoSefaz.class);
        }

        return valido;
    }

    @Override
    protected String getMensagemFalhaPadrao() {
        return "Certificado digital invalido.";
    }
}