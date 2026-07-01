package com.sena.planmejoramiento.dto;

import java.time.LocalDate;

/*
 * DTO de salida.
 * Devuelve únicamente la información necesaria al cliente.
 */
public class ReporteResponseDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private String tipo;
    private String estado;
    private LocalDate fechaCreacion;

    public ReporteResponseDTO() {
    }

    public ReporteResponseDTO(Long id, String titulo, String descripcion, String tipo, String estado, LocalDate fechaCreacion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }
}