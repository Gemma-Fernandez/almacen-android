package com.example.almacen.almacen_android.domain;

import java.io.Serializable;
import java.time.LocalDate;

public class Proveedor implements Serializable {

    private Integer id;
    private String cif;
    private String nombreEmpresa;
    private Integer telefono;
    private Float evaluacionCalidad;
    private Boolean activo;
    private LocalDate fechaInicioContrato;
    private String direccion;
    private Double latitud;
    private Double longitud;

    public Proveedor() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public Float getEvaluacionCalidad() {
        return evaluacionCalidad;
    }

    public void setEvaluacionCalidad(Float evaluacionCalidad) {
        this.evaluacionCalidad = evaluacionCalidad;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public LocalDate getFechaInicioContrato() {
        return fechaInicioContrato;
    }

    public void setFechaInicioContrato(LocalDate fechaInicioContrato) {
        this.fechaInicioContrato = fechaInicioContrato;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public Proveedor(String cif, String nombreEmpresa, Integer telefono, Float evaluacionCalidad,
                     Boolean activo, LocalDate fechaInicioContrato) {
        this.cif = cif;
        this.nombreEmpresa = nombreEmpresa;
        this.telefono = telefono;
        this.evaluacionCalidad = evaluacionCalidad;
        this.activo = activo;
        this.fechaInicioContrato = fechaInicioContrato;

    }

    // Lo que muestra el desplegable
    @Override
    public String toString() {
        return nombreEmpresa;
    }
}