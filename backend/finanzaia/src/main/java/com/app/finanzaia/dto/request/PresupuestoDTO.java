package com.app.finanzaia.dto.request;

import com.app.finanzaia.model.enums.PeriodoPresupuesto;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PresupuestoDTO {

    @NotNull(message = "La categoría es obligatoria")
    private Long categoriaId;

    @NotNull(message = "El monto límite es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor que 0")
    private BigDecimal montoLimite;

    @NotNull(message = "El periodo es obligatorio")
    private PeriodoPresupuesto periodo;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @Min(value = 1, message = "El porcentaje de alerta debe ser mayor que 0")
    @Max(value = 100, message = "El porcentaje de alerta no puede exceder 100")
    private Integer alertaPorcentaje = 80;
}
