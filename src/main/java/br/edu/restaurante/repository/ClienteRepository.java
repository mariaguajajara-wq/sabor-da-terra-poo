package br.edu.restaurante.repository;

import br.edu.restaurante.model.cliente.Cliente;

public class ClienteRepository extends RepositorioJson<Cliente> {
    public ClienteRepository(String caminho) {
        super(caminho, Cliente.class, Cliente::getId);
    }
}