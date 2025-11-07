package com.app.finanzaia.controller;

import com.app.finanzaia.dto.request.PresupuestoDTO;
import com.app.finanzaia.model.Presupuesto;
import com.app.finanzaia.service.PresupuestoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
public class PresupuestoController {

    private final PresupuestoService presupuestoService;

    @PostMapping
    public ResponseEntity<Presupuesto> crear(@Valid @RequestBody PresupuestoDTO dto) {
        Presupuesto presupuesto = presupuestoService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(presupuesto);
    }

    @GetMapping
    public ResponseEntity<List<Presupuesto>> listar() {
        List<Presupuesto> presupuestos = presupuestoService.listarActivos();
        return ResponseEntity.ok(presupuestos);
    }

    @GetMapping("/{id}/alerts")
    public ResponseEntity<Boolean> verificarAlerta(@PathVariable Long id) {
        boolean alerta = presupuestoService.verificarAlerta(id);
        return ResponseEntity.ok(alerta);
    }
}
