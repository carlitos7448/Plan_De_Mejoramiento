package com.sena.planmejoramiento.factory;

import com.sena.planmejoramiento.dto.ReporteRequestDTO;
import com.sena.planmejoramiento.entity.Reporte;

import java.time.LocalDate;

/*
 * Factory = patrón de diseño encargado de crear objetos.
 * Centraliza la creación de Reporte para evitar repetir código
 * en la capa Service.
 */
public class ReporteFactory {

    // Crea un objeto Reporte utilizando la información recibida desde el DTO.
    public static Reporte crearReporte(ReporteRequestDTO dto) {

        Reporte reporte = new Reporte();

        reporte.setTitulo(dto.getTitulo());
        reporte.setDescripcion(dto.getDescripcion());

        // Dependiendo del tipo recibido, se asigna un valor estándar.
        switch (dto.getTipo().toUpperCase()) {

            case "ACADEMICO":
                reporte.setTipo("ACADEMICO");
                break;

            case "TECNICO":
                reporte.setTipo("TECNICO");
                break;

            case "DISCIPLINARIO":
                reporte.setTipo("DISCIPLINARIO");
                break;

            default:
                reporte.setTipo("GENERAL");
                break;
        }

        // Todo reporte nuevo inicia con estado Pendiente.
        reporte.setEstado("Pendiente");

        // Se registra automáticamente la fecha de creación.
        reporte.setFechaCreacion(LocalDate.now());

        return reporte;
    }
}