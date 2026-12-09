package br.edu.restaurante.model.pagamento;

import br.edu.restaurante.exception.PagamentoInvalidoException;
import br.edu.restaurante.model.cardapio.Bebida;
import br.edu.restaurante.model.pedido.Pedido;
import java.math.BigDecimal;

public class PagamentoValeRefeicao extends Pagamento {
    private final BigDecimal limitePorPedido;

    public PagamentoValeRefeicao(BigDecimal limitePorPedido) {
        super(FormaPagamento.VALE_REFEICAO);
        this.limitePorPedido = limitePorPedido;
    }

    @Override
    public BigDecimal valorCobrado(BigDecimal total) {
        return total;
    }

    @Override
    public void validar(BigDecimal total, Pedido pedido) throws PagamentoInvalidoException {
        if (total.compareTo(limitePorPedido) > 0) {
            throw new PagamentoInvalidoException("Vale-refeição excede o limite por pedido.");
        }
        
        boolean temAlcool = pedido.getItens().stream()
                .anyMatch(i -> i.getItem() instanceof Bebida b && b.isAlcoolico());
                
        if (temAlcool) {
            throw new PagamentoInvalidoException("Vale-refeição não paga bebida alcoólica.");
        }
    }
}