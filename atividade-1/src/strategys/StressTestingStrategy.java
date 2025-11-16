package strategys;

import models.ContextoRisco;

public class StressTestingStrategy implements CalculadoraRiscoStrategy {
    @Override
    public String calcularRisco(ContextoRisco contexto) {
        // Exemplo dummy: ajusta um fator de perda baseado no cenário de estresse

        String cenario = contexto.cenarioEstresse;
        double fatorPerda;

        if ("CRISE_2008".equalsIgnoreCase(cenario)) {
            fatorPerda = 0.30; // 30% de perda
        } else if ("PANDEMIA".equalsIgnoreCase(cenario)) {
            fatorPerda = 0.20; // 20% de perda
        } else {
            fatorPerda = 0.10; // cenário genérico
        }

        double perdaEstimado = contexto.valorPortifolio * fatorPerda;

        return String.format(
                "Executando Stress Testing para cenário '%s'. " +
                        "Perda estimada sob estresse (dummy) = %.2f",
                cenario,
                perdaEstimado
        );
    }
}
