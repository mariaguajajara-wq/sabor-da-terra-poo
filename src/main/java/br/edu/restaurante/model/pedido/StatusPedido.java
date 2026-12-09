package br.edu.restaurante.model.pedido;

public enum StatusPedido {
    RECEBIDO,
    EM_PREPARO,
    A_CAMINHO,
    ENTREGUE,
    CANCELADO;

    public boolean podeTransicionarPara(StatusPedido destino) {
        return switch (this) {
            case RECEBIDO -> destino == EM_PREPARO || destino == CANCELADO;
            case EM_PREPARO -> destino == A_CAMINHO || destino == CANCELADO;
            case A_CAMINHO -> destino == ENTREGUE;
            case ENTREGUE, CANCELADO -> false;
        };
    }
}