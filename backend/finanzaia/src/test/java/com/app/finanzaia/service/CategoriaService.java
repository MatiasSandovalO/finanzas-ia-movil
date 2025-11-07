package com.app.finanzaia.service;

import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.model.enums.TipoTransaccion;
import com.app.finanzaia.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarPorTipo(TipoTransaccion tipo) {
        return categoriaRepository.findByTipoTransaccion(tipo);
    }

    @Transactional(readOnly = true)
    public Categoria obtenerPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElse(null);
    }

    @Transactional(readOnly = true)
    public Categoria obtenerPorNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre)
                .orElse(null);
    }
}
