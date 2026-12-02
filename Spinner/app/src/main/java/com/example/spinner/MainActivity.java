package com.example.spinner;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    miSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

        setContentView(R.layout.spinner);
        Spinner miSpinner = (Spinner) findViewById(R.id.miSpinner);
        String[] valores = {"Star Wars", "Reservoir dogs", "El Club de la lucha", "Snach: Cerdos y Diamantes"};
        miSpinner.setAdapter(new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,
                valores));

        @Override
        public void onItemSelected(AdapterView<?> adapterView, View view, int position, long l) {
            System.out.println("Has seleccionado el valor:" + adapterView.getItemAtPosition(position));
        }

        @Override
        public void onNothingSelected(AdapterView<?> adapterView) {
            System.out.println("No has seleccionado nada");
        }
    }
}