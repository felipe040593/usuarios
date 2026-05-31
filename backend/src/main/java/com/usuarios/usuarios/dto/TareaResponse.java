package com.usuarios.usuarios.dto;

import com.usuarios.usuarios.entity.Tarea;
import com.usuarios.usuarios.model.EstadoTarea;
import com.usuarios.usuarios.model.PrioridadTarea;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Datos de una tarea que se devuelven al cliente (sin exponer la entidad Usuario completa).
 */
@Data
@Builder
public class TareaResponse {

    private Long id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaVencimiento;
    private PrioridadTarea prioridad;
    private EstadoTarea estado;
    private LocalDateTime fechaCreacion;

    /** Convierte entidad JPA → DTO para la respuesta JSON. */
    public static TareaResponse fromEntity(Tarea tarea) {
        return TareaResponse.builder()
                .id(tarea.getId())
                .titulo(tarea.getTitulo())
                .descripcion(tarea.getDescripcion())
                .fechaVencimiento(tarea.getFechaVencimiento())
                .prioridad(tarea.getPrioridad())
                .estado(tarea.getEstado())
                .fechaCreacion(tarea.getFechaCreacion())
                .build();
    }
}
