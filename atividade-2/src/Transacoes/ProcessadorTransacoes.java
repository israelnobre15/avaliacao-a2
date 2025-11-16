package Transacoes;

public interface ProcessadorTransacoes {


    boolean autorizar (String numeroCartao,double valor,String tipoMoeda);
}
