package EstadosUsina;

import Usinas.UsinaNuclear;

public class Desligada implements  EstadoUsina{

    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {

        System.out.println("Aguardando comando de ligar.");
    }

    @Override
    public String getNomeEstado() {
        return "DESLIGADA";
    }

}
