package com.app.finanzaia.service;

import com.app.finanzaia.dto.request.RegistroDTO;
import com.app.finanzaia.dto.response.UsuarioResponse;
import com.app.finanzaia.exception.BadRequestException;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    private RegistroDTO registroDTO;

    @BeforeEach
    void setUp() {
        registroDTO = new RegistroDTO();
        registroDTO.setNombre("Test User");
        registroDTO.setEmail("test@example.com");
        registroDTO.setPassword("password123");
    }

    @Test
    void debeRegistrarUsuarioExitosamente() {
        when(usuarioRepository.existsByEmail(registroDTO.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(registroDTO.getPassword())).thenReturn("encrypted-password");

        Usuario usuarioGuardado = Usuario.builder()
                .id(1L)
                .nombre(registroDTO.getNombre())
                .email(registroDTO.getEmail())
                .password("encrypted-password")
                .activo(true)
                .build();

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        UsuarioResponse response = authService.registrar(registroDTO);

        assertNotNull(response);
        assertEquals("Test User", response.getNombre());
        assertEquals("test@example.com", response.getEmail());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void debeLanzarExcepcionCuandoEmailYaExiste() {
        when(usuarioRepository.existsByEmail(registroDTO.getEmail())).thenReturn(true);

        assertThrows(BadRequestException.class, () -> {
            authService.registrar(registroDTO);
        });

        verify(usuarioRepository, never()).save(any(Usuario.class));
    }
}
