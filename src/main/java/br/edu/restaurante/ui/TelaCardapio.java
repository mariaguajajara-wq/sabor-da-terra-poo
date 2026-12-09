package br.edu.restaurante.ui;

import br.edu.restaurante.exception.RegraNegocioException;
import br.edu.restaurante.model.cardapio.CardapioItem;
import br.edu.restaurante.service.CardapioService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaCardapio extends JFrame {
    private final CardapioService service;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Código", "Nome", "Categoria", "Preço", "Status"}, 0);

    public TelaCardapio(CardapioService service) {
        super("Cardápio"); this.service = service;
        setSize(700, 400); setLocationRelativeTo(null); setLayout(new BorderLayout());
        JTable tabela = new JTable(model);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        JPanel botoes = new JPanel();
        botoes.add(criarBotao("Atualizar", this::atualizar));
        botoes.add(criarBotao("Esgotar", () -> acaoStatus(tabela, "esgotar")));
        botoes.add(criarBotao("Tirar de linha", () -> acaoStatus(tabela, "linha")));
        add(botoes, BorderLayout.SOUTH);
        atualizar();
    }
    private JButton criarBotao(String texto, Runnable r) { JButton b = new JButton(texto); b.addActionListener(e -> r.run()); return b; }
    private void atualizar() {
        model.setRowCount(0);
        for (CardapioItem i : service.listarDisponiveis()) model.addRow(new Object[]{i.getCodigo(), i.getNome(), i.getCategoria(), i.getPreco(), i.getStatus()});
    }
    private void acaoStatus(JTable t, String acao) {
        int row = t.getSelectedRow(); if (row < 0) return;
        String codigo = (String) model.getValueAt(row, 0);
        try {
            if (acao.equals("esgotar")) service.marcarEsgotado(codigo); else service.tirarDeLinha(codigo);
            atualizar();
        } catch (RegraNegocioException ex) { JOptionPane.showMessageDialog(this, ex.getMensagemUsuario(), "Aviso", JOptionPane.WARNING_MESSAGE); }
    }
}