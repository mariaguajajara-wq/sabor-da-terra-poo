package br.edu.restaurante.model.cardapio;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Sobremesa extends CardapioItem {
    private int validadeDias;
    private LocalDate dataFabricacao;
    public Sobremesa(String codigo, String nome, BigDecimal precoBase, int validadeDias, LocalDate dataFabricacao) {
        super(codigo, nome, precoBase, CategoriaItem.SOBREMESA);
        this.validadeDias = validadeDias; this.dataFabricacao = dataFabricacao;
    }
    @Override public BigDecimal getPreco() { return getPrecoBase(); }
}