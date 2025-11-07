package com.app.finanzaia.util;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$"
    );

    /**
     * Valida formato de email
     */
    public static boolean esEmailValido(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Valida contraseña fuerte (mínimo 8 caracteres, mayúscula, minúscula, número y carácter especial)
     */
    public static boolean esPasswordFuerte(String password) {
        return password != null && PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * Valida que un monto sea positivo
     */
    public static boolean esMontoValido(BigDecimal monto) {
        return monto != null && monto.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Valida que un porcentaje esté entre 0 y 100
     */
    public static boolean esPorcentajeValido(Integer porcentaje) {
        return porcentaje != null && porcentaje >= 0 && porcentaje <= 100;
    }

    /**
     * Sanitiza texto eliminando caracteres especiales peligrosos
     */
    public static String sanitizarTexto(String texto) {
        if (texto == null) return null;
        return texto.trim()
                .replaceAll("[<>\"']", "")
                .replaceAll("\\s+", " ");
    }

    /**
     * Valida que un string no sea null o vacío
     */
    public static boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    private ValidationUtil() {
        throw new IllegalStateException("Clase de utilidad - no instanciar");
    }
}
