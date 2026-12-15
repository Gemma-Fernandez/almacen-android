package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Incidencia;

public interface IncidenciaFormContract {

    interface Model {
        void addIncidencia(Incidencia incidencia);
        void modifyIncidencia(Incidencia incidencia);
        void deleteIncidencia(Incidencia incidencia);
    }

    interface View {
        void showMessage(String message);
        void incidenciaSaved();
        void incidenciaDeleted();
    }

    interface Presenter {
        void addIncidencia(String titulo, String descripcion, boolean urgente, boolean resuelta);
        void modifyIncidencia(Incidencia incidencia, String titulo, String descripcion,
                              boolean urgente, boolean resuelta);
        void deleteIncidencia(Incidencia incidencia);
    }
}
