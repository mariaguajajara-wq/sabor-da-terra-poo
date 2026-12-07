package br.edu.restaurante.repository;

import br.edu.restaurante.model.entrega.Entregador;

public class EntregadorRepository extends RepositorioJson<Entregador> {
    public EntregadorRepository(String caminho) {
        super(caminho, Entregador.class, Entregador::getId);
    }
}