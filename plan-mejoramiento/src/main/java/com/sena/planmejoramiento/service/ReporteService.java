package com.sena.planmejoramiento.service;

import com.sena.planmejoramiento.dto.ReporteRequestDTO;
import com.sena.planmejoramiento.dto.ReporteResponseDTO;
import com.sena.planmejoramiento.entity.Reporte;
import com.sena.planmejoramiento.exception.ReporteNoEncontradoException;
import com.sena.planmejoramiento.factory.ReporteFactory;
import com.sena.planmejoramiento.repository.ReporteRepository;
import com.sena.planmejoramiento.singleton.EstadisticaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Service = capa de lógica de negocio.
 * Aquí se conectan DTO, Factory, Repository y Singleton.
 */
@Service
public class ReporteService {

    private final ReporteRepository reporteRepository;
    private final EstadisticaService estadisticaService;

    public ReporteService(ReporteRepository reporteRepository, EstadisticaService estadisticaService) {
        this.reporteRepository = reporteRepository;
        this.estadisticaService = estadisticaService;
    }

    // Crea un reporte usando Factory, lo guarda con Repository y actualiza el Singleton.
    public ReporteResponseDTO crearReporte(ReporteRequestDTO requestDTO) {
        Reporte reporte = ReporteFactory.crearReporte(requestDTO);
        Reporte reporteGuardado = reporteRepository.save(reporte);

        estadisticaService.incrementarReportesCreados();

        return convertirAResponseDTO(reporteGuardado);
    }

    // Consulta todos los reportes y los convierte a DTO de respuesta.
    public List<ReporteResponseDTO> listarReportes() {
        estadisticaService.incrementarConsultasRealizadas();

        return reporteRepository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    // Busca un reporte por ID o lanza una excepción personalizada si no existe.
    public ReporteResponseDTO buscarPorId(Long id) {
        estadisticaService.incrementarConsultasRealizadas();

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new ReporteNoEncontradoException(id));

        return convertirAResponseDTO(reporte);
    }

    // Actualiza los datos principales de un reporte existente.
    public ReporteResponseDTO actualizarReporte(Long id, ReporteRequestDTO requestDTO) {
        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new ReporteNoEncontradoException(id));

        reporte.setTitulo(requestDTO.getTitulo());
        reporte.setDescripcion(requestDTO.getDescripcion());
        reporte.setTipo(requestDTO.getTipo());

        Reporte reporteActualizado = reporteRepository.save(reporte);

        estadisticaService.incrementarReportesActualizados();

        return convertirAResponseDTO(reporteActualizado);
    }

    // Elimina un reporte existente y actualiza las estadísticas.
    public void eliminarReporte(Long id) {
        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new ReporteNoEncontradoException(id));

        reporteRepository.delete(reporte);

        estadisticaService.incrementarReportesEliminados();
    }

    // Convierte una entidad Reporte en un DTO de respuesta.
    private ReporteResponseDTO convertirAResponseDTO(Reporte reporte) {
        return new ReporteResponseDTO(
                reporte.getId(),
                reporte.getTitulo(),
                reporte.getDescripcion(),
                reporte.getTipo(),
                reporte.getEstado(),
                reporte.getFechaCreacion()
        );
    }
}