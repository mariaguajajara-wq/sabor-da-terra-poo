package br.edu.restaurante.model.pagamento;

import br.edu.restaurante.exception.PagamentoInvalidoException;
import br.edu.restaurante.model.pedido.Pedido;
import java.math.BigDecimal;

public abstract class Pagamento {
    protected BigDecimal valorPago;
    protected final FormaPagamento forma;

    protected Pagamento(FormaPagamento forma) {
        this.forma = forma;
    }

    public FormaPagamento getForma() { return forma; }
    
    // ADICIONE ESTA LINHA AQUI:
    public BigDecimal getValorPago() { return valorPago; }
    
    public void setValorPago(BigDecimal valorPago) { this.valorPago = valorPago; }

    public abstract BigDecimal valorCobrado(BigDecimal total) throws PagamentoInvalidoException;

    public BigDecimal troco(BigDecimal total) {
        return BigDecimal.ZERO;
    }

    public void validar(BigDecimal total, Pedido pedido) throws PagamentoInvalidoException {
        // Regra padrão: nada a validar
    }
}