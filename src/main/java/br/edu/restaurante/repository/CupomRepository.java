package br.edu.restaurante.repository;

import br.edu.restaurante.model.cupom.Cupom;

public class CupomRepository extends RepositorioJson<Cupom> {
    public CupomRepository(String caminho) {
        super(caminho, Cupom.class, Cupom::getCodigo);
    }
}