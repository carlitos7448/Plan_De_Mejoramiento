package com.sena.planmejoramiento.repository;

import com.sena.planmejoramiento.entity.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * Repository = patrón encargado del acceso a la base de datos.
 * Gracias a JpaRepository heredamos operaciones CRUD sin escribir SQL.
 */
@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Long> {

}