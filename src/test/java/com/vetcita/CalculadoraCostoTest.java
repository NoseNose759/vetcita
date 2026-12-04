package com.vetcita;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraCostoTest {

    private CalculadoraCosto calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCosto();
    }

    @Test
    void debeCalcularTarifaDePerro() throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.PERRO,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 0
        );

        assertEquals(new BigDecimal("60.00"), resultado);
    }

    @Test
    void debeCalcularTarifaDeGato() throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.GATO,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 0
        );

        assertEquals(new BigDecimal("50.00"), resultado);
    }

    @Test
    void debeCalcularTarifaDeAve() throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.AVE,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 0
        );

        assertEquals(new BigDecimal("45.00"), resultado);
    }

    @Test
    void debeAplicarRecargoPorUrgencia() throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.GATO,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                true, 0
        );

        assertEquals(new BigDecimal("70.00"), resultado);
    }

    @Test
    void debeAplicarDescuentoDesdeCincoVisitas() throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.AVE,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 5
        );

        assertEquals(new BigDecimal("35.00"), resultado);
    }

    @Test
    void debeRechazarHorarioAntesDeApertura() {
        assertThrows(HorarioNoAtendidoException.class, () ->
                calculadora.calcularCosto(
                        Especie.PERRO,
                        LocalDateTime.of(2026, 12, 7, 7, 0),
                        false, 0
                )
        );
    }

    @Test
    void debeRechazarDomingo() {
        assertThrows(HorarioNoAtendidoException.class, () ->
                calculadora.calcularCosto(
                        Especie.PERRO,
                        LocalDateTime.of(2026, 12, 6, 10, 0),
                        false, 0
                )
        );
    }

    @Test
    void debeAplicarDescuentoDeVeinteSolesDesdeDiezVisitas()
            throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.PERRO,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 10
        );

        assertEquals(new BigDecimal("40.00"), resultado);
    }

    @Test
    void debeMantenerCostoMinimoDeTreintaSoles()
            throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.AVE,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                false, 10
        );

        assertEquals(new BigDecimal("30.00"), resultado);
    }

    @Test
    void debeCombinarUrgenciaYDescuentoDeVeinteSoles()
            throws CitaException {
        BigDecimal resultado = calculadora.calcularCosto(
                Especie.PERRO,
                LocalDateTime.of(2026, 12, 7, 10, 0),
                true, 10
        );

        assertEquals(new BigDecimal("64.00"), resultado);
    }
}
