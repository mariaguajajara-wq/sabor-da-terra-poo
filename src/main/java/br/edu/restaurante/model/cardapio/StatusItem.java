package br.edu.restaurante.model.cardapio;

public enum StatusItem {
    DISPONIVEL,
    ESGOTADO,
    RETIRADO_DE_LINHA;

    public boolean permiteVenda() {
        return this == DISPONIVEL;
    }
}