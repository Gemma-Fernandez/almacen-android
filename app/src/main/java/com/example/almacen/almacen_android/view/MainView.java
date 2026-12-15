package com.example.almacen.almacen_android.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;

public class MainView extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_preferencias) {
            mostrarProximamente();
            return true;
        } else if (item.getItemId() == R.id.menu_acerca_de) {
            mostrarAcercaDe();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void mostrarAcercaDe() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.menu_acerca_de)
                .setMessage(R.string.acerca_de_mensaje)
                .setPositiveButton(android.R.string.ok, null);
        builder.create().show();
    }

    public void irAProductos(View view) {
        Intent intent = new Intent(this, ProductoListView.class);
        startActivity(intent);
    }

    public void irAProveedores(View view) {
        startActivity(new Intent(this, ProveedorListView.class));
    }

    public void irAIncidencias(View view) {
        startActivity(new Intent(this, IncidenciaListView.class));
    }

    public void irAMapa(View view) {
        startActivity(new Intent(this, MapaView.class));
    }

    private void mostrarProximamente() {
        Toast.makeText(this, R.string.proximamente, Toast.LENGTH_SHORT).show();
    }
}