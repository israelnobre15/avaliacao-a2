package strategys;

import models.ContextoRisco;

public class ValueAtRiskStrategy implements CalculadoraRiscoStrategy{

    @Override
    public String calcularRisco(ContextoRisco contexto) {
        double porcentagem = 0.05; // 5% apenas para exemplo

        double varEstimado = contexto.valorPortifolio * porcentagem;

        return String.format(
                "Calculando VaR (Value at Risk) com nível de confiança %.2f, " +
                        "horizonte %d dias. VaR estimado (dummy) = %.2f",
                contexto.nivelConfiaca,
                contexto.duracaoDiasCorridos,
                varEstimado
        );
    }
}
