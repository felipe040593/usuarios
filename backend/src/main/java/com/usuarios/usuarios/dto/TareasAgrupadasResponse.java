package com.usuarios.usuarios.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * Respuesta del listado GET /api/tareas.
 * Agrupa las tareas por estado (requisito: visualizar organizadas).
 */
@Data
@Builder
public class TareasAgrupadasResponse {

    private List<TareaResponse> pendientes;
    private List<TareaResponse> enProgreso;
    private List<TareaResponse> completadas;
    private int total;
}
