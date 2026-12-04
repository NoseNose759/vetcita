package com.vetcita;

public class EspecieNoAtendidaException extends CitaException {

    public EspecieNoAtendidaException(String especie) {
        super("Especie no atendida: " + especie);
    }
}
