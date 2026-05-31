package com.usuarios.usuarios.model;

/**
 * Estados posibles de una tarea (requisito del ejercicio: organizar por estado).
 * Se guardan como texto en la base de datos (EnumType.STRING).
 */
public enum EstadoTarea {
    PENDIENTE,      // Tarea creada, aún no iniciada
    EN_PROGRESO,    // El usuario está trabajando en ella
    COMPLETADA      // Tarea finalizada
}
