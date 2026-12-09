package br.edu.restaurante.service;

import br.edu.restaurante.model.relatorio.RelatorioVendas;
import br.edu.restaurante.repository.PedidoRepository;
import java.time.LocalDate;

public class RelatorioService {
    private final PedidoRepository pedidoRepo;
    public RelatorioService(PedidoRepository r) { this.pedidoRepo = r; }
    public RelatorioVendas vendasDoDia(LocalDate data) { return new RelatorioVendas(data, pedidoRepo.listarTodos()); }
}