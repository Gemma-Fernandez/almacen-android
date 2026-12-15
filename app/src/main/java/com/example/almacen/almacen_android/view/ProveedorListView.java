package com.example.almacen.almacen_android.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.adapter.ProveedorAdapter;
import com.example.almacen.almacen_android.contract.ProveedorListContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.presenter.ProveedorListPresenter;

import java.util.ArrayList;
import java.util.List;

public class ProveedorListView extends AppCompatActivity implements ProveedorListContract.View {

    private List<Proveedor> proveedorList;
    private ProveedorAdapter adapter;
    private ProveedorListPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proveedor_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        proveedorList = new ArrayList<>();

        RecyclerView recyclerView = findViewById(R.id.rvProveedores);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProveedorAdapter(proveedorList);
        recyclerView.setAdapter(adapter);

        presenter = new ProveedorListPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadAllProveedores();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_proveedor_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_nuevo_proveedor) {
            startActivity(new Intent(this, ProveedorFormView.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void showProveedores(List<Proveedor> proveedores) {
        proveedorList.clear();
        proveedorList.addAll(proveedores);
        adapter.notifyDataSetChanged();
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}