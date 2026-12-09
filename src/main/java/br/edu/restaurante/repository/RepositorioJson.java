package br.edu.restaurante.repository;

import br.edu.restaurante.exception.PersistenciaException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public abstract class RepositorioJson<T> implements Repositorio<T> {
    protected final File arquivo;
    protected final Class<T> tipo;
    protected final ObjectMapper om;
    protected final List<T> cache = new ArrayList<>();
    private final Function<T, String> extratorId;

    protected RepositorioJson(String caminho, Class<T> tipo, Function<T, String> extratorId) {
        this.arquivo = new File(caminho);
        this.tipo = tipo;
        this.extratorId = extratorId;
        this.om = new ObjectMapper().registerModule(new JavaTimeModule());
        carregar();
    }

    public void carregar() {
        cache.clear();
        if (!arquivo.exists()) return;

        try {
            List<T> lidos = om.readValue(arquivo,
                    om.getTypeFactory().constructCollectionType(List.class, tipo));
            cache.addAll(lidos);
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao ler o arquivo de dados.", e.getMessage());
        }
    }

    protected void gravar() {
        try {
            if (arquivo.getParentFile() != null) {
                arquivo.getParentFile().mkdirs();
            }
            om.writerWithDefaultPrettyPrinter().writeValue(arquivo, cache);
        } catch (IOException e) {
            throw new PersistenciaException("Erro ao gravar o arquivo de dados.", e.getMessage());
        }
    }

    @Override
    public void salvar(T entidade) {
        String id = extratorId.apply(entidade);
        cache.removeIf(e -> extratorId.apply(e).equals(id));
        cache.add(entidade);
        gravar();
    }

    @Override
    public T buscarPorId(String id) {
        return cache.stream()
                .filter(e -> extratorId.apply(e).equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(cache);
    }

    @Override
    public void remover(String id) {
        cache.removeIf(e -> extratorId.apply(e).equals(id));
        gravar();
    }
}