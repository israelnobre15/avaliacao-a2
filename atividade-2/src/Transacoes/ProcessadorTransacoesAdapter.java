package Transacoes;

import SistemaLegado.SistemaBancario;

import java.util.HashMap;

public class ProcessadorTransacoesAdapter implements ProcessadorTransacoes{

    private SistemaBancario sistemaBancario;

    public ProcessadorTransacoesAdapter(SistemaBancario sistemaBancario) {
        this.sistemaBancario = sistemaBancario;
    }

    @Override
    public boolean autorizar(String cartao, double valor, String moeda) {
        // 1) Converte os parâmetros modernos para o formato legado
        HashMap<String, Object> parametrosLegado = criarMapaParametros(cartao, valor, moeda);

        // 2) Chama o legado, que devolve um CÓDIGO de resposta
        String codigoResposta = sistemaBancario.processarTransacao(parametrosLegado);

        // 3) Converte o código legado → boolean da interface moderna
        return converterCodigoRespostaParaBoolean(codigoResposta);
    }


    private boolean converterCodigoRespostaParaBoolean(String codigoResposta) {
        if (codigoResposta == null) {
            return false;
        }
        return "00".equals(codigoResposta);
    }
    private HashMap<String, Object> criarMapaParametros(String cartao, double valor, String moeda) {
        HashMap<String, Object> mapa = new HashMap<>();

        mapa.put("numeroCartao", cartao);
        mapa.put("valor", valor);

        int codigoMoeda = converterMoedaParaCodigo(moeda);
        mapa.put("codigoMoeda", codigoMoeda);

        mapa.put("canal", "E_COMMERCE");

        return mapa;
    }


    private int converterMoedaParaCodigo(String moeda) {
        if (moeda == null) {
            throw new IllegalArgumentException("Moeda não foi preenchida");
        }

        switch (moeda.toUpperCase()) {
            case "USD":
                return 1;
            case "EUR":
                return 2;
            case "BRL":
                return 3;
            default:
                throw new IllegalArgumentException("Moeda não suportada pelo legado: " + moeda);
        }
    }

}
