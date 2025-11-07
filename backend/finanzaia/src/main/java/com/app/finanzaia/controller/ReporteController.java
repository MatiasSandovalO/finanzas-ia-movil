package com.app.finanzaia.controller;

import com.app.finanzaia.dto.response.ReporteMensualResponse;
import com.app.finanzaia.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService reporteService;

    @GetMapping("/monthly-summary")
    public ResponseEntity<ReporteMensualResponse> obtenerResumenMensual(
            @RequestParam(required = false) Integer anio,
            @RequestParam(required = false) Integer mes
    ) {
        if (anio == null) anio = LocalDate.now().getYear();
        if (mes == null) mes = LocalDate.now().getMonthValue();

        ReporteMensualResponse response = reporteService.obtenerReporteMensual(anio, mes);
        return ResponseEntity.ok(response);
    }
}
