package com.usuarios.usuarios.exception;

/**
 * Se lanza cuando no existe el usuario o la tarea solicitada.
 * GlobalExceptionHandler la convierte en HTTP 404.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
