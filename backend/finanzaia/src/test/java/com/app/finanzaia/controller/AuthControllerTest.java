package com.app.finanzaia.controller;

import com.app.finanzaia.dto.request.LoginDTO;
import com.app.finanzaia.dto.request.RegistroDTO;
import com.app.finanzaia.dto.response.TokenResponse;
import com.app.finanzaia.dto.response.UsuarioResponse;
import com.app.finanzaia.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

    @Test
    void debeRegistrarUsuarioExitosamente() throws Exception {
        RegistroDTO registroDTO = new RegistroDTO();
        registroDTO.setNombre("Test User");
        registroDTO.setEmail("test@example.com");
        registroDTO.setPassword("password123");

        UsuarioResponse response = UsuarioResponse.builder()
                .id(1L)
                .nombre("Test User")
                .email("test@example.com")
                .fechaRegistro(LocalDateTime.now())
                .build();

        when(authService.registrar(any(RegistroDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/auth/register")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registroDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Test User"))
                .andExpect(jsonPath("$.email").value("test@example.com"));
    }

    @Test
    void debeAutenticarUsuarioExitosamente() throws Exception {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setEmail("test@example.com");
        loginDTO.setPassword("password123");

        TokenResponse response = new TokenResponse("mock-jwt-token");

        when(authService.autenticar(any(LoginDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mock-jwt-token"))
                .andExpect(jsonPath("$.tipo").value("Bearer"));
    }

    @Test
    @WithMockUser(username = "test@example.com")
    void debeObtenerPerfilUsuarioAutenticado() throws Exception {
        mockMvc.perform(get("/api/auth/profile"))
                .andExpect(status().isOk());
    }
}
