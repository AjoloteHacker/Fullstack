package com.SistemaDeReserva.msclientes.repository;
import com.SistemaDeReserva.msclientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
/**
 * Repositorio JPA - ClienteRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Clientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface ClienteRepository extends JpaRepository<Cliente,Long> {
    List<Cliente> findByActivoTrue();
    boolean existsByEmail(String email);
    Optional<Cliente> findByEmail(String email);
}
