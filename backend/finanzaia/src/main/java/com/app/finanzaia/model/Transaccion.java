package com.app.finanzaia.model;

import com.app.finanzaia.model.enums.TipoTransaccion;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacciones", indexes = {
        @Index(name = "idx_usuario_fecha", columnList = "usuario_id, fecha"),
        @Index(name = "idx_categoria", columnList = "categoria_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaccion_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoTransaccion tipo;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(length = 500)
    private String descripcion;

    @Column(length = 200)
    private String comercio;

    @Builder.Default  // ← AGREGAR
    @Column(name = "es_recurrente")
    private Boolean esRecurrente = false;

    @Builder.Default  // ← AGREGAR
    @Column(name = "es_sincronizado")
    private Boolean esSincronizado = true;

    @Column(name = "categoria_sugerida_ia", length = 50)
    private String categoriaSugeridaIA;

    @Builder.Default  // ← AGREGAR
    @Column(name = "categoria_modificada_usuario")
    private Boolean categoriaModificadaUsuario = false;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "imagen_recibo_url", length = 500)
    private String imagenReciboUrl;
}
