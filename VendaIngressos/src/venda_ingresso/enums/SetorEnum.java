package venda_ingresso.enums;

public enum SetorEnum {
    AMARELO(100.0, 50),
    AZUL(150.0, 40),
    BRANCO(200.0, 30),
    VERDE(80.0, 60);

    private double valor;
    private int limiteIngressos;

    SetorEnum(double valor, int limiteIngressos) {
        this.valor = valor;
        this.limiteIngressos = limiteIngressos;
    }

    public double getValor() {
        return valor;
    }

    public int getLimiteIngressos() {
        return limiteIngressos;
    }
}
