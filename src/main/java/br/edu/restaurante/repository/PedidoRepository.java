package br.edu.restaurante.repository;

import br.edu.restaurante.model.pedido.Pedido;

public class PedidoRepository extends RepositorioJson<Pedido> {
    public PedidoRepository(String caminho) {
        super(caminho, Pedido.class, p -> String.valueOf(p.getNumero()));
    }

    public int proximoNumero() {
        return listarTodos().stream().mapToInt(Pedido::getNumero).max().orElse(0) + 1;
    }
}