package com.example.almacen.almacen_android.domain;

import java.io.Serializable;
import java.time.LocalDate;

public class Producto implements Serializable {

    private Integer id;
    private String codigoSKU;
    private String nombre;
    private Float precio;
    private Integer stock;
    private Boolean perecedero;
    private LocalDate fechaAlta;
    private Integer ubicacionId;
    private Integer proveedorId;

    public Producto() {
    }

    public Producto(String codigoSKU, String nombre, Float precio, Integer stock,
                    Boolean perecedero, LocalDate fechaAlta) {
        this.codigoSKU = codigoSKU;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.perecedero = perecedero;
        this.fechaAlta = fechaAlta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoSKU() {
        return codigoSKU;
    }

    public void setCodigoSKU(String codigoSKU) {
        this.codigoSKU = codigoSKU;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Float getPrecio() {
        return precio;
    }

    public void setPrecio(Float precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Boolean getPerecedero() {
        return perecedero;
    }

    public void setPerecedero(Boolean perecedero) {
        this.perecedero = perecedero;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Integer getUbicacionId() {
        return ubicacionId;
    }

    public void setUbicacionId(Integer ubicacionId) {
        this.ubicacionId = ubicacionId;
    }

    public Integer getProveedorId() {
        return proveedorId;
    }

    public void setProveedorId(Integer proveedorId) {
        this.proveedorId = proveedorId;
    }
}
