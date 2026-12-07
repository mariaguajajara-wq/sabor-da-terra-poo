package br.edu.restaurante.model.pedido;

import br.edu.restaurante.exception.*;
import br.edu.restaurante.model.cardapio.Bebida;
import br.edu.restaurante.model.cardapio.CardapioItem;
import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.cupom.Cupom;
import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.model.pagamento.Pagamento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final int numero;
    private final LocalDateTime dataHora;
    private StatusPedido status;
    private final Cliente cliente;
    private final List<ItemPedido> itens = new ArrayList<>();
    private Cupom cupom;
    private Pagamento pagamento;
    private Entregador entregador;

    public Pedido(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.dataHora = LocalDateTime.now();
        this.status = StatusPedido.RECEBIDO;
    }

    public int getNumero() { return numero; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusPedido getStatus() { return status; }
    public Cliente getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return itens; }
    public Pagamento getPagamento() { return pagamento; }
    public void setCupom(Cupom cupom) { this.cupom = cupom; }
    public void setPagamento(Pagamento pagamento) { this.pagamento = pagamento; }
    public void setEntregador(Entregador entregador) { this.entregador = entregador; }

    public void adicionarItem(CardapioItem item, int qtd) throws ItemIndisponivelException, IdadeNaoPermitidaException {
        if (qtd <= 0) throw new ItemIndisponivelException("Quantidade deve ser maior que zero.");
        if (!item.estaDisponivel()) throw new ItemIndisponivelException("Item esgotado ou fora de linha.");
        if (item instanceof Bebida b && b.isAlcoolico() && !cliente.isMaiorDeIdade()) {
            throw new IdadeNaoPermitidaException("Cliente menor de idade não pode pedir bebida alcoólica.");
        }
        itens.add(new ItemPedido(item, qtd));
    }

    public BigDecimal subtotal() {
        return itens.stream().map(ItemPedido::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal desconto() {
        return cupom == null ? BigDecimal.ZERO : cupom.descontoPara(this);
    }

    public BigDecimal taxaEntrega() {
        return entregador == null ? BigDecimal.ZERO : entregador.getMeioTransporte().calculaTaxa(cliente.getEndereco().getDistanciaKm());
    }

    public BigDecimal total() {
        return subtotal().subtract(desconto()).add(taxaEntrega());
    }

    public void avancarStatus() {
        StatusPedido proximo = switch (status) {
            case RECEBIDO -> StatusPedido.EM_PREPARO;
            case EM_PREPARO -> StatusPedido.A_CAMINHO;
            case A_CAMINHO -> StatusPedido.ENTREGUE;
            default -> status;
        };
        if (status.podeTransicionarPara(proximo)) status = proximo;
    }

    public void cancelar() throws CancelamentoNaoPermitidoException {
        if (!status.podeTransicionarPara(StatusPedido.CANCELADO)) {
            throw new CancelamentoNaoPermitidoException("Pedido já saiu para entrega.");
        }
        status = StatusPedido.CANCELADO;
    }
}