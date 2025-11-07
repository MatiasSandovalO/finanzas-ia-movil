package com.app.finanzaia.dto.request;

import com.app.finanzaia.model.enums.TipoTransaccion;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransaccionDTO {

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor que 0")
    private BigDecimal monto;

    @NotNull(message = "La categoría es obligatoria")
    private Long categoriaId;

    @NotNull(message = "El tipo es obligatorio")
    private TipoTransaccion tipo;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    @Size(max = 200, message = "El comercio no puede exceder 200 caracteres")
    private String comercio;

    private Boolean esRecurrente = false;
}
