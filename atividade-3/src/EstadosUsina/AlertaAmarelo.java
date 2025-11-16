package EstadosUsina;

import Usinas.UsinaNuclear;

public class AlertaAmarelo implements EstadoUsina{

    private static final double LIMITE_NORMAL = 300.0;
    private static final double LIMITE_CRITICO = 400.0;
    private static final long TEMPO_CRITICO_SEGUNDOS = 30;

    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {
        double temperatura = contexto.getTemperatura();
        long tempoAcima400 = contexto.getTempoTemperaturaAcima400s();


        if (temperatura <= LIMITE_NORMAL) {
            System.out.println("Temperatura voltou ao normal. Retornando para OPERACAO_NORMAL.");
            contexto.setEstado(new OperacaoNormal());
            return;
        }

        if (temperatura > LIMITE_CRITICO && tempoAcima400 >= TEMPO_CRITICO_SEGUNDOS) {
            System.out.println("Temperatura crítica sustentada. Escalando para ALERTA_VERMELHO.");
            contexto.setEstado(new AlertaVermelho());
            return;
        }

        System.out.println("Monitorando situação. T elevada, mas ainda sem escalar.");
    }

    @Override
    public String getNomeEstado() {
        return "ALERTA_AMARELO";
    }
}
