package br.edu.restaurante.ui;

import br.edu.restaurante.service.*;
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(CardapioService cs, ClienteService cls, PedidoService ps, EntregadorService es, RelatorioService rs) {
        super("Sabor da Terra — Menu Principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 300); setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 8, 8));
        add(botao("Cardápio", () -> new TelaCardapio(cs).setVisible(true)));
        add(botao("Novo Pedido", () -> new TelaNovoPedido(ps, cls, cs, es).setVisible(true)));
        add(botao("Acompanhamento", () -> new TelaAcompanhamento(ps, es).setVisible(true)));
        add(botao("Relatório", () -> new TelaRelatorio(rs).setVisible(true)));
        add(botao("Sair", () -> System.exit(0)));
    }
    private JButton botao(String texto, Runnable acao) {
        JButton b = new JButton(texto); b.addActionListener(e -> acao.run()); return b;
    }
}