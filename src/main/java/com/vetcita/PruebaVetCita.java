package com.vetcita;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class PruebaVetCita {

    public static void main(String[] args) {

        CalculadoraCosto calculadora = new CalculadoraCosto();

        List<SolicitudCita> solicitudes = List.of(

                new SolicitudCita("PERRO",
                        LocalDateTime.of(2026, 12, 7, 8, 0), false, 2),

                new SolicitudCita("GATO",
                        LocalDateTime.of(2026, 12, 7, 10, 0), true, 5),

                new SolicitudCita("AVE",
                        LocalDateTime.of(2026, 12, 7, 17, 0), false, 6),

                new SolicitudCita("PERRO",
                        LocalDateTime.of(2026, 12, 7, 7, 0), false, 1),

                new SolicitudCita("CABALLO",
                        LocalDateTime.of(2026, 12, 7, 12, 0), false, 0),

                new SolicitudCita("GATO",
                        LocalDateTime.of(2026, 12, 7, 18, 0), true, 3),

                // Primera prueba de domingo: debe ser rechazada
                new SolicitudCita("PERRO",
                        LocalDateTime.of(2026, 12, 6, 10, 0), false, 2),

                // Segunda prueba de domingo: también debe ser rechazada
                new SolicitudCita("GATO",
                        LocalDateTime.of(2026, 12, 6, 14, 0), true, 3)
        );

        ResumenLote resumen = calculadora.procesarLote(solicitudes);

        System.out.println("===== CITAS ACEPTADAS =====");

        resumen.getAceptadas().forEach(System.out::println);

        System.out.println("\n===== CITAS RECHAZADAS =====");

        resumen.getRechazadas().forEach(System.out::println);

        System.out.println("\nMONTO TOTAL: S/ "
                + resumen.getMontoTotal());

        try {
            calculadora.guardarResumen(
                    resumen,
                    "resumen-citas.txt"
            );

            System.out.println(
                    "\nArchivo resumen-citas.txt guardado correctamente."
            );

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}