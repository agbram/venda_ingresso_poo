package venda_ingresso.services;

import venda_ingresso.entities.Ingresso;

import java.io.*;
import java.util.ArrayList;

public class GerenciadorArquivo {

    private static final String ARQUIVO = "ingressos.ser";

    // 🔹 SALVAR (serializar)
    public static void salvar(ArrayList<Ingresso> ingressos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(ingressos);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    // 🔹 LER (desserializar)
    public static ArrayList<Ingresso> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (ArrayList<Ingresso>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    // 🔹 EXPORTAR PARA TXT
    public static void exportarTxt(ArrayList<Ingresso> ingressos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("ingressos.txt"))) {
            for (Ingresso i : ingressos) {
                writer.write("Nome: " + i.getNome());
                writer.newLine();
                writer.write("Setor: " + i.getSetor());
                writer.newLine();
                writer.write("Quantidade: " + i.getQuantidade());
                writer.newLine();
                writer.write("Valor Total: " + i.getValorTotal());
                writer.newLine();
                writer.write("----------------------");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao exportar TXT: " + e.getMessage());
        }
    }
}
