package com.example.almacen.almacen_android.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.MapaContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.presenter.MapaPresenter;
import com.example.almacen.almacen_android.util.MapUtils;

import org.osmdroid.api.IMapController;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.CopyrightOverlay;
import org.osmdroid.views.overlay.Marker;

import java.util.List;

public class MapaView extends AppCompatActivity implements MapaContract.View {

    private MapView mapView;
    private MapaPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MapUtils.configurar(this);   // Siempre antes de setContentView
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mapa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mapView = findViewById(R.id.mapView);
        mapView.setTileSource(MapUtils.MAPA_OSM);
        mapView.setMultiTouchControls(true);

        IMapController controller = mapView.getController();
        controller.setZoom(12.0);
        controller.setCenter(MapUtils.ZARAGOZA);

        presenter = new MapaPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
        presenter.loadProveedores();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    public void showProveedoresEnMapa(List<Proveedor> proveedores) {
        mapView.getOverlays().clear();
        mapView.getOverlays().add(new CopyrightOverlay(this));

        for (Proveedor proveedor : proveedores) {
            Marker marker = new Marker(mapView);
            marker.setPosition(new GeoPoint(proveedor.getLatitud(), proveedor.getLongitud()));
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
            marker.setTitle(proveedor.getNombreEmpresa());
            marker.setSnippet(proveedor.getDireccion());
            mapView.getOverlays().add(marker);
        }

        mapView.invalidate();   // Redibuja el mapa con marcadores
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}