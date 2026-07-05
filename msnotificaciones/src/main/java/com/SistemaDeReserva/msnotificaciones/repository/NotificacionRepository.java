package com.SistemaDeReserva.msnotificaciones.repository;
import com.SistemaDeReserva.msnotificaciones.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - NotificacionRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Notificaciones.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface NotificacionRepository extends JpaRepository<Notificacion,Long> {
    List<Notificacion> findByIdCliente(Long idCliente);
    List<Notificacion> findByIdClienteAndLeidaFalse(Long idCliente);
}
