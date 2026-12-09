package br.edu.restaurante.model.pagamento;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoCartao extends Pagamento {
    private final int parcelas;

    public PagamentoCartao(int parcelas) {
        super(FormaPagamento.CARTAO);
        this.parcelas = parcelas;
    }

    @Override
    public BigDecimal valorCobrado(BigDecimal total) {
        return total;
    }

    public BigDecimal valorParcela() {
        if (valorPago == null) {
            return BigDecimal.ZERO;
        }
        return valorPago.divide(BigDecimal.valueOf(parcelas), 2, RoundingMode.HALF_UP);
    }

    public int getParcelas() {
        return parcelas;
    }
}