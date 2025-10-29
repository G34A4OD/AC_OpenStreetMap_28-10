package com.example.ac_openstreetmap_28_10.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.ac_openstreetmap_28_10.R;
import com.example.ac_openstreetmap_28_10.models.Ubicacion;

import java.util.ArrayList;
import java.util.List;

public class FormularioFragment extends Fragment {

    private EditText editNombre;
    private EditText editDescripcion;
    private Spinner spinnerColor;
    private TextView textCoordenadas;
    private Button btnGuardar;
    
    private double latitudActual = 0.0;
    private double longitudActual = 0.0;
    
    private OnUbicacionGuardadaListener listener;

    public interface OnUbicacionGuardadaListener {
        void onUbicacionGuardada(Ubicacion ubicacion);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnUbicacionGuardadaListener) {
            listener = (OnUbicacionGuardadaListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_formulario, container, false);

        // Inicializar vistas
        editNombre = view.findViewById(R.id.editNombre);
        editDescripcion = view.findViewById(R.id.editDescripcion);
        spinnerColor = view.findViewById(R.id.spinnerColor);
        textCoordenadas = view.findViewById(R.id.textCoordenadas);
        btnGuardar = view.findViewById(R.id.btnGuardar);

        // Configurar botón guardar
        btnGuardar.setOnClickListener(v -> guardarUbicacion());

        return view;
    }

    public void actualizarCoordenadas(double lat, double lon) {
        latitudActual = lat;
        longitudActual = lon;
        if (textCoordenadas != null) {
            textCoordenadas.setText(String.format("Coordenadas: %.6f, %.6f", lat, lon));
        }
    }

    private void guardarUbicacion() {
        String nombre = editNombre.getText().toString().trim();
        String descripcion = editDescripcion.getText().toString().trim();
        String color = spinnerColor.getSelectedItem().toString();

        if (nombre.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingresa un nombre", Toast.LENGTH_SHORT).show();
            return;
        }

        if (latitudActual == 0.0 && longitudActual == 0.0) {
            Toast.makeText(getContext(), "Por favor selecciona una ubicación en el mapa", Toast.LENGTH_SHORT).show();
            return;
        }

        Ubicacion ubicacion = new Ubicacion(nombre, descripcion, latitudActual, longitudActual, color);
        
        // Guardar en SharedPreferences
        guardarEnSharedPreferences(ubicacion);
        
        // Notificar a la Activity
        if (listener != null) {
            listener.onUbicacionGuardada(ubicacion);
        }

        Toast.makeText(getContext(), "Ubicación guardada exitosamente!", Toast.LENGTH_SHORT).show();
        
        // Limpiar formulario
        limpiarFormulario();
    }

    private void guardarEnSharedPreferences(Ubicacion ubicacion) {
        SharedPreferences prefs = getContext().getSharedPreferences("ubicaciones", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        
        int contador = prefs.getInt("contador", 0);
        contador++;
        
        editor.putString("nombre_" + contador, ubicacion.getNombre());
        editor.putString("descripcion_" + contador, ubicacion.getDescripcion());
        editor.putFloat("latitud_" + contador, (float) ubicacion.getLatitud());
        editor.putFloat("longitud_" + contador, (float) ubicacion.getLongitud());
        editor.putString("color_" + contador, ubicacion.getColor());
        editor.putInt("contador", contador);
        
        editor.apply();
    }

    private void limpiarFormulario() {
        editNombre.setText("");
        editDescripcion.setText("");
        spinnerColor.setSelection(0);
        textCoordenadas.setText("Coordenadas: - , -");
        latitudActual = 0.0;
        longitudActual = 0.0;
    }
}
