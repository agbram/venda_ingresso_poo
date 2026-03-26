/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Venda_Ingresso.main;

import Venda_Ingresso.entities.Ingresso;
import Venda_Ingresso.services.GerenciadorArquivo;
import Venda_Ingresso.ui.TelaInicial;

import java.util.ArrayList;

/**
 *
 * @author Junior
 */
public class Principal {


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        ArrayList<Ingresso> ingressos = GerenciadorArquivo.carregar();

        TelaInicial telaInicial = new TelaInicial();

        GerenciadorArquivo.salvar(ingressos);
        GerenciadorArquivo.exportarTxt(ingressos);
    }


    
}
