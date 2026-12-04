package com.vetcita;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HorarioNoAtendidoException extends CitaException {

    public HorarioNoAtendidoException(LocalDateTime fechaHora) {
        super("Horario no atendido: "
                + fechaHora.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
    }
}
