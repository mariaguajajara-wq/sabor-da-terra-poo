package br.edu.restaurante.model.cardapio;

import java.math.BigDecimal;

public abstract class CardapioItem {
    private final String codigo;
    private String nome;
    private BigDecimal precoBase;
    private StatusItem status;
    private final CategoriaItem categoria;

    protected CardapioItem(String codigo, String nome, BigDecimal precoBase, CategoriaItem categoria) {
        this.codigo = codigo; this.nome = nome; this.precoBase = precoBase;
        this.categoria = categoria; this.status = StatusItem.DISPONIVEL;
    }
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public BigDecimal getPrecoBase() { return precoBase; }
    public CategoriaItem getCategoria() { return categoria; }
    public StatusItem getStatus() { return status; }
    
    public abstract BigDecimal getPreco();
    public int getTempoPreparo() { return 0; }
    public boolean isAlcoolico() { return false; }
    public boolean estaDisponivel() { return status.permiteVenda(); }
    public void marcarEsgotado() { this.status = StatusItem.ESGOTADO; }
    public void tirarDeLinha() { this.status = StatusItem.RETIRADO_DE_LINHA; }
}