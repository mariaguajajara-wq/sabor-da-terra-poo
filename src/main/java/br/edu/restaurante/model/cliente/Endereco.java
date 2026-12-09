package br.edu.restaurante.model.cliente;

public class Endereco {
    private String logradouro, numero, bairro, cep;
    private double distanciaKm;
    public Endereco(String logradouro, String numero, String bairro, String cep, double distanciaKm) {
        this.logradouro = logradouro; this.numero = numero; this.bairro = bairro;
        this.cep = cep; this.distanciaKm = distanciaKm;
    }
    public double getDistanciaKm() { return distanciaKm; }
}