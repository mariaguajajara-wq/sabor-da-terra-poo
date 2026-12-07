package br.edu.restaurante.model.pedido;

import br.edu.restaurante.model.cardapio.CardapioItem;
import java.math.BigDecimal;

public class ItemPedido {
    private final CardapioItem item;
    private final int quantidade;
    private final BigDecimal precoUnitarioSnapshot;

    public ItemPedido(CardapioItem item, int quantidade) {
        this.item = item;
        this.quantidade = quantidade;
        this.precoUnitarioSnapshot = item.getPreco();
    }

    public CardapioItem getItem() {
        return item;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal subtotal() {
        return precoUnitarioSnapshot.multiply(BigDecimal.valueOf(quantidade));
    }
}