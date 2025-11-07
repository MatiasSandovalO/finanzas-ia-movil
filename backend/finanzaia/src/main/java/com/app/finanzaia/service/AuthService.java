package com.app.finanzaia.service;

import com.app.finanzaia.dto.request.LoginDTO;
import com.app.finanzaia.dto.request.RegistroDTO;
import com.app.finanzaia.dto.response.TokenResponse;
import com.app.finanzaia.dto.response.UsuarioResponse;
import com.app.finanzaia.exception.BadRequestException;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.repository.UsuarioRepository;
import com.app.finanzaia.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    @Transactional
    public UsuarioResponse registrar(RegistroDTO dto) {
        log.info("=== REGISTRO DE USUARIO ===");
        log.info("Email: {}", dto.getEmail());

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            log.warn("Email ya registrado: {}", dto.getEmail());
            throw new BadRequestException("El email ya está registrado");
        }

        Usuario usuario = Usuario.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .activo(true)
                .build();

        usuario = usuarioRepository.save(usuario);
        log.info("Usuario registrado exitosamente con ID: {}", usuario.getId());

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .fechaRegistro(usuario.getFechaRegistro())
                .build();
    }

    public TokenResponse autenticar(LoginDTO dto) {
        log.info("=== INICIO DE AUTENTICACIÓN ===");
        log.info("Email: {}", dto.getEmail());

        try {
            log.debug("Paso 1: Autenticando con AuthenticationManager...");
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
            );
            log.info("Paso 1: ✓ Autenticación exitosa");

            log.debug("Paso 2: Estableciendo contexto de seguridad...");
            SecurityContextHolder.getContext().setAuthentication(authentication);
            log.info("Paso 2: ✓ Contexto establecido");

            log.debug("Paso 3: Generando token JWT...");
            String token = tokenProvider.generateToken(authentication);
            log.info("Paso 3: ✓ Token generado");

            log.info("=== AUTENTICACIÓN COMPLETADA EXITOSAMENTE ===");
            return new TokenResponse(token);

        } catch (Exception e) {
            log.error("=== ERROR EN AUTENTICACIÓN ===");
            log.error("Tipo de error: {}", e.getClass().getName());
            log.error("Mensaje: {}", e.getMessage());
            log.error("StackTrace:", e);
            throw e;
        }
    }

    public Usuario getUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            log.error("No hay usuario autenticado en el contexto");
            throw new BadRequestException("No hay usuario autenticado");
        }

        String email = authentication.getName();
        log.debug("Obteniendo usuario autenticado: {}", email);

        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Usuario no encontrado en BD: {}", email);
                    return new BadRequestException("Usuario no encontrado");
                });
    }
}
