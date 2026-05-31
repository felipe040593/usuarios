package com.usuarios.usuarios.dto;

import com.usuarios.usuarios.model.EstadoTarea;
import com.usuarios.usuarios.model.PrioridadTarea;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

/**
 * Cuerpo JSON para crear (POST) o actualizar (PUT) una tarea.
 * Formato de fecha: "2026-05-25" (ISO-8601).
 */
@Data
public class TareaRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede superar 200 caracteres")
    private String titulo;

    @Size(max = 1000, message = "La descripción no puede superar 1000 caracteres")
    private String descripcion;

    private LocalDate fechaVencimiento;

    @NotNull(message = "La prioridad es obligatoria")
    private PrioridadTarea prioridad;

    /** Opcional al crear; si no se envía, queda PENDIENTE por defecto. */
    private EstadoTarea estado;
}
