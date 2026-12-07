package br.edu.restaurante.service;

import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.repository.EntregadorRepository;
import java.util.List;

public class EntregadorService {
    private final EntregadorRepository repo;
    public EntregadorService(EntregadorRepository repo) { this.repo = repo; }
    public void cadastrar(Entregador e) { repo.salvar(e); }
    public List<Entregador> disponiveisPara(double km) {
        return repo.listarTodos().stream().filter(e -> e.getMeioTransporte().atende(km)).filter(Entregador::isDisponivel).toList();
    }
}