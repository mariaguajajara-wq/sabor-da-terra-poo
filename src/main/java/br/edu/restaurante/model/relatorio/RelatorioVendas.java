package br.edu.restaurante.model.relatorio;

import br.edu.restaurante.model.cardapio.CategoriaItem;
import br.edu.restaurante.model.pagamento.FormaPagamento;
import br.edu.restaurante.model.pedido.ItemPedido;
import br.edu.restaurante.model.pedido.Pedido;
import br.edu.restaurante.model.pedido.StatusPedido;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.List;

public class RelatorioVendas {
    private final LocalDate data;
    private final List<Pedido> pedidos;

    public RelatorioVendas(LocalDate data, List<Pedido> pedidos) {
        this.data = data;
        this.pedidos = pedidos.stream()
            .filter(p -> p.getDataHora().toLocalDate().equals(data) && p.getStatus() != StatusPedido.CANCELADO)
            .collect(Collectors.toList());
    }

    public LocalDate getData() { return data; }
    public BigDecimal totalDoDia() { return pedidos.stream().map(Pedido::total).reduce(BigDecimal.ZERO, BigDecimal::add); }
    public int quantidadePedidos() { return pedidos.size(); }
    public BigDecimal ticketMedio() {
        return pedidos.isEmpty() ? BigDecimal.ZERO : totalDoDia().divide(BigDecimal.valueOf(pedidos.size()), 2, RoundingMode.HALF_UP);
    }

    public Map<CategoriaItem, BigDecimal> porCategoria() {
        Map<CategoriaItem, BigDecimal> mapa = new TreeMap<>();
        for (Pedido p : pedidos) {
            for (ItemPedido ip : p.getItens()) {
                mapa.merge(ip.getItem().getCategoria(), ip.subtotal(), BigDecimal::add);
            }
        }
        return mapa;
    }

    public Map<FormaPagamento, BigDecimal> porFormaPagamento() {
        Map<FormaPagamento, BigDecimal> mapa = new TreeMap<>();
        for (Pedido p : pedidos) {
            if (p.getPagamento() != null) {
                mapa.merge(p.getPagamento().getForma(), p.total(), BigDecimal::add);
            }
        }
        return mapa;
    }
}