package EstadosUsina;

import Usinas.UsinaNuclear;

public interface EstadoUsina {
    void avaliarTransicao(UsinaNuclear contexto);
    String getNomeEstado();
}
