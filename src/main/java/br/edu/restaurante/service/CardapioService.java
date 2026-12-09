package br.edu.restaurante.service;

import br.edu.restaurante.exception.ItemIndisponivelException;
import br.edu.restaurante.model.cardapio.CardapioItem;
import br.edu.restaurante.repository.CardapioRepository;
import java.util.List;

public class CardapioService {
    private final CardapioRepository cardapioRepo;
    public CardapioService(CardapioRepository repo) { this.cardapioRepo = repo; }
    public void incluir(CardapioItem item) { cardapioRepo.salvar(item); }
    public void alterar(CardapioItem item) { cardapioRepo.salvar(item); }
    public void tirarDeLinha(String codigo) throws ItemIndisponivelException {
        CardapioItem i = cardapioRepo.buscarPorId(codigo);
        if (i == null) throw new ItemIndisponivelException("Item não encontrado.");
        i.tirarDeLinha(); cardapioRepo.salvar(i);
    }
    public void marcarEsgotado(String codigo) throws ItemIndisponivelException {
        CardapioItem i = cardapioRepo.buscarPorId(codigo);
        if (i == null) throw new ItemIndisponivelException("Item não encontrado.");
        i.marcarEsgotado(); cardapioRepo.salvar(i);
    }
    public List<CardapioItem> listarDisponiveis() {
        return cardapioRepo.listarTodos().stream().filter(CardapioItem::estaDisponivel).toList();
    }
    public CardapioItem buscar(String codigo) { return cardapioRepo.buscarPorId(codigo); }
}