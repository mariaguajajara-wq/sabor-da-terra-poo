package br.edu.restaurante.ui;

import br.edu.restaurante.model.relatorio.RelatorioVendas;
import br.edu.restaurante.service.RelatorioService;
import javax.swing.*;
import java.time.LocalDate;

public class TelaRelatorio extends JFrame {
    private final RelatorioService service;
    private final JTextArea area = new JTextArea(15, 50);

    public TelaRelatorio(RelatorioService service) {
        super("Relatório de Vendas"); this.service = service;
        setSize(650, 450); setLocationRelativeTo(null); setLayout(new java.awt.BorderLayout());
        area.setEditable(false); add(new JScrollPane(area), java.awt.BorderLayout.CENTER);
        JButton b = new JButton("Gerar do dia"); b.addActionListener(e -> gerar());
        add(b, java.awt.BorderLayout.SOUTH);
    }
    
    private void gerar() {
        RelatorioVendas r = service.vendasDoDia(LocalDate.now());
        StringBuilder sb = new StringBuilder();
        sb.append("Data: ").append(r.getData()).append("\nTotal: R$ ").append(r.totalDoDia()).append("\nPedidos: ").append(r.quantidadePedidos()).append("\nTicket médio: R$ ").append(r.ticketMedio()).append("\n\nPor categoria:\n");
        r.porCategoria().forEach((k, v) -> sb.append("  ").append(k).append(": R$ ").append(v).append("\n"));
        sb.append("\nPor forma de pagamento:\n");
        r.porFormaPagamento().forEach((k, v) -> sb.append("  ").append(k).append(": R$ ").append(v).append("\n"));
        area.setText(sb.toString());
    }
}