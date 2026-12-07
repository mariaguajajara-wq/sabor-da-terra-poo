package br.edu.restaurante.model.entrega;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum MeioTransporte {
    MOTO(20.0, new BigDecimal("1.50")),
    BICICLETA(8.0, new BigDecimal("1.00")),
    A_PE(3.0, new BigDecimal("0.50"));

    private final double distanciaMaximaKm;
    private final BigDecimal fatorTaxa;

    MeioTransporte(double distanciaMaximaKm, BigDecimal fatorTaxa) {
        this.distanciaMaximaKm = distanciaMaximaKm;
        this.fatorTaxa = fatorTaxa;
    }

    public boolean atende(double km) {
        return km <= distanciaMaximaKm;
    }

    public BigDecimal calculaTaxa(double km) {
        return BigDecimal.valueOf(5.0 + km).multiply(fatorTaxa).setScale(2, RoundingMode.HALF_UP);
    }
}