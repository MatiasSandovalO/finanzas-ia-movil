package com.app.finanzaia.model;

import com.app.finanzaia.model.enums.PeriodoPresupuesto;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "presupuestos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Presupuesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "presupuesto_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Column(name = "monto_limite", nullable = false, precision = 10, scale = 2)
    private BigDecimal montoLimite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PeriodoPresupuesto periodo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Builder.Default  // ← AGREGAR
    @Column(name = "activo")
    private Boolean activo = true;

    @Builder.Default  // ← AGREGAR
    @Column(name = "alerta_porcentaje")
    private Integer alertaPorcentaje = 80;
}
