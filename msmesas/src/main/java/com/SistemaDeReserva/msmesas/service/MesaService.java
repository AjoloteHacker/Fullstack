package com.SistemaDeReserva.msmesas.service;
import com.SistemaDeReserva.msmesas.dto.*;
import com.SistemaDeReserva.msmesas.exception.MesaNotFoundException;
import com.SistemaDeReserva.msmesas.model.Mesa;
import com.SistemaDeReserva.msmesas.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Negocio - MesaService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msmesas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio msmesas.
     * @return ResponseEntity con la lista de elementos
     */
    public List<MesaResponseDTO> obtenerTodas() {
        log.info("Obteniendo todas las mesas");
        List<MesaResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total mesas encontradas: {}", result.size());
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<MesaResponseDTO> disponibles() {
        log.info("Obteniendo mesas disponibles");
        List<MesaResponseDTO> result = repo.findByDisponibleTrue().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total mesas disponibles: {}", result.size());
        return result;
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public MesaResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo mesa por ID: {}", id);
        MesaResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new MesaNotFoundException(id)));
        log.info("Mesa encontrada: {}", result.getIdMesa());
        return result;
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    public MesaResponseDTO crear(MesaRequestDTO dto) {
        log.info("Creando mesa numero: {}", dto.getNumero());
        boolean numeroExiste = repo.findAll().stream()
                .anyMatch(m -> m.getNumero() != null && m.getNumero().equals(dto.getNumero()));
        if (numeroExiste) {
            throw new IllegalArgumentException("Ya existe una mesa con el numero: " + dto.getNumero());
        }
        Mesa m = Mesa.builder()
                .numero(dto.getNumero())
                .capacidad(dto.getCapacidad())
                .ubicacion(dto.getUbicacion())
                .disponible(true)
                .build();
        MesaResponseDTO result = toDTO(repo.save(m));
        log.info("Mesa creada con ID: {}", result.getIdMesa());
        return result;
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    public MesaResponseDTO actualizar(Long id, MesaRequestDTO dto) {
        log.info("Actualizando mesa ID: {}", id);
        Mesa m = repo.findById(id).orElseThrow(() -> new MesaNotFoundException(id));
        boolean numeroExiste = repo.findAll().stream()
                .anyMatch(x -> x.getNumero() != null && x.getNumero().equals(dto.getNumero()) && !x.getIdMesa().equals(id));
        if (numeroExiste) {
            throw new IllegalArgumentException("Ya existe otra mesa con el numero: " + dto.getNumero());
        }
        m.setNumero(dto.getNumero());
        m.setCapacidad(dto.getCapacidad());
        m.setUbicacion(dto.getUbicacion());
        MesaResponseDTO result = toDTO(repo.save(m));
        log.info("Mesa actualizada con ID: {}", result.getIdMesa());
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public MesaResponseDTO cambiarDisponibilidad(Long id, Boolean disponible) {
        log.info("Cambiando disponibilidad de mesa ID: {} a {}", id, disponible);
        Mesa m = repo.findById(id).orElseThrow(() -> new MesaNotFoundException(id));
        m.setDisponible(disponible);
        MesaResponseDTO result = toDTO(repo.save(m));
        log.info("Disponibilidad de mesa ID: {} actualizada a {}", id, disponible);
        return result;
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void eliminar(Long id) {
        log.info("Eliminando mesa ID: {}", id);
        repo.findById(id).orElseThrow(() -> new MesaNotFoundException(id));
        repo.deleteById(id);
        log.info("Mesa ID: {} eliminada correctamente", id);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    private MesaResponseDTO toDTO(Mesa m) {
        return MesaResponseDTO.builder()
                .idMesa(m.getIdMesa())
                .numero(m.getNumero())
                .capacidad(m.getCapacidad())
                .ubicacion(m.getUbicacion())
                .disponible(m.getDisponible())
                .build();
    }
}
