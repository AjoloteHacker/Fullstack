package com.SistemaDeReserva.msinventario.repository;
import com.SistemaDeReserva.msinventario.model.ItemInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
/**
 * Repositorio JPA - ItemInventarioRepository.java
 * 
 * Descripcion: Interfaz de repositorio JPA para acceso a datos y persistencia de la entidad Inventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public interface ItemInventarioRepository extends JpaRepository<ItemInventario,Long> {
    @Query("SELECT i FROM ItemInventario i WHERE i.cantidad <= i.stockMinimo")
    List<ItemInventario> findStockBajo();
}
