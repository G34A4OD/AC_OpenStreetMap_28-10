package com.example.ac_openstreetmap_28_10;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.ac_openstreetmap_28_10.fragments.FormularioFragment;
import com.example.ac_openstreetmap_28_10.fragments.MapaFragment;
import com.example.ac_openstreetmap_28_10.models.Ubicacion;

public class MainActivity extends AppCompatActivity implements 
        MapaFragment.OnLocationSelectedListener,
        FormularioFragment.OnUbicacionGuardadaListener {

    private FormularioFragment formularioFragment;
    private MapaFragment mapaFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Obtener referencias a los fragments
        formularioFragment = (FormularioFragment)
                getSupportFragmentManager().findFragmentById(R.id.fragment_formulario);
        mapaFragment = (MapaFragment)
                getSupportFragmentManager().findFragmentById(R.id.fragment_mapa);
    }

    @Override
    public void onLocationSelected(double lat, double lon) {
        if (formularioFragment != null) {
            formularioFragment.actualizarCoordenadas(lat, lon);
        }
    }

    @Override
    public void onUbicacionGuardada(Ubicacion ubicacion) {
        if (mapaFragment != null) {
            mapaFragment.agregarUbicacionGuardada(ubicacion);
        }
    }
}