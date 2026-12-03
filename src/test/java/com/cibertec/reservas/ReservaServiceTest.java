package com.cibertec.reservas;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaServiceTest {

    @Test
    void RES001_reservaValida() {

        ReservaService servicio = new ReservaService();

        String habitacion = "101";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "El registro ha sido exitoso";


        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );


        assertEquals(esperado, resultado);
    }


    @Test
    void RES002_habitacionInvalida() {

        ReservaService servicio = new ReservaService();

        String habitacion = "401";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "Ingrese una habitación valida";


        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );

        assertEquals(esperado, resultado);
    }

    @Test
    void RES003_nombreInvalido() {

        ReservaService servicio = new ReservaService();

        String habitacion = "101";
        String cliente = "ABC";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";


        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );

        assertEquals(esperado, resultado);
    }

    @Test
    void RES004_fechaInvalida() {

        ReservaService servicio = new ReservaService();

        String habitacion = "101";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now();

        String esperado = "Debe ingresar una fecha valida";

        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );


        assertEquals(esperado, resultado);
    }


    @Test
    void RES005_camposVacios() {

        ReservaService servicio = new ReservaService();

        String habitacion = "";
        String cliente = "Isaac Silva";
        LocalDate fecha = LocalDate.now().plusDays(1);

        String esperado = "Debe ingresar los datos requeridos";


        String resultado = servicio.reservar(
                habitacion, cliente, fecha
        );


        assertEquals(esperado, resultado);
    }
}