package com.example.almacen.almacen_android.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.almacen.almacen_android.domain.Incidencia;

import java.util.List;

@Dao
public interface IncidenciaDao {

    // Primero las pendientes; de ellas urgentes y más recientes arriba
    @Query("SELECT * FROM incidencias ORDER BY resuelta ASC, urgente DESC, fecha DESC, id DESC")
    List<Incidencia> getAll();

    @Insert
    void insert(Incidencia incidencia);

    @Update
    void update(Incidencia incidencia);

    @Delete
    void delete(Incidencia incidencia);
}
