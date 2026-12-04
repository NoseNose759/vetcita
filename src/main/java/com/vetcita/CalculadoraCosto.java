package com.vetcita;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CalculadoraCosto {

    private static final LocalTime HORA_APERTURA =
            LocalTime.of(8, 0);

    private static final LocalTime HORA_CIERRE =
            LocalTime.of(17, 0);

    private static final BigDecimal PORCENTAJE_RECARGO =
            new BigDecimal("0.40");

    private static final int MINIMO_VISITAS = 5;

    private static final BigDecimal MONTO_DESCUENTO =
            new BigDecimal("10.00");

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public BigDecimal calcularCosto(
            Especie especie,
            LocalDateTime fechaHora,
            boolean urgencia,
            int visitasPrevias
    ) throws CitaException {

        validarHorario(fechaHora);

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

    private void validarHorario(LocalDateTime fechaHora)
            throws HorarioNoAtendidoException {

        if (fechaHora.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new HorarioNoAtendidoException(fechaHora);
        }

        LocalTime hora = fechaHora.toLocalTime();

        if (hora.isBefore(HORA_APERTURA)
                || hora.isAfter(HORA_CIERRE)) {
            throw new HorarioNoAtendidoException(fechaHora);
        }
    }

    private BigDecimal aplicarRecargo(BigDecimal costo) {
        return costo.add(costo.multiply(PORCENTAJE_RECARGO));
    }

    private BigDecimal aplicarDescuento(
            BigDecimal costo,
            int visitasPrevias
    ) {
        if (visitasPrevias >= MINIMO_VISITAS) {
            return costo.subtract(MONTO_DESCUENTO);
        }

        return costo;
    }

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
                        solicitud.getFechaHora(),
                        solicitud.isUrgencia(),
                        solicitud.getVisitasPrevias()
                );

                String detalle = solicitud.getEspecie()
                        + " - Fecha: "
                        + solicitud.getFechaHora().format(FORMATO_FECHA)
                        + " - Costo: S/ " + costo;

                resumen.agregarAceptada(detalle, costo);

            } catch (CitaException e) {

                String rechazo = solicitud.getEspecie()
                        + " - Fecha: "
                        + solicitud.getFechaHora().format(FORMATO_FECHA)
                        + " - Motivo: " + e.getMessage();

                resumen.agregarRechazada(rechazo);
            }
        }

        return resumen;
    }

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
