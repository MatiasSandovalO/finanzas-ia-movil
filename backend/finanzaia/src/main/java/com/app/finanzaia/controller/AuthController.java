package com.app.finanzaia.controller;

import com.app.finanzaia.dto.request.LoginDTO;
import com.app.finanzaia.dto.request.RegistroDTO;
import com.app.finanzaia.dto.response.TokenResponse;
import com.app.finanzaia.dto.response.UsuarioResponse;
import com.app.finanzaia.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody RegistroDTO dto) {
        UsuarioResponse response = authService.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginDTO dto) {
        TokenResponse response = authService.autenticar(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<UsuarioResponse> obtenerPerfil() {
        var usuario = authService.getUsuarioAutenticado();

        UsuarioResponse response = UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .fechaRegistro(usuario.getFechaRegistro())
                .build();

        return ResponseEntity.ok(response);
    }
}
