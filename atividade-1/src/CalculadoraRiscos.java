import models.ContextoRisco;
import strategys.CalculadoraRiscoStrategy;

import java.util.Objects;

public class CalculadoraRiscos {
    private CalculadoraRiscoStrategy strategy;

    public CalculadoraRiscos(CalculadoraRiscoStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy não pode ser nulo");
    }

    public void setStrategy(CalculadoraRiscoStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy não pode ser nulo");
    }

    public String calcularRisco(ContextoRisco context) {
        if (strategy == null) {
            throw new IllegalStateException("Strategy não foi configurada");
        }
        return strategy.calcularRisco(context);
    }
}
