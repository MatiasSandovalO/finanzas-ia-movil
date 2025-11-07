package com.app.finanzaia.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OcrProcessingService {

    private final CategorizacionIAService categorizacionService;

    /**
     * Procesa el texto extraído de un recibo/factura por OCR
     * Esta es una implementación básica que se puede expandir con ML Kit desde Android
     */
    public Map<String, Object> procesarTextoRecibo(String textoOcr) {
        Map<String, Object> resultado = new HashMap<>();

        // Extraer monto (buscar patrón de números con decimales)
        BigDecimal monto = extraerMonto(textoOcr);
        resultado.put("monto", monto);

        // Extraer comercio (buscar líneas en mayúsculas al inicio)
        String comercio = extraerComercio(textoOcr);
        resultado.put("comercio", comercio);

        // Categorizar basándose en el comercio detectado
        String categoria = categorizacionService.categorizarTransaccion(comercio, textoOcr);
        resultado.put("categoriasugerida", categoria);

        // Extraer fecha (buscar patrón dd/mm/yyyy)
        String fecha = extraerFecha(textoOcr);
        resultado.put("fecha", fecha);

        resultado.put("textoCompleto", textoOcr);

        return resultado;
    }

    private BigDecimal extraerMonto(String texto) {
        // Buscar patrón: TOTAL: $XX,XXX.XX o TOTAL XX.XXX
        // Implementación básica - mejorar con regex más robusto
        String[] lineas = texto.split("\n");
        for (String linea : lineas) {
            if (linea.toUpperCase().contains("TOTAL")) {
                // Extraer números
                String numeros = linea.replaceAll("[^0-9.,]", "");
                if (!numeros.isEmpty()) {
                    try {
                        return new BigDecimal(numeros.replace(",", ""));
                    } catch (NumberFormatException e) {
                        // Continuar buscando
                    }
                }
            }
        }
        return BigDecimal.ZERO;
    }

    private String extraerComercio(String texto) {
        // El comercio suele estar en las primeras líneas en mayúsculas
        String[] lineas = texto.split("\n");
        for (int i = 0; i < Math.min(3, lineas.length); i++) {
            String linea = lineas[i].trim();
            if (linea.length() > 3 && linea.toUpperCase().equals(linea)) {
                return linea;
            }
        }
        return "Comercio desconocido";
    }

    private String extraerFecha(String texto) {
        // Buscar patrón dd/mm/yyyy o dd-mm-yyyy
        // Implementación básica
        String patron = "\\d{2}[/-]\\d{2}[/-]\\d{4}";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(patron);
        java.util.regex.Matcher matcher = pattern.matcher(texto);

        if (matcher.find()) {
            return matcher.group().replace("/", "-");
        }

        return null;
    }
}
