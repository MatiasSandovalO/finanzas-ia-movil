package com.app.finanzaia.repository;

import com.app.finanzaia.model.Presupuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PresupuestoRepository extends JpaRepository<Presupuesto, Long> {

    List<Presupuesto> findByUsuarioIdAndActivoTrue(Long usuarioId);

    List<Presupuesto> findByUsuarioIdAndCategoriaIdAndActivoTrue(
            Long usuarioId, Long categoriaId
    );
}
