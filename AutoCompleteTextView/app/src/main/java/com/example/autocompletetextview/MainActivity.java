package com.example.autocompletetextview;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // Estos son los elementos que se sugerirán
        String[] opciones = {"Opcion1", "Opcion2", "Opcion3", "Opcion4", "Opcion5"};
        // Aquí se asigna el elemento AutoCompleteTextView creado en el XML al Java
        AutoCompleteTextView textoLeido = findViewById(R.id.miTexto);
        // Creamos un ArrayAdapter al que le pasamos el array de strings
        // La misión de este ArrayAdapter es adaptar los datos del array al AutoCompleteTextView
        ArrayAdapter<String> adaptador = new ArrayAdapter<String>(this,
                android.R.layout.simple_dropdown_item_1line, opciones);
        // Por último se le pasa al adaptador la instancia del texto definida en el XML
        textoLeido.setAdapter(adaptador);
    }
}