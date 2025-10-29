package com.example.ac_openstreetmap_28_10.fragments;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.ac_openstreetmap_28_10.R;
import com.example.ac_openstreetmap_28_10.models.Ubicacion;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;
import java.util.List;

public class MapaFragment extends Fragment {

    private MapView mapView;
    private OnLocationSelectedListener listener;
    private List<Ubicacion> ubicacionesGuardadas = new ArrayList<>();
    private String colorMarkerActual = "Rojo";

    public interface OnLocationSelectedListener {
        void onLocationSelected(double lat, double lon);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnLocationSelectedListener) {
            listener = (OnLocationSelectedListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mapa, container, false);

        Configuration.getInstance().setUserAgentValue(requireContext().getPackageName());
        mapView = view.findViewById(R.id.mapView);
        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(15.0);
        mapView.getController().setCenter(new GeoPoint(-17.7833, -63.1821)); // Santa Cruz

        // Cargar ubicaciones guardadas
        cargarUbicacionesGuardadas();

        mapView.setOnTouchListener((v, event) -> {
            if (event.getAction() == android.view.MotionEvent.ACTION_UP) {
                GeoPoint punto = (GeoPoint) mapView.getProjection().fromPixels((int) event.getX(), (int) event.getY());
                
                // Limpiar solo los markers temporales (no los guardados)
                limpiarMarkersTemporales();
                
                // Crear marker temporal con color seleccionado
                Marker marker = new Marker(mapView);
                marker.setPosition(punto);
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                marker.setTitle("Ubicación seleccionada");
                
                // Aplicar color al marker
                aplicarColorMarker(marker, colorMarkerActual);
                
                mapView.getOverlays().add(marker);
                mapView.invalidate();

                if (listener != null) {
                    listener.onLocationSelected(punto.getLatitude(), punto.getLongitude());
                }
            }
            return false;
        });

        return view;
    }

    public void setColorMarkerActual(String color) {
        this.colorMarkerActual = color;
    }

    private void aplicarColorMarker(Marker marker, String color) {
        Drawable icono;
        switch (color) {
            case "Rojo":
                icono = ContextCompat.getDrawable(requireContext(), R.drawable.ic_marker_red);
                break;
            case "Azul":
                icono = ContextCompat.getDrawable(requireContext(), R.drawable.ic_marker_blue);
                break;
            case "Verde":
                icono = ContextCompat.getDrawable(requireContext(), R.drawable.ic_marker_green);
                break;
            default:
                icono = ContextCompat.getDrawable(requireContext(), R.drawable.ic_marker_red);
                break;
        }
        
        if (icono != null) {
            marker.setIcon(icono);
        }
    }

    private void limpiarMarkersTemporales() {
        // Solo remover markers que no sean de ubicaciones guardadas
        List<org.osmdroid.views.overlay.Overlay> overlays = mapView.getOverlays();
        overlays.removeIf(overlay -> {
            if (overlay instanceof Marker) {
                Marker marker = (Marker) overlay;
                return marker.getTitle() != null && marker.getTitle().equals("Ubicación seleccionada");
            }
            return false;
        });
    }

    public void agregarUbicacionGuardada(Ubicacion ubicacion) {
        ubicacionesGuardadas.add(ubicacion);
        mostrarUbicacionEnMapa(ubicacion);
    }

    private void mostrarUbicacionEnMapa(Ubicacion ubicacion) {
        Marker marker = new Marker(mapView);
        marker.setPosition(new GeoPoint(ubicacion.getLatitud(), ubicacion.getLongitud()));
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(ubicacion.getNombre());
        marker.setSnippet(ubicacion.getDescripcion());
        
        // Aplicar color según la ubicación guardada
        aplicarColorMarker(marker, ubicacion.getColor());
        
        mapView.getOverlays().add(marker);
        mapView.invalidate();
    }

    private void cargarUbicacionesGuardadas() {
        // Aquí podrías cargar las ubicaciones desde SharedPreferences
        // Por ahora mantenemos la lista vacía
    }
}
