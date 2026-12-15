package com.example.almacen.almacen_android.presenter;

import android.database.sqlite.SQLiteException;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.IncidenciaFormContract;
import com.example.almacen.almacen_android.domain.Incidencia;
import com.example.almacen.almacen_android.model.IncidenciaFormModel;
import com.example.almacen.almacen_android.view.IncidenciaFormView;

import java.time.LocalDate;

public class IncidenciaFormPresenter implements IncidenciaFormContract.Presenter {

    private IncidenciaFormModel model;
    private IncidenciaFormView view;

    public IncidenciaFormPresenter(IncidenciaFormView view) {
        this.view = view;
        this.model = new IncidenciaFormModel(view.getApplicationContext());
    }

    @Override
    public void addIncidencia(String titulo, String descripcion, boolean urgente, boolean resuelta,
                              String foto) {
        if (titulo.isEmpty()) {
            view.showMessage(view.getString(R.string.error_titulo));
            return;
        }
        Incidencia incidencia = new Incidencia(titulo, descripcion,
                LocalDate.now().toString(), urgente, resuelta);
        incidencia.setFoto(foto);
        try {
            model.addIncidencia(incidencia);
            view.incidenciaSaved();
        } catch (SQLiteException e) {
            view.showMessage(view.getString(R.string.error_guardar_incidencia));
        }
    }

    @Override
    public void modifyIncidencia(Incidencia incidencia, String titulo, String descripcion,
                                 boolean urgente, boolean resuelta, String foto) {
        if (titulo.isEmpty()) {
            view.showMessage(view.getString(R.string.error_titulo));
            return;
        }
        incidencia.setTitulo(titulo);
        incidencia.setDescripcion(descripcion);
        incidencia.setUrgente(urgente);
        incidencia.setResuelta(resuelta);
        incidencia.setFoto(foto);
        try {
            model.modifyIncidencia(incidencia);
            view.incidenciaSaved();
        } catch (SQLiteException e) {
            view.showMessage(view.getString(R.string.error_guardar_incidencia));
        }
    }

    @Override
    public void deleteIncidencia(Incidencia incidencia) {
        try {
            model.deleteIncidencia(incidencia);
            view.incidenciaDeleted();
        } catch (SQLiteException e) {
            view.showMessage(view.getString(R.string.error_eliminar_incidencia));
        }
    }
}
