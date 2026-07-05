package com.SistemaDeReserva.mspagos.repository;
import com.SistemaDeReserva.mspagos.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
/**
 * Repositorio JPA - PagoRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Pagos.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface PagoRepository extends JpaRepository<Pago,Long> {
    List<Pago> findByIdReserva(Long idReserva);
    Optional<Pago> findByIdReservaAndEstado(Long idReserva,String estado);
}
