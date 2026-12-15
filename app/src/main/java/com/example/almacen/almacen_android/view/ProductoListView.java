package com.example.almacen.almacen_android.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.adapter.ProductoAdapter;
import com.example.almacen.almacen_android.contract.ProductoListContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.presenter.ProductoListPresenter;

import java.util.ArrayList;
import java.util.List;

public class ProductoListView extends AppCompatActivity implements ProductoListContract.View {

    private List<Producto> productoList;
    private ProductoAdapter adapter;
    private ProductoListPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_producto_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        productoList = new ArrayList<>();

        RecyclerView recyclerView = findViewById(R.id.rvProductos);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductoAdapter(productoList);
        recyclerView.setAdapter(adapter);

        presenter = new ProductoListPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadAllProductos();
    }

    @Override
    public void showProductos(List<Producto> productos) {
        productoList.clear();
        productoList.addAll(productos);
        adapter.notifyDataSetChanged();
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_producto_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_nuevo_producto) {
            Intent intent = new Intent(this, ProductoFormView.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
