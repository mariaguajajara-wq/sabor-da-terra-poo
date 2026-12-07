package br.edu.restaurante.model.cliente;

import java.time.LocalDate;
import java.time.Period;

public class Cliente {
    private final String id;
    private String nome, telefone;
    private LocalDate dataNascimento;
    private Endereco endereco;
    public Cliente(String id, String nome, String telefone, LocalDate dataNascimento, Endereco endereco) {
        this.id = id; this.nome = nome; this.telefone = telefone;
        this.dataNascimento = dataNascimento; this.endereco = endereco;
    }
    public String getId() { return id; }
    public String getNome() { return nome; }
    public Endereco getEndereco() { return endereco; }
    public int idade() { return Period.between(dataNascimento, LocalDate.now()).getYears(); }
    public boolean isMaiorDeIdade() { return idade() >= 18; }
}