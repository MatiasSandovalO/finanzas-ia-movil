package com.app.finanzaia.repository;

import com.app.finanzaia.model.Transaccion;
import com.app.finanzaia.model.enums.TipoTransaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {

    List<Transaccion> findByUsuarioIdOrderByFechaDesc(Long usuarioId);

    List<Transaccion> findByUsuarioIdAndFechaBetweenOrderByFechaDesc(
            Long usuarioId, LocalDate fechaInicio, LocalDate fechaFin
    );

    List<Transaccion> findByUsuarioIdAndCategoriaIdOrderByFechaDesc(
            Long usuarioId, Long categoriaId
    );

    @Query("SELECT SUM(t.monto) FROM Transaccion t WHERE t.usuario.id = :usuarioId " +
            "AND t.tipo = :tipo AND t.fecha BETWEEN :fechaInicio AND :fechaFin")
    BigDecimal sumMontoByUsuarioAndTipoAndFechaBetween(
            @Param("usuarioId") Long usuarioId,
            @Param("tipo") TipoTransaccion tipo,
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );

    @Query("SELECT t.categoria.nombre, SUM(t.monto) " +
            "FROM Transaccion t WHERE t.usuario.id = :usuarioId " +
            "AND t.tipo = 'GASTO' AND t.fecha BETWEEN :fechaInicio AND :fechaFin " +
            "GROUP BY t.categoria.nombre")
    List<Object[]> getGastosPorCategoria(
            @Param("usuarioId") Long usuarioId,
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );
}
