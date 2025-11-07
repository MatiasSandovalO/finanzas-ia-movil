package com.app.finanzaia.service;

import com.app.finanzaia.dto.request.PresupuestoDTO;
import com.app.finanzaia.exception.ResourceNotFoundException;
import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.model.Presupuesto;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.model.enums.PeriodoPresupuesto;
import com.app.finanzaia.model.enums.TipoTransaccion;
import com.app.finanzaia.repository.CategoriaRepository;
import com.app.finanzaia.repository.PresupuestoRepository;
import com.app.finanzaia.repository.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PresupuestoService {

    private final PresupuestoRepository presupuestoRepository;
    private final CategoriaRepository categoriaRepository;
    private final TransaccionRepository transaccionRepository;
    private final AuthService authService;

    @Transactional
    public Presupuesto crear(PresupuestoDTO dto) {
        Usuario usuario = authService.getUsuarioAutenticado();

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        LocalDate fechaFin = calcularFechaFin(dto.getFechaInicio(), dto.getPeriodo());

        Presupuesto presupuesto = Presupuesto.builder()
                .usuario(usuario)
                .categoria(categoria)
                .montoLimite(dto.getMontoLimite())
                .periodo(dto.getPeriodo())
                .fechaInicio(dto.getFechaInicio())
                .fechaFin(fechaFin)
                .alertaPorcentaje(dto.getAlertaPorcentaje())
                .activo(true)
                .build();

        return presupuestoRepository.save(presupuesto);
    }

    @Transactional(readOnly = true)
    public List<Presupuesto> listarActivos() {
        Usuario usuario = authService.getUsuarioAutenticado();
        return presupuestoRepository.findByUsuarioIdAndActivoTrue(usuario.getId());
    }

    @Transactional(readOnly = true)
    public boolean verificarAlerta(Long presupuestoId) {
        Presupuesto presupuesto = presupuestoRepository.findById(presupuestoId)
                .orElseThrow(() -> new ResourceNotFoundException("Presupuesto no encontrado"));

        BigDecimal gastoActual = transaccionRepository.sumMontoByUsuarioAndTipoAndFechaBetween(
                presupuesto.getUsuario().getId(),
                TipoTransaccion.GASTO,
                presupuesto.getFechaInicio(),
                presupuesto.getFechaFin()
        );

        if (gastoActual == null) gastoActual = BigDecimal.ZERO;

        BigDecimal limiteAlerta = presupuesto.getMontoLimite()
                .multiply(BigDecimal.valueOf(presupuesto.getAlertaPorcentaje()))
                .divide(BigDecimal.valueOf(100));

        return gastoActual.compareTo(limiteAlerta) >= 0;
    }

    private LocalDate calcularFechaFin(LocalDate fechaInicio, PeriodoPresupuesto periodo) {
        return switch (periodo) {
            case SEMANAL -> fechaInicio.plusWeeks(1);
            case MENSUAL -> fechaInicio.plusMonths(1);
            case ANUAL -> fechaInicio.plusYears(1);
        };
    }
}
