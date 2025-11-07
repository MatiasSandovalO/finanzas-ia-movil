package com.app.finanzaia.model;

import com.app.finanzaia.model.enums.TipoTransaccion;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoria_id")
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(length = 200)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_transaccion")
    private TipoTransaccion tipoTransaccion;

    @Column(length = 50)
    private String icono;

    @Column(length = 7)
    private String color;

    @Builder.Default  // ← AGREGAR
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    private List<Transaccion> transacciones = new ArrayList<>();

    @Builder.Default  // ← AGREGAR
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    private List<Presupuesto> presupuestos = new ArrayList<>();
}
