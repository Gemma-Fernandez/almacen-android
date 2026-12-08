package com.example.almacen.almacen_android.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.almacen.almacen_android.domain.Incidencia;
import com.example.almacen.almacen_android.util.Constants;

@Database(entities = {Incidencia.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract IncidenciaDao incidenciaDao();

    private static AppDatabase instance;

    // Devuelve siempre la misma base de datos
    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, Constants.DATABASE_NAME)
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
