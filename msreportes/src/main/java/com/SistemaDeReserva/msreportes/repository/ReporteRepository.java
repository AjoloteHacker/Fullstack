package com.SistemaDeReserva.msreportes.repository;
import com.SistemaDeReserva.msreportes.model.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReporteRepository extends JpaRepository<Reporte,Long> {
    List<Reporte> findByTipo(String tipo);
}
