package com.cibertec.reservas;

import java.time.LocalDate;

public class ReservaService {

    private static final String MENSAJE_EXITO =
            "El registro ha sido exitoso";

    public String reservar(String habitacion, String cliente, LocalDate fecha) {

        if (habitacion == null || cliente == null || fecha == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return MENSAJE_EXITO;
    }
}