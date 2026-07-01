package com.sena.planmejoramiento.dto;

import java.time.LocalDateTime;

public class ErrorResponseDTO {

    private String mensaje;
    private int codigo;
    private LocalDateTime fecha;

    public ErrorResponseDTO(String mensaje, int codigo, LocalDateTime fecha) {
        this.mensaje = mensaje;
        this.codigo = codigo;
        this.fecha = fecha;
    }

    public String getMensaje() {
        return mensaje;
    }

    public int getCodigo() {
        return codigo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}