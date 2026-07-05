package com.SistemaDeReserva.msmesas.repository;
import com.SistemaDeReserva.msmesas.model.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - MesaRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Mesas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface MesaRepository extends JpaRepository<Mesa,Long> {
    List<Mesa> findByDisponibleTrue();
    boolean existsByNumero(Integer numero);
}
