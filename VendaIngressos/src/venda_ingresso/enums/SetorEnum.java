package venda_ingresso.enums;

public enum SetorEnum {
    AMARELO("Amarelo", 100.0, 50),
    AZUL("Azul", 150.0, 40),
    BRANCO("Branco", 200.0, 30),
    VERDE("Verde", 80.0, 60);

    private String nome;
    private double valor;
    private int limiteIngressos;

    SetorEnum(String nome, double valor, int limiteIngressos) {
        this.nome = nome;
        this.valor = valor;
        this.limiteIngressos = limiteIngressos;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public int getLimiteIngressos() {
        return limiteIngressos;
    }
}
