package com.example.sqlite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    private Button btnIniciar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        btnIniciar = findViewById(R.id.login_btnEntrar);
        
        // Configurar iconos de Fluent UI dinámicamente
        configurarIconosFluentUI();
        
        btnIniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ir directamente a la lista de tareas
                Intent intent = new Intent(MainActivity.this, ListUsuarioActivity.class);
                startActivity(intent);
            }
        });
    }
    
    private void configurarIconosFluentUI() {
        try {
            // Configurar iconos de Fluent UI en los elementos de la interfaz
            // Los iconos ya están configurados en los layouts
        } catch (Exception e) {
            // Manejo silencioso de errores
        }
    }
}