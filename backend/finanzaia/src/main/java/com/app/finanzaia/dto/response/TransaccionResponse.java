package com.app.finanzaia.dto.response;

import com.app.finanzaia.model.enums.TipoTransaccion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransaccionResponse {
    private Long id;
    private BigDecimal monto;
    private TipoTransaccion tipo;
    private LocalDate fecha;
    private String descripcion;
    private String comercio;
    private String categoriaNombre;
    private String categoriaColor;
    private String categoriaIcono;
}
