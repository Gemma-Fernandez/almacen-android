package com.example.almacen.almacen_android.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.adapter.IncidenciaAdapter;
import com.example.almacen.almacen_android.contract.IncidenciaListContract;
import com.example.almacen.almacen_android.domain.Incidencia;
import com.example.almacen.almacen_android.presenter.IncidenciaListPresenter;

import java.util.ArrayList;
import java.util.List;

public class IncidenciaListView extends AppCompatActivity implements IncidenciaListContract.View {

    private List<Incidencia> incidenciaList;
    private IncidenciaAdapter adapter;
    private IncidenciaListPresenter presenter;
    private TextView tvSinDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_incidencia_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvSinDatos = findViewById(R.id.tvSinDatos);
        incidenciaList = new ArrayList<>();

        RecyclerView recyclerView = findViewById(R.id.rvIncidencias);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new IncidenciaAdapter(incidenciaList);
        recyclerView.setAdapter(adapter);

        presenter = new IncidenciaListPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadAllIncidencias();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_incidencia_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_nueva_incidencia) {
            startActivity(new Intent(this, IncidenciaFormView.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void showIncidencias(List<Incidencia> incidencias) {
        incidenciaList.clear();
        incidenciaList.addAll(incidencias);
        adapter.notifyDataSetChanged();
        tvSinDatos.setVisibility(incidencias.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}