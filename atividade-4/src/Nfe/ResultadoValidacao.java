package Nfe;

import java.util.List;

public class ResultadoValidacao {
    private final boolean sucesso;
    private final List<String> erros;

    private ResultadoValidacao(boolean sucesso, List<String> erros) {
        this.sucesso = sucesso;
        this.erros = erros;
    }

    public static ResultadoValidacao sucesso(List<String> erros) {
        return new ResultadoValidacao(true, erros);
    }

    public static ResultadoValidacao falha(List<String> erros) {
        return new ResultadoValidacao(false, erros);
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public List<String> getErros() {
        return erros;
    }
}