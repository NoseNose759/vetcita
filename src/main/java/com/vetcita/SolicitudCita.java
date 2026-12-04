package com.vetcita;

import java.time.LocalDateTime;

public class SolicitudCita {

    private final String especie;
    private final LocalDateTime fechaHora;
    private final boolean urgencia;
    private final int visitasPrevias;

    public SolicitudCita(String especie, LocalDateTime fechaHora,
                         boolean urgencia, int visitasPrevias) {
        this.especie = especie;
        this.fechaHora = fechaHora;
        this.urgencia = urgencia;
        this.visitasPrevias = visitasPrevias;
    }

    public String getEspecie() {
        return especie;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public boolean isUrgencia() {
        return urgencia;
    }

    public int getVisitasPrevias() {
        return visitasPrevias;
    }
}
