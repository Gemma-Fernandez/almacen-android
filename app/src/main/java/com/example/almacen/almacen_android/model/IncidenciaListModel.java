package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.contract.IncidenciaListContract;
import com.example.almacen.almacen_android.db.AppDatabase;
import com.example.almacen.almacen_android.domain.Incidencia;

import java.util.List;

public class IncidenciaListModel implements IncidenciaListContract.Model {

    private Context context;

    public IncidenciaListModel(Context context) {
        this.context = context;
    }

    @Override
    public List<Incidencia> loadAllIncidencias() {
        AppDatabase db = AppDatabase.getInstance(context);
        return db.incidenciaDao().getAll();
    }
}