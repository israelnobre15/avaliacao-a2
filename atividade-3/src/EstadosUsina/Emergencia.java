package EstadosUsina;

import Usinas.UsinaNuclear;

public class Emergencia implements EstadoUsina{
    @Override
    public void avaliarTransicao(UsinaNuclear contexto) {
        // EMERGENCIA é unidirecional; não volta sozinho.
        System.out.println("Estado de emergência ativo! Ações manuais são necessárias.");
    }

    @Override
    public String getNomeEstado() {
        return "EMERGENCIA";
    }
}
