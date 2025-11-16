package Nfe;

public class ValidadorBancoDados extends AbstractValidadorNFe {

    public ValidadorBancoDados(long timeoutMillis) {
        super(timeoutMillis);
    }

    @Override
    protected Boolean executarValidacao(NFeContext contexto) {
        System.out.println("[BancoDados] Verificando duplicidade...");

        boolean duplicada = contexto.getXml().contains("DUPLICADA");
        if (duplicada) {
            System.out.println("[BancoDados] NF-e duplicada!");
            return false;
        }

        contexto.registrarBanco();

        contexto.registrarRollback(() -> contexto.desfazerRegistroBanco());

        return true;
    }

    @Override
    protected String getMensagemFalhaPadrao() {
        return "Falha na validacao de banco de dados (duplicidade).";
    }
}