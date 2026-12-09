package br.edu.restaurante.model.cardapio;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public class Combo extends CardapioItem {
    private final List<ItemCombo> itens = new ArrayList<>();
    private final BigDecimal percentualDesconto;
    public Combo(String codigo, String nome, BigDecimal precoBase, BigDecimal percentualDesconto) {
        super(codigo, nome, precoBase, CategoriaItem.COMBO);
        this.percentualDesconto = percentualDesconto;
    }
    public void adicionarItem(CardapioItem item, int qtd) { itens.add(new ItemCombo(item, qtd)); }
    @Override public BigDecimal getPreco() {
        BigDecimal soma = itens.stream().map(ItemCombo::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        return soma.multiply(BigDecimal.ONE.subtract(percentualDesconto.divide(BigDecimal.valueOf(100)))).setScale(2, RoundingMode.HALF_UP);
    }
    @Override public int getTempoPreparo() { return itens.stream().mapToInt(i -> i.getItem().getTempoPreparo()).max().orElse(0); }
    @Override public boolean isAlcoolico() { return itens.stream().anyMatch(i -> i.getItem().isAlcoolico()); }
}