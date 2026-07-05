package com.SistemaDeReserva.msreservas.repository;
import com.SistemaDeReserva.msreservas.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - ReservaRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Reservas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface ReservaRepository extends JpaRepository<Reserva,Long> {
    List<Reserva> findByIdCliente(Long idCliente);
    List<Reserva> findByEstado(String estado);
}
