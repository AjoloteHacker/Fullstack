package com.SistemaDeReserva.msreportes.repository;
import com.SistemaDeReserva.msreportes.model.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - ReporteRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Reportes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface ReporteRepository extends JpaRepository<Reporte,Long> {
    List<Reporte> findByTipo(String tipo);
}
