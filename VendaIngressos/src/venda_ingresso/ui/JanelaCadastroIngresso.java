package venda_ingresso.ui;

import venda_ingresso.entities.Ingresso;
import venda_ingresso.enums.SetorEnum;
import venda_ingresso.exceptions.QuantidadeInvalidaException;
import venda_ingresso.exceptions.SetorEsgotadoException;
import venda_ingresso.services.GerenciadorArquivo;
import venda_ingresso.services.GerenciadorIngresso;

import java.time.LocalDateTime;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Junior
 */
public class JanelaCadastroIngresso extends JDialog {

    private JPanel painelFundo;
    private JButton btnSalvar;
    private JButton btnVoltarTelaInicial;
    private JLabel lblNome;
    private JLabel lblQtde;
    private JTextField txtNome;
    private JTextField txtQtde;

    private String[] setores = {"Amarelo","Azul","Branco","Verde"};
    private JComboBox<String> cbxSetores;

    private String[] tiposTorcedor = {"Inteira", "Meia"};
    private JComboBox<String> cbxTipoTorcedor;

    private GerenciadorIngresso gerenciador;

    public JanelaCadastroIngresso(GerenciadorIngresso gerenciador) {
        this.gerenciador = gerenciador;
        criarComponentesInsercao();
    }

    private void limpar(){
        txtNome.setText("");
        txtQtde.setText("");
    }

    private void criarComponentesInsercao() {

        btnSalvar = new JButton("Salvar");
        btnVoltarTelaInicial  = new JButton("Voltar para Tela Inicial");

        btnSalvar.addActionListener((e) -> {
            comprarIngresso();
        });

        btnVoltarTelaInicial.addActionListener((e) -> {
            setVisible(false);
            new TelaInicial(this, true, gerenciador);
        });

        lblNome = new JLabel("Nome:");
        cbxTipoTorcedor = new JComboBox(tiposTorcedor);
        lblQtde = new JLabel("Quantidade:");
        txtNome = new JTextField(10);
        txtQtde = new JTextField(5);
        cbxSetores = new JComboBox(setores);

        painelFundo = new JPanel();
        painelFundo.add(lblNome);
        painelFundo.add(txtNome);
        painelFundo.add(cbxTipoTorcedor);
        painelFundo.add(lblQtde);
        painelFundo.add(txtQtde);
        painelFundo.add(cbxSetores);
        painelFundo.add(btnSalvar);
        painelFundo.add(btnVoltarTelaInicial);

        add(painelFundo);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        pack();
        setVisible(true);
    }

    private void comprarIngresso() {
        Ingresso ingresso = new Ingresso();

        ingresso.setNome(txtNome.getText());

        // pega setor selecionado e converte para o padrão do ENUM
        String setor = cbxSetores.getSelectedItem().toString().toUpperCase();

        SetorEnum setorEnum = SetorEnum.valueOf(setor);

        ingresso.setSetor(setor);
        ingresso.setQuantidade(Integer.parseInt(txtQtde.getText()));

        // valor base do setor
        double valorIngresso = setorEnum.getValor();

        String tipoTorcedor = cbxTipoTorcedor.getSelectedItem().toString();

        // aplica meia entrada
        if (tipoTorcedor.equalsIgnoreCase("Meia")) {
            valorIngresso = valorIngresso / 2;
        }

        ingresso.setValor(valorIngresso);

        // calcula valor total
        double valorTotal = valorIngresso * ingresso.getQuantidade();
        ingresso.setValorTotal(valorTotal);

        // data e hora
        ingresso.setDataHora(LocalDateTime.now());

        try {
            if (gerenciador.comprarIngresso(ingresso)) {
                // salva no arquivo após cada compra para persistir os dados
                GerenciadorArquivo.salvar(gerenciador.getIngressos());
                limpar();
                JOptionPane.showMessageDialog(null, "Ingresso comprado com sucesso!");
            }
        } catch (QuantidadeInvalidaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } catch (SetorEsgotadoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

    }
}
