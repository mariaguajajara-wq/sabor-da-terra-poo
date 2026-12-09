package br.edu.restaurante.model.cupom;

import br.edu.restaurante.model.cardapio.CategoriaItem;
import br.edu.restaurante.model.pedido.Pedido;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Set;

public class Cupom {
    private final String codigo;
    private final BigDecimal percentualDesconto, valorMinimo;
    private final LocalDate validade;
    private final Set<CategoriaItem> categoriasPermitidas;

    public Cupom(String codigo, BigDecimal percentualDesconto, LocalDate validade, BigDecimal valorMinimo, Set<CategoriaItem> categoriasPermitidas) {
        this.codigo = codigo;
        this.percentualDesconto = percentualDesconto;
        this.validade = validade;
        this.valorMinimo = valorMinimo;
        this.categoriasPermitidas = categoriasPermitidas;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isValido(LocalDate data) {
        return !data.isAfter(validade);
    }

    public BigDecimal descontoPara(Pedido pedido) {
        if (!isValido(LocalDate.now()) || pedido.subtotal().compareTo(valorMinimo) < 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal base = pedido.getItens().stream()
                .filter(i -> categoriasPermitidas == null || categoriasPermitidas.contains(i.getItem().getCategoria()))
                .map(i -> i.subtotal())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return base.multiply(percentualDesconto).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}