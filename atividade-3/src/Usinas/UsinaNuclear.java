package Usinas;

import EstadosUsina.*;

public class UsinaNuclear {


    private EstadoUsina estadoAtual;
    private EstadoUsina estadoAntesManutencao;

    private boolean passouPorAlertaVermelho;


    private double temperatura;
    private double pressao;
    private double nivelRadiacao;
    private boolean sistemaResfriamentoAtivo;
    private long tempoTemperaturaAcima400s;

    public UsinaNuclear() {

        this.estadoAtual = new Desligada();
        this.sistemaResfriamentoAtivo = true;
    }

    public void ligar() {
        if (estadoAtual instanceof Desligada) {
            setEstado(new OperacaoNormal());
        } else {
            System.out.println("Usina não está em DESLIGADA. Estado atual: " + estadoAtual.getNomeEstado());
        }
    }

    public void desligar() {
        if (estadoAtual instanceof Emergencia) {
            System.out.println("Não é possível desligar diretamente a partir de EMERGENCIA.");
        } else if (!(estadoAtual instanceof Desligada)) {
            setEstado(new Desligada());
        }
    }

    public void atualizarLeituras(double temperatura,
                                  double pressao,
                                  double nivelRadiacao,
                                  boolean sistemaResfriamentoAtivo,
                                  long segundosDesdeUltimaLeitura) {

        this.temperatura = temperatura;
        this.pressao = pressao;
        this.nivelRadiacao = nivelRadiacao;
        this.sistemaResfriamentoAtivo = sistemaResfriamentoAtivo;

        if (temperatura > 400) {
            tempoTemperaturaAcima400s += segundosDesdeUltimaLeitura;
        } else {
            tempoTemperaturaAcima400s = 0;
        }

        System.out.printf(
                "%n[LEITURAS] T=%.1f°C, P=%.1f, Rad=%.2f, Resfriamento=%s, T>400 por %ds%n",
                temperatura,
                pressao,
                nivelRadiacao,
                sistemaResfriamentoAtivo ? "OK" : "FALHA",
                tempoTemperaturaAcima400s
        );

        estadoAtual.avaliarTransicao(this);
    }

    public void ativarModoManutencao() {
        if (estadoAtual instanceof Manutencao) {
            System.out.println("Já em modo MANUTENCAO.");
            return;
        }
        System.out.println("Ativando modo MANUTENCAO.");
        estadoAntesManutencao = estadoAtual;
        setEstado(new Manutencao());
    }

    public void desativarModoManutencao() {
        if (!(estadoAtual instanceof Manutencao)) {
            System.out.println("Não está em modo MANUTENCAO.");
            return;
        }
        System.out.println("Desativando modo MANUTENCAO. Retornando ao estado anterior.");
        if (estadoAntesManutencao == null) {
            estadoAntesManutencao = new OperacaoNormal();
        }
        setEstado(estadoAntesManutencao);
        estadoAntesManutencao = null;
    }

    public void setEstado(EstadoUsina novoEstado) {

        if (novoEstado instanceof Emergencia && !passouPorAlertaVermelho) {
            System.out.println("Tentativa inválida de ir para EMERGENCIA sem passar por ALERTA_VERMELHO.");
            return;
        }

        if (novoEstado instanceof AlertaVermelho) {
            passouPorAlertaVermelho = true;
        }

        System.out.printf("[TRANSICAO] %s -> %s%n",
                this.estadoAtual != null ? this.estadoAtual.getNomeEstado() : "N/A",
                novoEstado.getNomeEstado());

        this.estadoAtual = novoEstado;
    }

    public EstadoUsina getEstadoAtual() {
        return estadoAtual;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getPressao() {
        return pressao;
    }

    public double getNivelRadiacao() {
        return nivelRadiacao;
    }

    public boolean isSistemaResfriamentoAtivo() {
        return sistemaResfriamentoAtivo;
    }

    public long getTempoTemperaturaAcima400s() {
        return tempoTemperaturaAcima400s;
    }

    public boolean isPassouPorAlertaVermelho() {
        return passouPorAlertaVermelho;
    }
}
