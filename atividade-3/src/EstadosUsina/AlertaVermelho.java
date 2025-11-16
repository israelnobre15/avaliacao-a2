package EstadosUsina;

import Usinas.UsinaNuclear;

public class AlertaVermelho implements EstadoUsina{
    private static final double LIMITE_NORMAL = 300.0;

    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {
        double temperatura = contexto.getTemperatura();
        boolean resfriamentoOk = contexto.isSistemaResfriamentoAtivo();

        if (!resfriamentoOk) {
            System.out.println("FALHA NO RESFRIAMENTO! Escalando para EMERGENCIA.");
            contexto.setEstado(new Emergencia());
            return;
        }

        if (temperatura <= LIMITE_NORMAL) {
            System.out.println("Condições estabilizadas. Retornando para OPERACAO_NORMAL.");
            contexto.setEstado(new OperacaoNormal());
            return;
        }

        System.out.println("Situação crítica controlada, mas ainda sem estabilização completa.");
    }

    @Override
    public String getNomeEstado() {
        return "ALERTA_VERMELHO";
    }
}
