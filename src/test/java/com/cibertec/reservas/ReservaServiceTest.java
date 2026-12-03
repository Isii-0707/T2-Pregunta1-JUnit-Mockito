package com.cibertec.reservas;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaServiceTest {

    @Test
    void RES001_reservaValida() {
        // Arrange
        ReservaService servicio = new ReservaService();

        String habitacion = "101";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "El registro ha sido exitoso";

        // Act
        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );

        // Assert
        assertEquals(esperado, resultado);
    }


    @Test
    void RES002_habitacionInvalida() {
        // Arrange
        ReservaService servicio = new ReservaService();

        String habitacion = "401";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "Ingrese una habitación valida";

        // Act
        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );

        // Assert
        assertEquals(esperado, resultado);
    }
}