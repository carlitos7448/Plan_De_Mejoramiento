package com.sena.planmejoramiento.singleton;

import org.springframework.stereotype.Service;

/*
 * Singleton = Spring Boot crea una única instancia de este servicio.
 * Se usa para guardar estadísticas globales de la API durante la ejecución.
 */
@Service
public class EstadisticaService {

    private int reportesCreados = 0;
    private int consultasRealizadas = 0;
    private int reportesActualizados = 0;
    private int reportesEliminados = 0;

    public EstadisticaService() {
        System.out.println("Instancia Singleton creada: " + this.hashCode());
    }

    public void incrementarReportesCreados() {
        reportesCreados++;
    }

    public void incrementarConsultasRealizadas() {
        consultasRealizadas++;
    }

    public void incrementarReportesActualizados() {
        reportesActualizados++;
    }

    public void incrementarReportesEliminados() {
        reportesEliminados++;
    }

    public String obtenerEstadisticas() {
        return "Reportes creados: " + reportesCreados +
                " | Consultas realizadas: " + consultasRealizadas +
                " | Reportes actualizados: " + reportesActualizados +
                " | Reportes eliminados: " + reportesEliminados;
    }
}