package com.usuarios.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Respuesta tras registro o login exitoso.
 * El frontend debe guardar "token" y enviarlo en peticiones posteriores:
 * Header: Authorization: Bearer {token}
 */
@Data
@Builder
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private String tipo;       // Siempre "Bearer"
    private Long usuarioId;
    private String nombre;
    private String email;
}
