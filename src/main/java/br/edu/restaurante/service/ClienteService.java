package br.edu.restaurante.service;

import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.pedido.Pedido;
import br.edu.restaurante.repository.ClienteRepository;
import br.edu.restaurante.repository.PedidoRepository;
import java.util.List;

public class ClienteService {
    private final ClienteRepository clienteRepo;
    private final PedidoRepository pedidoRepo;
    public ClienteService(ClienteRepository c, PedidoRepository p) { this.clienteRepo = c; this.pedidoRepo = p; }
    public void cadastrar(Cliente c) { clienteRepo.salvar(c); }
    public Cliente buscar(String id) { return clienteRepo.buscarPorId(id); }
    public List<Pedido> historico(String id) {
        return pedidoRepo.listarTodos().stream().filter(p -> p.getCliente().getId().equals(id)).toList();
    }
}