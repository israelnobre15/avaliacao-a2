package models;

import java.util.Random;

public class ContextoRisco {
    public double nivelConfiaca;
    public int duracaoDiasCorridos;
    public double valorPortifolio;
    public String cenarioEstresse;
    private static final String[] SCENARIOS = {
        "CRISE_2008", "PANDEMIA", "GUERRA", "ALTA_INFLACAO", "QUEBRA_BANCARIA"
    };

    public ContextoRisco(){
        Random random = new Random();
        this.nivelConfiaca = random.nextDouble();
        this.duracaoDiasCorridos = 1+ random.nextInt(30);
        this.valorPortifolio =10_000 + (10_000_000 * random.nextDouble());
        this.cenarioEstresse= SCENARIOS[random.nextInt(SCENARIOS.length)];
    }
}
