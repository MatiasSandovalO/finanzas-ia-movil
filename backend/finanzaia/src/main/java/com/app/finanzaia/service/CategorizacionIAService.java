package com.app.finanzaia.service;

import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CategorizacionIAService {

    private final CategoriaRepository categoriaRepository;

    private static final Map<String, String> PALABRAS_CLAVE = new HashMap<>() {{
        put("supermercado", "Alimentación");
        put("restaurant", "Alimentación");
        put("comida", "Alimentación");
        put("pizza", "Alimentación");
        put("cafe", "Alimentación");
        put("uber", "Transporte");
        put("taxi", "Transporte");
        put("gasolina", "Transporte");
        put("combustible", "Transporte");
        put("metro", "Transporte");
        put("bus", "Transporte");
        put("cine", "Entretenimiento");
        put("netflix", "Entretenimiento");
        put("spotify", "Entretenimiento");
        put("juego", "Entretenimiento");
        put("farmacia", "Salud");
        put("doctor", "Salud");
        put("hospital", "Salud");
        put("clinica", "Salud");
        put("luz", "Servicios");
        put("agua", "Servicios");
        put("internet", "Servicios");
        put("telefono", "Servicios");
    }};

    public String categorizarTransaccion(String comercio, String descripcion) {
        String textoCompleto = (comercio + " " + descripcion).toLowerCase();

        for (Map.Entry<String, String> entry : PALABRAS_CLAVE.entrySet()) {
            if (textoCompleto.contains(entry.getKey())) {
                return entry.getValue();
            }
        }

        return "Otros";
    }

    public Long obtenerCategoriaIdPorNombre(String nombreCategoria) {
        return categoriaRepository.findByNombre(nombreCategoria)
                .map(Categoria::getId)
                .orElse(null);
    }
}
