package com.cibertec.reservas;

import java.time.LocalDate;

public class ReservaService {

    private static final String MENSAJE_EXITO =
            "El registro ha sido exitoso";

    private static final String ERROR_DATOS =
            "Debe ingresar los datos requeridos";

    private static final String ERROR_HABITACION =
            "Ingrese una habitación valida";

    private static final String ERROR_CLIENTE =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";

    private static final String ERROR_FECHA =
            "Debe ingresar una fecha valida";

    public String reservar(String habitacion, String cliente, LocalDate fecha) {

        if (faltanDatos(habitacion, cliente, fecha)) {
            return ERROR_DATOS;
        }

        if (!habitacion.matches("[123][0-9]{2}")) {
            return ERROR_HABITACION;
        }

        String nombreLimpio = cliente.replaceAll(
                "[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", ""
        );

        if (nombreLimpio.length() < 4) {
            return ERROR_CLIENTE;
        }

        if (!esFechaValida(fecha)) {
            return ERROR_FECHA;
        }

        return MENSAJE_EXITO;
    }

    private boolean faltanDatos(String habitacion, String cliente, LocalDate fecha) {
        return habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fecha == null;
    }

    private boolean esFechaValida(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now());
    }
}