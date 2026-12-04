package com.vetcita;

public class HorarioNoAtendidoException extends CitaException {

    public HorarioNoAtendidoException(int hora) {
        super("Horario no atendido: " + hora + ":00");
    }
}
