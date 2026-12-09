package br.edu.restaurante.model.cardapio;
import java.math.BigDecimal;
public class Bebida extends CardapioItem {
    private int volumeMl;
    private boolean alcoolica;
    private double teorAlcoolico;
    public Bebida(String codigo, String nome, BigDecimal precoBase, int volumeMl, boolean alcoolica, double teorAlcoolico) {
        super(codigo, nome, precoBase, CategoriaItem.BEBIDA);
        this.volumeMl = volumeMl; this.alcoolica = alcoolica; this.teorAlcoolico = teorAlcoolico;
    }
    @Override public BigDecimal getPreco() { return getPrecoBase(); }
    @Override public boolean isAlcoolico() { return alcoolica; }
}