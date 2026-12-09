package br.edu.restaurante.model.cardapio;
import java.math.BigDecimal;
public class Prato extends CardapioItem {
    private int tempoPreparoMin;
    private String porcao;
    public Prato(String codigo, String nome, BigDecimal precoBase, int tempoPreparoMin, String porcao) {
        super(codigo, nome, precoBase, CategoriaItem.PRATO);
        this.tempoPreparoMin = tempoPreparoMin; this.porcao = porcao;
    }
    @Override public BigDecimal getPreco() { return getPrecoBase(); }
    @Override public int getTempoPreparo() { return tempoPreparoMin; }
}