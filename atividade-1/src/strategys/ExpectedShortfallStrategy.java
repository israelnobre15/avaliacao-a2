package strategys;

import models.ContextoRisco;

public class ExpectedShortfallStrategy implements CalculadoraRiscoStrategy {

    @Override
    public String calcularRisco(ContextoRisco contexto) {
        // Cálculo dummy: supõe ES como uma % um pouco maior que o VaR
        double porcentagemEs = 0.07; // 7% apenas como exemplo
        double esEstimado = contexto.valorPortifolio * porcentagemEs;

        return String.format(
                "Calculando Expected Shortfall (ES) com nível de confiança %.2f, " +
                        "horizonte %d dias. ES estimado (dummy) = %.2f",
                contexto.nivelConfiaca,
                contexto.duracaoDiasCorridos,
                esEstimado
        );
    }
}
