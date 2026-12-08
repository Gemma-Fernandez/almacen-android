package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Incidencia;

import java.util.List;

public interface IncidenciaListContract {

    interface Model {
        List<Incidencia> loadAllIncidencias();
    }

    interface View {
        void showIncidencias(List<Incidencia> incidencias);
        void showMessage(String message);
    }

    interface Presenter {
        void loadAllIncidencias();
    }
}