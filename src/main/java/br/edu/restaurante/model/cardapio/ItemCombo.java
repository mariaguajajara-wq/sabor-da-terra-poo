package br.edu.restaurante.model.cardapio;
import java.math.BigDecimal;
public class ItemCombo {
    private final CardapioItem item;
    private final int quantidade;
    public ItemCombo(CardapioItem item, int quantidade) { this.item = item; this.quantidade = quantidade; }
    public CardapioItem getItem() { return item; }
    public BigDecimal subtotal() { return item.getPreco().multiply(BigDecimal.valueOf(quantidade)); }
}