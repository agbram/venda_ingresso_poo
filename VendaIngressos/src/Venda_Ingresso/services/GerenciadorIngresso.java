package Venda_Ingresso.services;

import Venda_Ingresso.entities.Ingresso;
import Venda_Ingresso.enums.SetorEnum;
import java.util.ArrayList;

/**
 *
 * @author Junior
 */
public class GerenciadorIngresso {

    private ArrayList<Ingresso> ingressos;
    private static int prox = 0;

    public GerenciadorIngresso() {
        ingressos = new ArrayList<>();
    }

    public boolean comprarIngresso(Ingresso ingresso) {

        if (ingresso != null) {

            // 🔹 CONVERTE setor para Enum
            SetorEnum setorEnum = SetorEnum.valueOf(ingresso.getSetor().toUpperCase());

            // 🔹 PEGA limite do setor
            int limite = setorEnum.getLimiteIngressos();

            // 🔹 CALCULA total já vendido daquele setor
            int totalVendido = 0;

            for (Ingresso i : ingressos) {
                if (i.getSetor().equalsIgnoreCase(ingresso.getSetor())) {
                    totalVendido += i.getQuantidade();
                }
            }

            // 🔹 VALIDA limite
            if (totalVendido + ingresso.getQuantidade() > limite) {
                return false;
            }

            // 🔹 CONTINUA fluxo normal
            ingresso.setCodigo(++prox);
            ingressos.add(ingresso);
            return true;

        } else {
            return false;
        }
    }

    public ArrayList<Ingresso> getIngressos() {
        return ingressos;
    }
}