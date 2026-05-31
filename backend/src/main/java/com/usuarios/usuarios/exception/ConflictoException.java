package com.usuarios.usuarios.exception;

/**
 * Se lanza en reglas de negocio que no pueden cumplirse (ej: email duplicado).
 * GlobalExceptionHandler la convierte en HTTP 409.
 */
public class ConflictoException extends RuntimeException {

    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}
