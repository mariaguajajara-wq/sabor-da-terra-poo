package br.edu.restaurante.model.entrega;

import br.edu.restaurante.exception.EnderecoForaDeAreaException;
import br.edu.restaurante.model.pedido.Pedido;
import java.util.ArrayList;
import java.util.List;

public class Entregador {
    private final String id;
    private final String nome;
    private final MeioTransporte meioTransporte;
    private final List<Pedido> pedidosAtivos = new ArrayList<>();
    private final int limiteSimultaneo;

    public Entregador(String id, String nome, MeioTransporte meioTransporte, int limiteSimultaneo) {
        this.id = id;
        this.nome = nome;
        this.meioTransporte = meioTransporte;
        this.limiteSimultaneo = limiteSimultaneo;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public MeioTransporte getMeioTransporte() { return meioTransporte; }

    public boolean isDisponivel() {
        return pedidosAtivos.size() < limiteSimultaneo;
    }

    public void assumir(Pedido pedido) throws EnderecoForaDeAreaException {
        if (!meioTransporte.atende(pedido.getCliente().getEndereco().getDistanciaKm())) {
            throw new EnderecoForaDeAreaException("Endereço fora da área de entrega do transportador.");
        }
        pedidosAtivos.add(pedido);
        pedido.setEntregador(this);
    }
}