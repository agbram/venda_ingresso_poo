package venda_ingresso.services;

import venda_ingresso.entities.Ingresso;
import venda_ingresso.enums.SetorEnum;

public class CompradorRunnable implements Runnable {

    private String nome;
    private SetorEnum setor;
    private int quantidade;
    private GerenciadorIngresso gerenciador;

    public CompradorRunnable(String nome, SetorEnum setor, int quantidade, GerenciadorIngresso gerenciador) {
        this.nome = nome;
        this.setor = setor;
        this.quantidade = quantidade;
        this.gerenciador = gerenciador;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(50);

            Ingresso ingresso = new Ingresso();
            ingresso.setNome(nome);
            ingresso.setSetor(setor.name());
            ingresso.setQuantidade(quantidade);

            gerenciador.comprarIngresso(ingresso);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Erro na thread: " + e.getMessage());
        }
    }
}
