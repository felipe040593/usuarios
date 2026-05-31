package com.usuarios.usuarios.controller;

import com.usuarios.usuarios.dto.TareaRequest;
import com.usuarios.usuarios.dto.TareaResponse;
import com.usuarios.usuarios.dto.TareasAgrupadasResponse;
import com.usuarios.usuarios.model.EstadoTarea;
import com.usuarios.usuarios.model.PrioridadTarea;
import com.usuarios.usuarios.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tareas (requiere JWT en header Authorization).
 *
 * @AuthenticationPrincipal UserDetails user → usuario extraído del token (email en username)
 *
 * Endpoints:
 * POST   /api/tareas              → crear
 * GET    /api/tareas              → listar agrupadas (?estado=&prioridad=&busqueda=)
 * GET    /api/tareas/{id}         → detalle
 * PUT    /api/tareas/{id}         → editar
 * DELETE /api/tareas/{id}         → eliminar
 * PATCH  /api/tareas/{id}/completar → marcar completada
 */
@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TareaResponse crear(
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody TareaRequest request) {
        return tareaService.crear(user.getUsername(), request);
    }

    @GetMapping
    public TareasAgrupadasResponse listar(
            @AuthenticationPrincipal UserDetails user,
            @RequestParam(required = false) EstadoTarea estado,
            @RequestParam(required = false) PrioridadTarea prioridad,
            @RequestParam(required = false) String busqueda) {
        return tareaService.listarAgrupadas(user.getUsername(), estado, prioridad, busqueda);
    }

    @GetMapping("/{id}")
    public TareaResponse obtener(
            @AuthenticationPrincipal UserDetails user,
            @PathVariable Long id) {
        return tareaService.obtenerPorId(user.getUsername(), id);
    }

    @PutMapping("/{id}")
    public TareaResponse actualizar(
            @AuthenticationPrincipal UserDetails user,
            @PathVariable Long id,
            @Valid @RequestBody TareaRequest request) {
        return tareaService.actualizar(user.getUsername(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(
            @AuthenticationPrincipal UserDetails user,
            @PathVariable Long id) {
        tareaService.eliminar(user.getUsername(), id);
    }

    @PatchMapping("/{id}/completar")
    public TareaResponse marcarCompletada(
            @AuthenticationPrincipal UserDetails user,
            @PathVariable Long id) {
        return tareaService.marcarCompletada(user.getUsername(), id);
    }
}
