package com.example.almacen.almacen_android.domain;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "incidencias")
public class Incidencia implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo
    private String titulo;
    @ColumnInfo
    private String descripcion;
    @ColumnInfo
    private String fecha;
    @ColumnInfo
    private boolean urgente;
    @ColumnInfo
    private boolean resuelta;
    @ColumnInfo
    private String foto;

    public Incidencia() {
    }

    @Ignore
    public Incidencia(String titulo, String descripcion, String fecha, boolean urgente, boolean resuelta) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.urgente = urgente;
        this.resuelta = resuelta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    public boolean isResuelta() {
        return resuelta;
    }

    public void setResuelta(boolean resuelta) {
        this.resuelta = resuelta;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
}