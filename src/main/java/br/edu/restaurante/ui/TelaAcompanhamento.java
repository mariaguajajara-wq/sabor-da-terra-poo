package br.edu.restaurante.ui;

import br.edu.restaurante.exception.RegraNegocioException;
import br.edu.restaurante.model.pedido.Pedido;
import br.edu.restaurante.repository.PedidoRepository;
import br.edu.restaurante.service.EntregadorService;
import br.edu.restaurante.service.PedidoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaAcompanhamento extends JFrame {
    private final PedidoService pedidoService;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Número", "Cliente", "Status", "Total"}, 0);
    private List<Pedido> pedidos;

    public TelaAcompanhamento(PedidoService ps, EntregadorService es) {
        super("Acompanhamento de Pedidos"); this.pedidoService = ps;
        setSize(700, 400); setLocationRelativeTo(null); setLayout(new BorderLayout());
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        JPanel botoes = new JPanel();
        botoes.add(criarBotao("Atualizar", this::atualizar));
        botoes.add(criarBotao("Avançar status", this::avancar));
        botoes.add(criarBotao("Cancelar", this::cancelar));
        add(botoes, BorderLayout.SOUTH);
        atualizar();
    }
    
    private JButton criarBotao(String t, Runnable r) { JButton b = new JButton(t); b.addActionListener(e -> r.run()); return b; }
    
    private void atualizar() {
        pedidos = buscarTodos(); model.setRowCount(0);
        for (Pedido p : pedidos) model.addRow(new Object[]{p.getNumero(), p.getCliente().getNome(), p.getStatus(), p.total()});
    }
    
    private List<Pedido> buscarTodos() {
        try {
            var f = PedidoService.class.getDeclaredField("pedidoRepo"); f.setAccessible(true);
            return ((PedidoRepository) f.get(pedidoService)).listarTodos();
        } catch (Exception e) { return List.of(); }
    }
    
    private void avancar() { int r = selecionado(); if (r >= 0) { pedidoService.avancar(pedidos.get(r)); atualizar(); } }
    
    private void cancelar() {
        int r = selecionado(); if (r < 0) return;
        try { pedidoService.cancelar(pedidos.get(r)); atualizar(); }
        catch (RegraNegocioException ex) { JOptionPane.showMessageDialog(this, ex.getMensagemUsuario(), "Aviso", JOptionPane.WARNING_MESSAGE); }
    }
    
    private int selecionado() { 
        return ((JTable) ((JScrollPane) getContentPane().getComponent(0)).getViewport().getView()).getSelectedRow(); 
    }
}