package br.edu.restaurante.model.pagamento;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagamentoPix extends Pagamento {
    private final BigDecimal percentualDesconto;

    public PagamentoPix(BigDecimal percentualDesconto) {
        super(FormaPagamento.PIX);
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public BigDecimal valorCobrado(BigDecimal total) {
        return total.multiply(BigDecimal.ONE.subtract(percentualDesconto.divide(BigDecimal.valueOf(100))))
                .setScale(2, RoundingMode.HALF_UP);
    }
}