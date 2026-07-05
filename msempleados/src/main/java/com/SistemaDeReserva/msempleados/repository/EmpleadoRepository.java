package com.SistemaDeReserva.msempleados.repository;
import com.SistemaDeReserva.msempleados.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - EmpleadoRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Empleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {
    List<Empleado> findByActivoTrue();
    List<Empleado> findByCargo(String cargo);
    boolean existsByEmail(String email);
}
