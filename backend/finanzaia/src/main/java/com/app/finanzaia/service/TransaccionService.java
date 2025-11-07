package com.app.finanzaia.service;

import com.app.finanzaia.dto.request.TransaccionDTO;
import com.app.finanzaia.dto.response.TransaccionResponse;
import com.app.finanzaia.exception.ResourceNotFoundException;
import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.model.Transaccion;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.repository.CategoriaRepository;
import com.app.finanzaia.repository.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final CategoriaRepository categoriaRepository;
    private final AuthService authService;

    @Transactional
    public TransaccionResponse crear(TransaccionDTO dto) {
        Usuario usuario = authService.getUsuarioAutenticado();

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        Transaccion transaccion = Transaccion.builder()
                .usuario(usuario)
                .categoria(categoria)
                .monto(dto.getMonto())
                .tipo(dto.getTipo())
                .fecha(dto.getFecha())
                .descripcion(dto.getDescripcion())
                .comercio(dto.getComercio())
                .esRecurrente(dto.getEsRecurrente())
                .esSincronizado(true)
                .build();

        transaccion = transaccionRepository.save(transaccion);

        return mapearAResponse(transaccion);
    }

    @Transactional(readOnly = true)
    public List<TransaccionResponse> listarPorUsuario(Long categoriaId, LocalDate fechaInicio, LocalDate fechaFin) {
        Usuario usuario = authService.getUsuarioAutenticado();

        List<Transaccion> transacciones;

        if (categoriaId != null) {
            transacciones = transaccionRepository.findByUsuarioIdAndCategoriaIdOrderByFechaDesc(
                    usuario.getId(), categoriaId
            );
        } else if (fechaInicio != null && fechaFin != null) {
            transacciones = transaccionRepository.findByUsuarioIdAndFechaBetweenOrderByFechaDesc(
                    usuario.getId(), fechaInicio, fechaFin
            );
        } else {
            transacciones = transaccionRepository.findByUsuarioIdOrderByFechaDesc(usuario.getId());
        }

        return transacciones.stream()
                .map(this::mapearAResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TransaccionResponse obtenerPorId(Long id) {
        Usuario usuario = authService.getUsuarioAutenticado();

        Transaccion transaccion = transaccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));

        if (!transaccion.getUsuario().getId().equals(usuario.getId())) {
            throw new ResourceNotFoundException("Transacción no encontrada");
        }

        return mapearAResponse(transaccion);
    }

    @Transactional
    public TransaccionResponse actualizar(Long id, TransaccionDTO dto) {
        Usuario usuario = authService.getUsuarioAutenticado();

        Transaccion transaccion = transaccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));

        if (!transaccion.getUsuario().getId().equals(usuario.getId())) {
            throw new ResourceNotFoundException("Transacción no encontrada");
        }

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada"));

        transaccion.setCategoria(categoria);
        transaccion.setMonto(dto.getMonto());
        transaccion.setTipo(dto.getTipo());
        transaccion.setFecha(dto.getFecha());
        transaccion.setDescripcion(dto.getDescripcion());
        transaccion.setComercio(dto.getComercio());

        transaccion = transaccionRepository.save(transaccion);

        return mapearAResponse(transaccion);
    }

    @Transactional
    public void eliminar(Long id) {
        Usuario usuario = authService.getUsuarioAutenticado();

        Transaccion transaccion = transaccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));

        if (!transaccion.getUsuario().getId().equals(usuario.getId())) {
            throw new ResourceNotFoundException("Transacción no encontrada");
        }

        transaccionRepository.delete(transaccion);
    }

    private TransaccionResponse mapearAResponse(Transaccion transaccion) {
        return TransaccionResponse.builder()
                .id(transaccion.getId())
                .monto(transaccion.getMonto())
                .tipo(transaccion.getTipo())
                .fecha(transaccion.getFecha())
                .descripcion(transaccion.getDescripcion())
                .comercio(transaccion.getComercio())
                .categoriaNombre(transaccion.getCategoria().getNombre())
                .categoriaColor(transaccion.getCategoria().getColor())
                .categoriaIcono(transaccion.getCategoria().getIcono())
                .build();
    }
}
