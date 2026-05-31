package com.usuarios.usuarios.service;

import com.usuarios.usuarios.dto.TareaRequest;
import com.usuarios.usuarios.dto.TareaResponse;
import com.usuarios.usuarios.dto.TareasAgrupadasResponse;
import com.usuarios.usuarios.entity.Tarea;
import com.usuarios.usuarios.entity.Usuario;
import com.usuarios.usuarios.exception.RecursoNoEncontradoException;
import com.usuarios.usuarios.model.EstadoTarea;
import com.usuarios.usuarios.model.PrioridadTarea;
import com.usuarios.usuarios.repository.TareaRepository;
import com.usuarios.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Lógica de negocio de tareas: CRUD, filtros, agrupación por estado.
 * El parámetro emailUsuario viene del JWT (usuario autenticado).
 */
@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository tareaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public TareaResponse crear(String emailUsuario, TareaRequest request) {
        Usuario usuario = obtenerUsuario(emailUsuario);

        Tarea tarea = Tarea.builder()
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .fechaVencimiento(request.getFechaVencimiento())
                .prioridad(request.getPrioridad())
                .estado(request.getEstado() != null ? request.getEstado() : EstadoTarea.PENDIENTE)
                .usuario(usuario)
                .build();

        return TareaResponse.fromEntity(tareaRepository.save(tarea));
    }

    /**
     * Lista tareas del usuario con filtros opcionales y las agrupa en tres listas.
     */
    @Transactional(readOnly = true)
    public TareasAgrupadasResponse listarAgrupadas(
            String emailUsuario, EstadoTarea estado, PrioridadTarea prioridad, String busqueda) {

        Usuario usuario = obtenerUsuario(emailUsuario);
        List<Tarea> tareas = tareaRepository.buscarConFiltros(
                usuario.getId(), estado, prioridad, busqueda);

        List<TareaResponse> pendientes = tareas.stream()
                .filter(t -> t.getEstado() == EstadoTarea.PENDIENTE)
                .map(TareaResponse::fromEntity)
                .toList();

        List<TareaResponse> enProgreso = tareas.stream()
                .filter(t -> t.getEstado() == EstadoTarea.EN_PROGRESO)
                .map(TareaResponse::fromEntity)
                .toList();

        List<TareaResponse> completadas = tareas.stream()
                .filter(t -> t.getEstado() == EstadoTarea.COMPLETADA)
                .map(TareaResponse::fromEntity)
                .toList();

        return TareasAgrupadasResponse.builder()
                .pendientes(pendientes)
                .enProgreso(enProgreso)
                .completadas(completadas)
                .total(tareas.size())
                .build();
    }

    @Transactional(readOnly = true)
    public TareaResponse obtenerPorId(String emailUsuario, Long id) {
        Tarea tarea = obtenerTareaDelUsuario(emailUsuario, id);
        return TareaResponse.fromEntity(tarea);
    }

    @Transactional
    public TareaResponse actualizar(String emailUsuario, Long id, TareaRequest request) {
        Tarea tarea = obtenerTareaDelUsuario(emailUsuario, id);

        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setFechaVencimiento(request.getFechaVencimiento());
        tarea.setPrioridad(request.getPrioridad());
        if (request.getEstado() != null) {
            tarea.setEstado(request.getEstado());
        }

        return TareaResponse.fromEntity(tareaRepository.save(tarea));
    }

    @Transactional
    public void eliminar(String emailUsuario, Long id) {
        Tarea tarea = obtenerTareaDelUsuario(emailUsuario, id);
        tareaRepository.delete(tarea);
    }

    /** Atajo del ejercicio: marcar tarea como COMPLETADA sin enviar todo el cuerpo PUT. */
    @Transactional
    public TareaResponse marcarCompletada(String emailUsuario, Long id) {
        Tarea tarea = obtenerTareaDelUsuario(emailUsuario, id);
        tarea.setEstado(EstadoTarea.COMPLETADA);
        return TareaResponse.fromEntity(tareaRepository.save(tarea));
    }

    private Usuario obtenerUsuario(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
    }

    /**
     * Solo devuelve la tarea si el id pertenece al usuario del token.
     * Si otro usuario intenta acceder, responde 404 (no revelamos que exista).
     */
    private Tarea obtenerTareaDelUsuario(String email, Long id) {
        Usuario usuario = obtenerUsuario(email);
        return tareaRepository.findByIdAndUsuarioId(id, usuario.getId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Tarea no encontrada"));
    }
}
