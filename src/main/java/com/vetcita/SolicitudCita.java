package com.vetcita;

public class SolicitudCita {

    private final String especie;
    private final int hora;
    private final boolean urgencia;
    private final int visitasPrevias;

    public SolicitudCita(String especie, int hora,
                         boolean urgencia, int visitasPrevias) {
        this.especie = especie;
        this.hora = hora;
        this.urgencia = urgencia;
        this.visitasPrevias = visitasPrevias;
    }

    public String getEspecie() {
        return especie;
    }

    public int getHora() {
        return hora;
    }

    public boolean isUrgencia() {
        return urgencia;
    }

    public int getVisitasPrevias() {
        return visitasPrevias;
    }
}
