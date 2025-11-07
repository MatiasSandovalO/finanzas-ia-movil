package com.app.finanzaia.repository;

import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.model.enums.TipoTransaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByNombre(String nombre);

    List<Categoria> findByTipoTransaccion(TipoTransaccion tipo);

    Boolean existsByNombre(String nombre);
}
