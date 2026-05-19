package com.example.sistemaalarmajava;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/**
 * Actividad principal de la app.
 * Simula un sistema de alarma que "detecta" movimiento mediante un botón.
 */
public class MainActivity extends AppCompatActivity {

    // Referencias a elementos de la interfaz.
    private TextView tvEstado;
    private TextView tvDetecciones;
    private TextView tvUltimaDeteccion;
    private ListView lvHistorial;

    // Variables de estado de la simulación.
    private int contadorDetecciones = 0;
    private final ArrayList<String> historial = new ArrayList<>();
    private ArrayAdapter<String> historialAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1) Enlazamos (findViewById) todos los controles de la pantalla.
        tvEstado = findViewById(R.id.tvEstado);
        tvDetecciones = findViewById(R.id.tvDetecciones);
        tvUltimaDeteccion = findViewById(R.id.tvUltimaDeteccion);

        Button btnSimular = findViewById(R.id.btnSimularAlerta);
        Button btnHistorial = findViewById(R.id.btnVerHistorial);
        Button btnLimpiar = findViewById(R.id.btnLimpiar);

        lvHistorial = findViewById(R.id.lvHistorial);

        // 2) Configuramos el ListView para mostrar el historial de detecciones.
        historialAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historial);
        lvHistorial.setAdapter(historialAdapter);

        // 3) Inicializamos la UI en estado normal.
        actualizarVistaNormal();

        // 4) Evento: botón "Simular Alerta".
        btnSimular.setOnClickListener(v -> simularAlerta());

        // 5) Evento: botón "Ver Historial" (mostrar/ocultar ListView).
        btnHistorial.setOnClickListener(v -> {
            if (lvHistorial.getVisibility() == View.VISIBLE) {
                lvHistorial.setVisibility(View.GONE);
            } else {
                lvHistorial.setVisibility(View.VISIBLE);
            }
        });

        // 6) Evento: botón "Limpiar".
        btnLimpiar.setOnClickListener(v -> limpiarSistema());
    }

    /**
     * Simula una detección de movimiento (como si el PIR se activara).
     */
    private void simularAlerta() {
        // Cambiamos estado visual a alerta.
        tvEstado.setText("⚠️ ¡MOVIMIENTO DETECTADO!");
        tvEstado.setTextColor(Color.parseColor("#FF5252"));

        // Sumamos una detección.
        contadorDetecciones++;
        tvDetecciones.setText("Detecciones: " + contadorDetecciones);

        // Obtenemos hora actual en formato legible.
        String horaActual = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        tvUltimaDeteccion.setText("Última detección: " + horaActual);

        // Guardamos un registro en el historial.
        String registro = "Detección #" + contadorDetecciones + " - " + horaActual;
        historial.add(0, registro); // Se agrega al inicio para ver lo más reciente arriba.
        historialAdapter.notifyDataSetChanged();

        // Mostramos una alerta modal para notificar al usuario.
        new AlertDialog.Builder(this)
                .setTitle("Alerta")
                .setMessage("¡Se detectó movimiento!")
                .setPositiveButton("OK", null)
                .show();
    }

    /**
     * Reinicia todos los datos y vuelve al estado normal.
     */
    private void limpiarSistema() {
        contadorDetecciones = 0;
        historial.clear();
        historialAdapter.notifyDataSetChanged();
        actualizarVistaNormal();
    }

    /**
     * Refresca la interfaz para mostrar el estado base (sin alerta activa).
     */
    private void actualizarVistaNormal() {
        tvEstado.setText("Estado: NORMAL ✅");
        tvEstado.setTextColor(Color.parseColor("#66BB6A"));
        tvDetecciones.setText("Detecciones: " + contadorDetecciones);
        tvUltimaDeteccion.setText("Última detección: --");
        lvHistorial.setVisibility(View.GONE);
    }
}
