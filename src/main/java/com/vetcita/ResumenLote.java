package com.vetcita;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ResumenLote {

    private final List<String> aceptadas = new ArrayList<>();
    private final List<String> rechazadas = new ArrayList<>();
    private BigDecimal montoTotal = BigDecimal.ZERO;

    public void agregarAceptada(String detalle, BigDecimal costo) {
        aceptadas.add(detalle);
        montoTotal = montoTotal.add(costo);
    }

    public void agregarRechazada(String detalle) {
        rechazadas.add(detalle);
    }

    public List<String> getAceptadas() {
        return aceptadas;
    }

    public List<String> getRechazadas() {
        return rechazadas;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }
}
