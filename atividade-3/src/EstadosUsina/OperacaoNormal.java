package EstadosUsina;

import Usinas.UsinaNuclear;

public class OperacaoNormal implements EstadoUsina{

    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {
        double temperatura = contexto.getTemperatura();

        if (temperatura > 300) {
            contexto.setEstado(new AlertaAmarelo());
        } else {
            System.out.println("Condições dentro dos limites normais.");
        }
    }

    @Override
    public String getNomeEstado() {
        return "OPERACAO_NORMAL";
    }
}
