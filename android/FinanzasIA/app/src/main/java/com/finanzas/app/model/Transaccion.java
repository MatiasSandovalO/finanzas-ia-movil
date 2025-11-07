package com.finanzas.app.model;

import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;

public class Transaccion {

    @SerializedName("id")
    private Long id;

    @SerializedName("monto")
    private BigDecimal monto;

    @SerializedName("tipo")
    private String tipo;

    @SerializedName("fecha")
    private String fecha;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("comercio")
    private String comercio;

    @SerializedName("categoriaNombre")
    private String categoriaNombre;

    @SerializedName("categoriaColor")
    private String categoriaColor;

    @SerializedName("categoriaIcono")
    private String categoriaIcono;

    public Transaccion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getComercio() { return comercio; }
    public void setComercio(String comercio) { this.comercio = comercio; }

    public String getCategoriaNombre() { return categoriaNombre; }
    public void setCategoriaNombre(String categoriaNombre) { this.categoriaNombre = categoriaNombre; }

    public String getCategoriaColor() { return categoriaColor; }
    public void setCategoriaColor(String categoriaColor) { this.categoriaColor = categoriaColor; }

    public String getCategoriaIcono() { return categoriaIcono; }
    public void setCategoriaIcono(String categoriaIcono) { this.categoriaIcono = categoriaIcono; }
}
