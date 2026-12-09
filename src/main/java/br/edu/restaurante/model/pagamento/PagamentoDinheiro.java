package br.edu.restaurante.model.pagamento;

import br.edu.restaurante.exception.PagamentoInvalidoException;
import java.math.BigDecimal;

public class PagamentoDinheiro extends Pagamento {
    public PagamentoDinheiro() {
        super(FormaPagamento.DINHEIRO);
    }

    @Override
    public BigDecimal valorCobrado(BigDecimal total) throws PagamentoInvalidoException {
        if (valorPago == null || valorPago.compareTo(total) < 0) {
            throw new PagamentoInvalidoException("Valor pago é menor que o total do pedido.");
        }
        return total;
    }

    @Override
    public BigDecimal troco(BigDecimal total) {
        return valorPago == null ? BigDecimal.ZERO : valorPago.subtract(total);
    }
}