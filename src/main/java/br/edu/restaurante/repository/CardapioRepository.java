package br.edu.restaurante.repository;

import br.edu.restaurante.model.cardapio.CardapioItem;

public class CardapioRepository extends RepositorioJson<CardapioItem> {
    public CardapioRepository(String caminho) {
        super(caminho, CardapioItem.class, CardapioItem::getCodigo);
    }
}