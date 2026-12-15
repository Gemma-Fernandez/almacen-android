package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.contract.IncidenciaFormContract;
import com.example.almacen.almacen_android.db.AppDatabase;
import com.example.almacen.almacen_android.domain.Incidencia;

public class IncidenciaFormModel implements IncidenciaFormContract.Model {

    private Context context;

    public IncidenciaFormModel(Context context) {
        this.context = context;
    }

    @Override
    public void addIncidencia(Incidencia incidencia) {
        AppDatabase.getInstance(context).incidenciaDao().insert(incidencia);
    }

    @Override
    public void modifyIncidencia(Incidencia incidencia) {
        AppDatabase.getInstance(context).incidenciaDao().update(incidencia);
    }

    @Override
    public void deleteIncidencia(Incidencia incidencia) {
        AppDatabase.getInstance(context).incidenciaDao().delete(incidencia);
    }
}
