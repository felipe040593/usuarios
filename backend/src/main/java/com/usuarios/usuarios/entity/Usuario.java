package com.usuarios.usuarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA: representa la tabla "usuarios" en MySQL.
 * Cada fila es una cuenta registrada en la aplicación.
 */
@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    /** Email único: se usa también como "username" al iniciar sesión. */
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    /** Contraseña encriptada con BCrypt (nunca se guarda en texto plano). */
    @Column(nullable = false)
    private String password;
}
