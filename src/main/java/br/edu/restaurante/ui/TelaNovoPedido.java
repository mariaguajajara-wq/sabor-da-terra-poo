package br.edu.restaurante.ui;

import br.edu.restaurante.exception.RegraNegocioException;
import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.model.pagamento.*;
import br.edu.restaurante.model.pedido.Pedido;
import br.edu.restaurante.service.*;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class TelaNovoPedido extends JFrame {
    private final PedidoService pedidoService;
    private final ClienteService clienteService;
    private Pedido pedido;
    private final JTextField campoCliente = new JTextField(10);
    private final JTextField campoCodigo = new JTextField(6);
    private final JTextField campoQtd = new JTextField(4);
    private final JTextField campoCupom = new JTextField(8);
    private final JTextArea area = new JTextArea(8, 40);

    public TelaNovoPedido(PedidoService ps, ClienteService cs, CardapioService card, EntregadorService es) {
        super("Novo Pedido");
        this.pedidoService = ps;
        this.clienteService = cs;
        setSize(740, 580);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel topo = new JPanel(new GridLayout(2, 4, 6, 6));
        topo.setBorder(BorderFactory.createEmptyBorder(8, 8, 4, 8));
        topo.add(new JLabel("ID cliente:"));
        topo.add(campoCliente);
        topo.add(new JLabel("Código item:"));
        topo.add(campoCodigo);
        topo.add(new JLabel("Quantidade:"));
        topo.add(campoQtd);
        topo.add(new JLabel("Cupom:"));
        topo.add(campoCupom);
        add(topo, BorderLayout.NORTH);

        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel botoes = new JPanel(new GridLayout(2, 4, 6, 6));
        botoes.setBorder(BorderFactory.createEmptyBorder(4, 8, 8, 8));
        botoes.add(criarBotao("Criar pedido", this::criarPedido));
        botoes.add(criarBotao("Adicionar item", this::adicionarItem));
        botoes.add(criarBotao("Aplicar cupom", this::aplicarCupom));
        botoes.add(criarBotao("Atribuir entregador", this::atribuirEntregador));
        botoes.add(criarBotao("Finalizar (Pix)", () -> finalizar(new PagamentoPix(new BigDecimal("5")))));
        botoes.add(criarBotao("Finalizar (Dinheiro)", () -> finalizar(new PagamentoDinheiro())));
        botoes.add(criarBotao("Finalizar (Cartão)", this::finalizarCartao));
        botoes.add(criarBotao("Finalizar (Vale-Ref.)", () -> finalizar(new PagamentoValeRefeicao(new BigDecimal("100.00")))));
        add(botoes, BorderLayout.SOUTH);
    }

    private JButton criarBotao(String texto, Runnable r) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> r.run());
        return b;
    }

    private void criarPedido() {
        try {
            Cliente c = clienteService.buscar(campoCliente.getText().trim());
            if (c == null) throw new RegraNegocioException("Cliente não encontrado.") {};
            pedido = pedidoService.criarPedido(c);
            area.setText("Pedido " + pedido.getNumero() + " criado para " + c.getNome() + "\n");
        } catch (RegraNegocioException ex) {
            mostrarErro(ex);
        }
    }

    private void adicionarItem() {
        if (pedido == null) return;
        try {
            int qtd = Integer.parseInt(campoQtd.getText().trim());
            pedidoService.adicionarItem(pedido, campoCodigo.getText().trim(), qtd);
            atualizarArea();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida.");
        } catch (RegraNegocioException ex) {
            mostrarErro(ex);
        }
    }

    private void aplicarCupom() {
        if (pedido == null) return;
        try {
            pedidoService.aplicarCupom(pedido, campoCupom.getText().trim());
            atualizarArea();
        } catch (RegraNegocioException ex) {
            mostrarErro(ex);
        }
    }

    private void atribuirEntregador() {
        if (pedido == null) return;
        try {
            Entregador e = pedidoService.atribuirEntregador(pedido);
            JOptionPane.showMessageDialog(this, "Entregador: " + e.getNome());
            atualizarArea();
        } catch (RegraNegocioException ex) {
            mostrarErro(ex);
        }
    }

    private void finalizarCartao() {
        if (pedido == null) return;
        String entrada = JOptionPane.showInputDialog(this, "Informe o número de parcelas:", "1");
        if (entrada == null) return;
        try {
            int parcelas = Integer.parseInt(entrada.trim());
            if (parcelas < 1) {
                JOptionPane.showMessageDialog(this, "Número de parcelas deve ser pelo menos 1.");
                return;
            }
            finalizar(new PagamentoCartao(parcelas));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número de parcelas inválido.");
        }
    }

    private void finalizar(Pagamento p) {
        if (pedido == null) return;
        try {
            BigDecimal total = pedido.total();
            if (p instanceof PagamentoDinheiro) {
                String entrada = JOptionPane.showInputDialog(this, "Total: R$ " + total + "\nInforme o valor pago em dinheiro:", total.toString());
                if (entrada == null) return;
                p.setValorPago(new BigDecimal(entrada.trim().replace(",", ".")));
            } else {
                BigDecimal cobrado = p.valorCobrado(total);
                p.setValorPago(cobrado);
            }

            BigDecimal cobrado = p.valorCobrado(total);
            pedidoService.finalizar(pedido, p, p.getValorPago());

            String detalhe = "Pedido finalizado! Cobrado: R$ " + cobrado + " | Troco: R$ " + p.troco(total);
            if (p instanceof PagamentoCartao cartao) {
                detalhe += " (" + cartao.getParcelas() + "x de R$ " + cartao.valorParcela() + ")";
            }
            JOptionPane.showMessageDialog(this, detalhe);
            atualizarArea();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor pago inválido.");
        } catch (RegraNegocioException ex) {
            mostrarErro(ex);
        }
    }

    private void atualizarArea() {
        if (pedido == null) return;
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido ").append(pedido.getNumero()).append(" — Cliente: ").append(pedido.getCliente().getNome()).append("\n");
        pedido.getItens().forEach(i -> sb.append("  ").append(i.getItem().getNome()).append(" x").append(i.getQuantidade()).append(" = R$ ").append(i.subtotal()).append("\n"));
        sb.append("Subtotal: R$ ").append(pedido.subtotal()).append("\nDesconto: R$ ").append(pedido.desconto()).append("\nTaxa: R$ ").append(pedido.taxaEntrega()).append("\nTotal: R$ ").append(pedido.total()).append("\n");
        area.setText(sb.toString());
    }

    private void mostrarErro(RegraNegocioException ex) {
        JOptionPane.showMessageDialog(this, ex.getMensagemUsuario(), "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}