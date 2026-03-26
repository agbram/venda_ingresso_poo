package venda_ingresso.services;

import venda_ingresso.entities.Ingresso;
import venda_ingresso.enums.SetorEnum;
import venda_ingresso.exceptions.QuantidadeInvalidaException;
import venda_ingresso.exceptions.SetorEsgotadoException;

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

    public synchronized boolean comprarIngresso(Ingresso ingresso) throws QuantidadeInvalidaException, SetorEsgotadoException {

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
            if (ingresso.getQuantidade() <= 0) {
                throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero!");
            }

            if (totalVendido + ingresso.getQuantidade() > limite) {
                throw new SetorEsgotadoException("Ingressos esgotados para este setor!");
            }


            // 🔹 CONTINUA fluxo normal
            ingresso.setCodigo(++prox);
            ingresso.setThreadOrigem(Thread.currentThread().getName());
            ingressos.add(ingresso);
            return true;

        } else {
            return false;
        }
    }

    public synchronized ArrayList<Ingresso> getIngressos() {
        return ingressos;
    }
}
