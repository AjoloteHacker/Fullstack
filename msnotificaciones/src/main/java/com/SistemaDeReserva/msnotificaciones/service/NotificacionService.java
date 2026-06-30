package com.SistemaDeReserva.msnotificaciones.service;
import com.SistemaDeReserva.msnotificaciones.dto.*;
import com.SistemaDeReserva.msnotificaciones.exception.NotificacionNotFoundException;
import com.SistemaDeReserva.msnotificaciones.model.Notificacion;
import com.SistemaDeReserva.msnotificaciones.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificacionService {
    private final NotificacionRepository repo;

    public List<NotificacionResponseDTO> obtenerTodas() {
        log.info("Obteniendo todas las notificaciones");
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<NotificacionResponseDTO> porCliente(Long idCliente) {
        log.info("Obteniendo notificaciones del cliente ID: {}", idCliente);
        return repo.findByIdCliente(idCliente).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<NotificacionResponseDTO> noLeidas(Long idCliente) {
        log.info("Obteniendo notificaciones no leidas del cliente ID: {}", idCliente);
        return repo.findByIdClienteAndLeidaFalse(idCliente).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public NotificacionResponseDTO crear(NotificacionRequestDTO dto) {
        log.info("Creando notificacion: {}", dto);
        Notificacion n = Notificacion.builder()
                .idCliente(dto.getIdCliente())
                .tipo(dto.getTipo())
                .mensaje(dto.getMensaje())
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();
        NotificacionResponseDTO result = toDTO(repo.save(n));
        log.info("Notificacion creada con ID: {}", result.getIdNotificacion());
        return result;
    }

    public NotificacionResponseDTO marcarLeida(Long id) {
        log.info("Marcando como leida la notificacion ID: {}", id);
        Notificacion n = repo.findById(id).orElseThrow(() -> new NotificacionNotFoundException(id));
        n.setLeida(true);
        return toDTO(repo.save(n));
    }

    public NotificacionResponseDTO actualizar(Long id, NotificacionRequestDTO dto) {
        log.info("Actualizando notificacion ID: {}", id);
        Notificacion n = repo.findById(id).orElseThrow(() -> new NotificacionNotFoundException(id));
        n.setTipo(dto.getTipo());
        n.setMensaje(dto.getMensaje());
        return toDTO(repo.save(n));
    }

    public void eliminar(Long id) {
        log.info("Eliminando notificacion ID: {}", id);
        repo.findById(id).orElseThrow(() -> new NotificacionNotFoundException(id));
        repo.deleteById(id);
    }

    private NotificacionResponseDTO toDTO(Notificacion n) {
        return NotificacionResponseDTO.builder()
                .idNotificacion(n.getIdNotificacion())
                .idCliente(n.getIdCliente())
                .tipo(n.getTipo())
                .mensaje(n.getMensaje())
                .fechaEnvio(n.getFechaEnvio())
                .leida(n.getLeida())
                .build();
    }
}
