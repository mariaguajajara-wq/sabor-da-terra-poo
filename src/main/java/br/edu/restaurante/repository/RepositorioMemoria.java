package br.edu.restaurante.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class RepositorioMemoria<T> implements Repositorio<T> {
    private final Map<String, T> dados = new LinkedHashMap<>();
    private final Function<T, String> extratorId;

    public RepositorioMemoria(Function<T, String> extratorId) {
        this.extratorId = extratorId;
    }

    @Override
    public void salvar(T entidade) {
        dados.put(extratorId.apply(entidade), entidade);
    }

    @Override
    public T buscarPorId(String id) {
        return dados.get(id);
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public void remover(String id) {
        dados.remove(id);
    }
}