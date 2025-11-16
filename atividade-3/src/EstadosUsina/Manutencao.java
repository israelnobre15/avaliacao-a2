package EstadosUsina;

import Usinas.UsinaNuclear;

public class Manutencao implements EstadoUsina{
    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {

        double temperatura = contexto.getTemperatura();
        boolean resfriamentoOk = contexto.isSistemaResfriamentoAtivo();

        System.out.println("Em modo MANUTENCAO. Leituras são monitoradas com limites diferenciados.");

        if (temperatura > 500 && !resfriamentoOk && contexto.isPassouPorAlertaVermelho()) {
            System.out.println("Condições extremas detectadas durante manutenção. Indo para EMERGENCIA.");
            contexto.setEstado(new Emergencia());
        } else {
            System.out.println("Nenhuma transição automática de estado executada.");
        }
    }

    @Override
    public String getNomeEstado() {
        return "MANUTENCAO";
    }
}
