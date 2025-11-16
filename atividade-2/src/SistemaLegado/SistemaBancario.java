package SistemaLegado;

import java.util.HashMap;
import java.util.Objects;

public class SistemaBancario {

    private HashMap<String,String> status = new HashMap<>();

    public SistemaBancario() {
        status.put("aprovado","00");
        status.put("cartão inválido", "14");
        status.put("limite insuficiente","51");
        status.put("erro generico","96");
    }

    public String processarTransacao(HashMap<String, Object> transacao){
        String numeroCartao = (String) transacao.get("numeroCartao");
        Object valor = transacao.get("valor");
        Integer codigoMoeda = (Integer) transacao.get("codigoMoeda");
        String canal =  (String) transacao.get("canal");


        if (numeroCartao == null || numeroCartao.length() <16){
            System.out.println("Cartão inválido");
            return status.get("cartão inválido");
        }

        if (valor == null){
            System.out.println("Valor da transação ausente");
            return status.get("erro generico");
        }

        double valorFormatado;

        if (valor instanceof Double){
            valorFormatado = (Double) valor;
        } else {
          valorFormatado = Double.parseDouble(valor.toString());
        }

        if (codigoMoeda == null){
            System.out.println("Código da moeda ausente");
            return status.get("erro generico");
        }

        System.out.println("Processando transação");
        System.out.println("  Cartão       : " + numeroCartao);
        System.out.println("  Valor        : " + valorFormatado);
        System.out.println("  Código moeda : " + codigoMoeda);
        System.out.println("  Canal        : " + canal);


        if (codigoMoeda == 3 && valorFormatado >= 3000){
            System.out.println("Limite insuficiente");
            return status.get("limite insuficiente");
        }

        System.out.println("Transação autorizada");

        return status.get("aprovado");

    }
}
