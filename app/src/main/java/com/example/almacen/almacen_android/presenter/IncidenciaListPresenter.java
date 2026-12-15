package com.example.almacen.almacen_android.presenter;

import android.database.sqlite.SQLiteException;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.IncidenciaListContract;
import com.example.almacen.almacen_android.model.IncidenciaListModel;
import com.example.almacen.almacen_android.view.IncidenciaListView;

public class IncidenciaListPresenter implements IncidenciaListContract.Presenter {

    private IncidenciaListModel model;
    private IncidenciaListView view;

    public IncidenciaListPresenter(IncidenciaListView view) {
        this.view = view;
        this.model = new IncidenciaListModel(view.getApplicationContext());
    }

    @Override
    public void loadAllIncidencias() {
        try {
            view.showIncidencias(model.loadAllIncidencias());
        } catch (SQLiteException e) {
            view.showMessage(view.getString(R.string.error_cargar_incidencias));
        }
    }
}
