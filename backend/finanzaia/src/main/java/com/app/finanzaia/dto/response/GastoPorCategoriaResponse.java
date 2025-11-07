package com.app.finanzaia.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GastoPorCategoriaResponse {
    private String categoriaNombre;
    private BigDecimal monto;
    private String color;
    private Double porcentaje;
}
