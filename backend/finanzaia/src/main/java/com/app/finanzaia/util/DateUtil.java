package com.app.finanzaia.util;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class DateUtil {

    private static final DateTimeFormatter FORMATTER_DD_MM_YYYY = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATTER_YYYY_MM_DD = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Obtiene el primer día del mes actual
     */
    public static LocalDate getPrimerDiaMesActual() {
        return LocalDate.now().with(TemporalAdjusters.firstDayOfMonth());
    }

    /**
     * Obtiene el último día del mes actual
     */
    public static LocalDate getUltimoDiaMesActual() {
        return LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    }

    /**
     * Obtiene el primer día de un mes específico
     */
    public static LocalDate getPrimerDiaMes(int anio, int mes) {
        return YearMonth.of(anio, mes).atDay(1);
    }

    /**
     * Obtiene el último día de un mes específico
     */
    public static LocalDate getUltimoDiaMes(int anio, int mes) {
        return YearMonth.of(anio, mes).atEndOfMonth();
    }

    /**
     * Formatea una fecha a formato dd/MM/yyyy
     */
    public static String formatearFecha(LocalDate fecha) {
        return fecha != null ? fecha.format(FORMATTER_DD_MM_YYYY) : "";
    }

    /**
     * Parsea una fecha en formato yyyy-MM-dd
     */
    public static LocalDate parsearFecha(String fecha) {
        return fecha != null && !fecha.isEmpty()
                ? LocalDate.parse(fecha, FORMATTER_YYYY_MM_DD)
                : null;
    }

    /**
     * Verifica si una fecha está dentro de un rango
     */
    public static boolean estaEnRango(LocalDate fecha, LocalDate inicio, LocalDate fin) {
        return !fecha.isBefore(inicio) && !fecha.isAfter(fin);
    }

    /**
     * Calcula la diferencia en días entre dos fechas
     */
    public static long diasEntre(LocalDate inicio, LocalDate fin) {
        return java.time.temporal.ChronoUnit.DAYS.between(inicio, fin);
    }

    private DateUtil() {
        throw new IllegalStateException("Clase de utilidad - no instanciar");
    }
}
