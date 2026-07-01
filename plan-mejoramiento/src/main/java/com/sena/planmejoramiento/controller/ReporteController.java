package com.sena.planmejoramiento.controller;

import com.sena.planmejoramiento.dto.ReporteRequestDTO;
import com.sena.planmejoramiento.dto.ReporteResponseDTO;
import com.sena.planmejoramiento.service.ReporteService;
import com.sena.planmejoramiento.singleton.EstadisticaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * Controller = capa que recibe las peticiones HTTP.
 * Aquí aplicamos MVC porque el controlador no guarda datos directamente,
 * sino que llama al Service.
 */
@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;
    private final EstadisticaService estadisticaService;

    public ReporteController(ReporteService reporteService, EstadisticaService estadisticaService) {
        this.reporteService = reporteService;
        this.estadisticaService = estadisticaService;
    }

    // Crea un nuevo reporte y responde con código 201 Created.
    @PostMapping
    public ResponseEntity<ReporteResponseDTO> crearReporte(@RequestBody ReporteRequestDTO requestDTO) {
        ReporteResponseDTO reporteCreado = reporteService.crearReporte(requestDTO);
        return new ResponseEntity<>(reporteCreado, HttpStatus.CREATED);
    }

    // Lista todos los reportes registrados en la base de datos.
    @GetMapping
    public ResponseEntity<List<ReporteResponseDTO>> listarReportes() {
        return ResponseEntity.ok(reporteService.listarReportes());
    }

    // Busca un reporte por su ID. Si no existe, se lanza una excepción 404.
    @GetMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reporteService.buscarPorId(id));
    }

    // Actualiza un reporte existente usando su ID.
    @PutMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> actualizarReporte(
            @PathVariable Long id,
            @RequestBody ReporteRequestDTO requestDTO) {
        return ResponseEntity.ok(reporteService.actualizarReporte(id, requestDTO));
    }

    // Elimina un reporte y responde con código 204 No Content.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReporte(@PathVariable Long id) {
        reporteService.eliminarReporte(id);
        return ResponseEntity.noContent().build();
    }

    // Muestra las estadísticas globales manejadas por el Singleton.
    @GetMapping("/estadisticas")
    public ResponseEntity<String> obtenerEstadisticas() {
        return ResponseEntity.ok(estadisticaService.obtenerEstadisticas());
    }
}