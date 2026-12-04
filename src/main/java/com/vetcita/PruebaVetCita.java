package com.vetcita;

import java.io.IOException;
import java.util.List;

public class PruebaVetCita {

    public static void main(String[] args) {

        CalculadoraCosto calculadora = new CalculadoraCosto();

        List<SolicitudCita> solicitudes = List.of(
                new SolicitudCita("PERRO", 8, false, 2),
                new SolicitudCita("GATO", 10, true, 5),
                new SolicitudCita("AVE", 17, false, 6),
                new SolicitudCita("PERRO", 7, false, 1),
                new SolicitudCita("CABALLO", 12, false, 0),
                new SolicitudCita("GATO", 18, true, 3)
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

            System.out.println("\nArchivo resumen-citas.txt guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}
