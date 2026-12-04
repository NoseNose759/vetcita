package com.vetcita;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CalculadoraCosto {

    // Constantes del negocio
    private static final int HORA_APERTURA = 8;
    private static final int HORA_CIERRE = 17;

    private static final BigDecimal PORCENTAJE_RECARGO =
            new BigDecimal("0.40");

    private static final int MINIMO_VISITAS = 5;

    private static final BigDecimal MONTO_DESCUENTO =
            new BigDecimal("10.00");

    // Calcular el costo de una cita
    public BigDecimal calcularCosto(
            Especie especie,
            int hora,
            boolean urgencia,
            int visitasPrevias
    ) throws CitaException {

        validarHorario(hora);

        if (especie == null) {
            throw new EspecieNoAtendidaException("null");
        }

        BigDecimal costo = especie.getTarifaBase();

        if (urgencia) {
            costo = aplicarRecargo(costo);
        }

        costo = aplicarDescuento(costo, visitasPrevias);

        return costo.setScale(2, RoundingMode.HALF_UP);
    }

    // Validar horario de atención
    private void validarHorario(int hora)
            throws HorarioNoAtendidoException {

        if (hora < HORA_APERTURA || hora > HORA_CIERRE) {
            throw new HorarioNoAtendidoException(hora);
        }
    }

    // Aplicar recargo del 40 %
    private BigDecimal aplicarRecargo(BigDecimal costo) {

        return costo.add(costo.multiply(PORCENTAJE_RECARGO));
    }

    // Aplicar descuento por cliente frecuente
    private BigDecimal aplicarDescuento(
            BigDecimal costo,
            int visitasPrevias
    ) {

        if (visitasPrevias >= MINIMO_VISITAS) {
            return costo.subtract(MONTO_DESCUENTO);
        }

        return costo;
    }

    // Procesar una lista de solicitudes
    public ResumenLote procesarLote(List<SolicitudCita> solicitudes) {

        ResumenLote resumen = new ResumenLote();

        for (SolicitudCita solicitud : solicitudes) {

            try {
                Especie especie;

                try {
                    especie = Especie.valueOf(
                            solicitud.getEspecie().trim().toUpperCase()
                    );

                } catch (IllegalArgumentException e) {

                    throw new EspecieNoAtendidaException(
                            solicitud.getEspecie()
                    );
                }

                BigDecimal costo = calcularCosto(
                        especie,
                        solicitud.getHora(),
                        solicitud.isUrgencia(),
                        solicitud.getVisitasPrevias()
                );

                String detalle = solicitud.getEspecie()
                        + " - Hora: " + solicitud.getHora()
                        + ":00 - Costo: S/ " + costo;

                resumen.agregarAceptada(detalle, costo);

            } catch (CitaException e) {

                String rechazo = solicitud.getEspecie()
                        + " - Hora: " + solicitud.getHora()
                        + ":00 - Motivo: " + e.getMessage();

                resumen.agregarRechazada(rechazo);
            }
        }

        return resumen;
    }

    // Guardar el resumen en un archivo
    public void guardarResumen(
            ResumenLote resumen,
            String nombreArchivo
    ) throws IOException {

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(Path.of(nombreArchivo))) {

            escritor.write("===== RESUMEN DE CITAS =====");
            escritor.newLine();

            escritor.write("\nCITAS ACEPTADAS:");
            escritor.newLine();

            for (String cita : resumen.getAceptadas()) {
                escritor.write(cita);
                escritor.newLine();
            }

            escritor.write("\nCITAS RECHAZADAS:");
            escritor.newLine();

            for (String cita : resumen.getRechazadas()) {
                escritor.write(cita);
                escritor.newLine();
            }

            escritor.write("\nMONTO TOTAL: S/ "
                    + resumen.getMontoTotal().setScale(2, RoundingMode.HALF_UP));
            escritor.newLine();
        }
    }
}
