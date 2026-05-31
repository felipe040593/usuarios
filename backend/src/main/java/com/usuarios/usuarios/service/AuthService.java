package com.usuarios.usuarios.service;

import com.usuarios.usuarios.dto.AuthResponse;
import com.usuarios.usuarios.dto.LoginRequest;
import com.usuarios.usuarios.dto.RegistroRequest;
import com.usuarios.usuarios.entity.Usuario;
import com.usuarios.usuarios.exception.ConflictoException;
import com.usuarios.usuarios.repository.UsuarioRepository;
import com.usuarios.usuarios.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lógica de negocio para registro e inicio de sesión.
 * Los controladores solo delegan aquí; no acceden directamente a la BD.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new ConflictoException("Ya existe un usuario con ese email");
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                // Nunca guardar la contraseña en texto plano
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        usuario = usuarioRepository.save(usuario);
        return construirRespuesta(usuario);
    }

    public AuthResponse login(LoginRequest request) {
        // Spring Security valida email + contraseña; si falla lanza BadCredentialsException
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ConflictoException("Usuario no encontrado"));

        return construirRespuesta(usuario);
    }

    /** Arma la respuesta con token JWT y datos básicos del usuario. */
    private AuthResponse construirRespuesta(Usuario usuario) {
        String token = jwtService.generarToken(usuario.getEmail());
        return AuthResponse.builder()
                .token(token)
                .tipo("Bearer")
                .usuarioId(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .build();
    }
}
