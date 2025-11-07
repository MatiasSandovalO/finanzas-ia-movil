package com.finanzas.app.model;

import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;

public class TransaccionRequest {

    @SerializedName("monto")
    private BigDecimal monto;

    @SerializedName("categoriaId")
    private Long categoriaId;

    @SerializedName("tipo")
    private String tipo;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("comercio")
    private String comercio;

    @SerializedName("esRecurrente")
    private Boolean esRecurrente;

    public TransaccionRequest() {
        this.esRecurrente = false;
    }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getComercio() { return comercio; }
    public void setComercio(String comercio) { this.comercio = comercio; }

    public Boolean getEsRecurrente() { return esRecurrente; }
    public void setEsRecurrente(Boolean esRecurrente) { this.esRecurrente = esRecurrente; }
}
