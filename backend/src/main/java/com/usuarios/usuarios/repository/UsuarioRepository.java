package com.usuarios.usuarios.repository;

import com.usuarios.usuarios.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Capa de acceso a datos para usuarios.
 * Spring Data genera la implementación automáticamente a partir del nombre del método.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /** Busca usuario por email (usado en login y carga de UserDetails). */
    Optional<Usuario> findByEmail(String email);

    /** Evita registrar dos cuentas con el mismo email. */
    boolean existsByEmail(String email);
}
