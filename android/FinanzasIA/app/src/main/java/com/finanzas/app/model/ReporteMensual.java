package com.finanzas.app.model;

import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;
import java.util.List;

public class ReporteMensual {

    @SerializedName("totalIngresos")
    private BigDecimal totalIngresos;

    @SerializedName("totalGastos")
    private BigDecimal totalGastos;

    @SerializedName("balance")
    private BigDecimal balance;

    @SerializedName("gastosPorCategoria")
    private List<GastoPorCategoria> gastosPorCategoria;

    public ReporteMensual() {}

    public BigDecimal getTotalIngresos() { return totalIngresos; }
    public void setTotalIngresos(BigDecimal totalIngresos) { this.totalIngresos = totalIngresos; }

    public BigDecimal getTotalGastos() { return totalGastos; }
    public void setTotalGastos(BigDecimal totalGastos) { this.totalGastos = totalGastos; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public List<GastoPorCategoria> getGastosPorCategoria() { return gastosPorCategoria; }
    public void setGastosPorCategoria(List<GastoPorCategoria> gastosPorCategoria) {
        this.gastosPorCategoria = gastosPorCategoria;
    }

    public static class GastoPorCategoria {
        @SerializedName("categoriaNombre")
        private String categoriaNombre;

        @SerializedName("monto")
        private BigDecimal monto;

        @SerializedName("color")
        private String color;

        @SerializedName("porcentaje")
        private Double porcentaje;

        public String getCategoriaNombre() { return categoriaNombre; }
        public void setCategoriaNombre(String categoriaNombre) { this.categoriaNombre = categoriaNombre; }

        public BigDecimal getMonto() { return monto; }
        public void setMonto(BigDecimal monto) { this.monto = monto; }

        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }

        public Double getPorcentaje() { return porcentaje; }
        public void setPorcentaje(Double porcentaje) { this.porcentaje = porcentaje; }
    }
}
