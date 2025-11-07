package com.app.finanzaia.util;

public class Constants {

    // JWT
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";

    // Roles (para futuras implementaciones)
    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";

    // Categorías por defecto
    public static final String CATEGORIA_OTROS = "Otros";
    public static final String CATEGORIA_OTROS_INGRESOS = "Otros Ingresos";

    // Periodos
    public static final int DIAS_SEMANA = 7;
    public static final int DIAS_MES = 30;
    public static final int DIAS_ANIO = 365;

    // Límites de paginación
    public static final int MAX_PAGE_SIZE = 100;
    public static final int DEFAULT_PAGE_SIZE = 20;

    // Alertas
    public static final int ALERTA_PORCENTAJE_DEFAULT = 80;
    public static final int ALERTA_PORCENTAJE_MIN = 1;
    public static final int ALERTA_PORCENTAJE_MAX = 100;

    private Constants() {
        throw new IllegalStateException("Clase de utilidad - no instanciar");
    }
}
