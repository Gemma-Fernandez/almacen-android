package com.example.almacen.almacen_android.util;

import android.content.Context;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.OnlineTileSourceBase;
import org.osmdroid.tileprovider.tilesource.XYTileSource;
import org.osmdroid.util.GeoPoint;

public class MapUtils {

    //punto inicial de los mapas
    public static final GeoPoint ZARAGOZA = new GeoPoint(41.6488, -0.8891);


    public static final OnlineTileSourceBase MAPA_OSM = new XYTileSource(
            "OsmAlmacen", 0, 19, 256, ".png",
            new String[]{"https://tile.openstreetmap.org/"},
            "© OpenStreetMap contributors");

    //llamarlo ANTES de setContentView en cada Activity
    public static void configurar(Context context) {
        Configuration.getInstance().load(context,
                context.getSharedPreferences("osmdroid", Context.MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(
                "AlmacenGemmaDAM/1.0 (proyecto educativo de 2 DAM)");
    }
}