package com.app.finanzaia.service;

import com.app.finanzaia.dto.response.GastoPorCategoriaResponse;
import com.app.finanzaia.dto.response.ReporteMensualResponse;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.model.enums.TipoTransaccion;
import com.app.finanzaia.repository.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReporteService {

    private final TransaccionRepository transaccionRepository;
    private final AuthService authService;

    @Transactional(readOnly = true)
    public ReporteMensualResponse obtenerReporteMensual(Integer anio, Integer mes) {
        Usuario usuario = authService.getUsuarioAutenticado();

        YearMonth yearMonth = YearMonth.of(anio, mes);
        LocalDate fechaInicio = yearMonth.atDay(1);
        LocalDate fechaFin = yearMonth.atEndOfMonth();

        BigDecimal totalIngresos = transaccionRepository.sumMontoByUsuarioAndTipoAndFechaBetween(
                usuario.getId(), TipoTransaccion.INGRESO, fechaInicio, fechaFin
        );
        if (totalIngresos == null) totalIngresos = BigDecimal.ZERO;

        BigDecimal totalGastos = transaccionRepository.sumMontoByUsuarioAndTipoAndFechaBetween(
                usuario.getId(), TipoTransaccion.GASTO, fechaInicio, fechaFin
        );
        if (totalGastos == null) totalGastos = BigDecimal.ZERO;

        BigDecimal balance = totalIngresos.subtract(totalGastos);

        // Crear variable final para usar en lambda
        final BigDecimal totalGastosFinal = totalGastos;  // ← SOLUCIÓN

        List<Object[]> gastosRaw = transaccionRepository.getGastosPorCategoria(
                usuario.getId(), fechaInicio, fechaFin
        );

        List<GastoPorCategoriaResponse> gastosPorCategoria = gastosRaw.stream()
                .map(obj -> {
                    String categoriaNombre = (String) obj[0];
                    BigDecimal monto = (BigDecimal) obj[1];
                    Double porcentaje = totalGastosFinal.compareTo(BigDecimal.ZERO) > 0  // ← USA LA VARIABLE FINAL
                            ? monto.divide(totalGastosFinal, 4, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100)).doubleValue()
                            : 0.0;

                    return GastoPorCategoriaResponse.builder()
                            .categoriaNombre(categoriaNombre)
                            .monto(monto)
                            .porcentaje(porcentaje)
                            .build();
                })
                .collect(Collectors.toList());

        return ReporteMensualResponse.builder()
                .totalIngresos(totalIngresos)
                .totalGastos(totalGastos)
                .balance(balance)
                .gastosPorCategoria(gastosPorCategoria)
                .build();
    }
}
