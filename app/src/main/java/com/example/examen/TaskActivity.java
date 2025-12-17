package com.example.examen;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class TaskActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        // 🔹 Spinner correctamente enlazado por ID
        Spinner spinner = findViewById(R.id.spinnerCategoria);

        // 🔹 Datos del Spinner
        String[] categorias = {"Trabajo", "Estudio", "Personal"};

        // 🔹 Adaptador del Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        // 🔹 Asignar adaptador al Spinner
        spinner.setAdapter(adapter);
    }
}
