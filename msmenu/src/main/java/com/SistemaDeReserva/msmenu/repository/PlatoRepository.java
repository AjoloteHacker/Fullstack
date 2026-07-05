package com.SistemaDeReserva.msmenu.repository;
import com.SistemaDeReserva.msmenu.model.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
/**
 * Repositorio JPA - PlatoRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Menu.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface PlatoRepository extends JpaRepository<Plato,Long> {
    List<Plato> findByDisponibleTrue();
    List<Plato> findByCategoria(String categoria);
}
