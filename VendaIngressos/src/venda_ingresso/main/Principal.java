package venda_ingresso.main;

import venda_ingresso.entities.Ingresso;
import venda_ingresso.enums.SetorEnum;
import venda_ingresso.services.CompradorRunnable;
import venda_ingresso.services.GerenciadorArquivo;
import venda_ingresso.services.GerenciadorIngresso;
import venda_ingresso.ui.TelaInicial;

import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {

        // 🔹 carrega dados
        ArrayList<Ingresso> ingressos = GerenciadorArquivo.carregar();

        // 🔹 inicializa gerenciador com dados carregados
        GerenciadorIngresso gerenciador = new GerenciadorIngresso();
        gerenciador.getIngressos().addAll(ingressos);

        // 🔹 cria threads
        Thread t1 = new Thread(new CompradorRunnable("João", SetorEnum.AMARELO, 2, gerenciador), "Thread-Joao");
        Thread t2 = new Thread(new CompradorRunnable("Maria", SetorEnum.AZUL, 3, gerenciador), "Thread-Maria");
        Thread t3 = new Thread(new CompradorRunnable("Carlos", SetorEnum.VERDE, 1, gerenciador), "Thread-Carlos");
        Thread t4 = new Thread(new CompradorRunnable("Ana", SetorEnum.BRANCO, 4, gerenciador), "Thread-Ana");

        // 🔹 thread daemon (auto save)
        Thread autoSave = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(500);
                    GerenciadorArquivo.salvar(gerenciador.getIngressos());
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        autoSave.setDaemon(true);
        autoSave.start();

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // 🔹 espera threads terminarem
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 🔹 encerra daemon corretamente (Requisito M06)
        autoSave.interrupt();



        // 🔹 mostra thread origem
        for (Ingresso i : gerenciador.getIngressos()) {
            // A threadOrigem fica null após a desserialização porque o atributo 
            // foi marcado com a palavra reservada 'transient' na classe Ingresso,
            // o que impede que seu valor seja salvo no arquivo.
            System.out.println("Thread origem: " + i.getThreadOrigem());
        }

        // 🔹 inicia interface com o gerenciador compartilhado
        new TelaInicial(gerenciador);

        // 🔹 salva final
        GerenciadorArquivo.salvar(gerenciador.getIngressos());
        GerenciadorArquivo.exportarTxt(gerenciador.getIngressos());
    }
}
