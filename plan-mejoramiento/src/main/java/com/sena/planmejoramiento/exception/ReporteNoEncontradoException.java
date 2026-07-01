package com.sena.planmejoramiento.exception;

/*
 * Excepción personalizada que se lanza cuando
 * un reporte no existe en la base de datos.
 */
public class ReporteNoEncontradoException extends RuntimeException {

    public ReporteNoEncontradoException(Long id) {
        super("Reporte no encontrado con ID: " + id);
    }
}