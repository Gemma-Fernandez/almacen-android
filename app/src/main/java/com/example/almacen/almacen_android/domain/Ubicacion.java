package com.example.almacen.almacen_android.domain;

import java.io.Serializable;
import java.time.LocalDate;

public class Ubicacion implements Serializable {

    private Integer id;
    private String codigoUbicacion;
    private Integer pasillo;
    private Float altura;
    private Integer capacidadMaxima;
    private Boolean ocupada;
    private LocalDate fechaUltimaRevision;

    public Ubicacion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoUbicacion() {
        return codigoUbicacion;
    }

    public void setCodigoUbicacion(String codigoUbicacion) {
        this.codigoUbicacion = codigoUbicacion;
    }

    public Integer getPasillo() {
        return pasillo;
    }

    public void setPasillo(Integer pasillo) {
        this.pasillo = pasillo;
    }

    public Float getAltura() {
        return altura;
    }

    public void setAltura(Float altura) {
        this.altura = altura;
    }

    public Integer getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(Integer capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public Boolean getOcupada() {
        return ocupada;
    }

    public void setOcupada(Boolean ocupada) {
        this.ocupada = ocupada;
    }

    public LocalDate getFechaUltimaRevision() {
        return fechaUltimaRevision;
    }

    public void setFechaUltimaRevision(LocalDate fechaUltimaRevision) {
        this.fechaUltimaRevision = fechaUltimaRevision;
    }

    // Lo que muestra el desplegable
    @Override
    public String toString() {
        return codigoUbicacion;
    }
}
