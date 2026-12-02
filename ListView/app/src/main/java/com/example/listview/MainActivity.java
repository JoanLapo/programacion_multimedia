package com.example.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ListView listaPaises;
    TextView txtPais;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listaPaises = findViewById(R.id.listaPaises);
        txtPais = findViewById(R.id.txtPais);

        String[] paises = {
                "Noruega",
                "Suecia",
                "Finlandia",
                "Dinamarca",
                "Irlanda",
                "Suiza",
                "Croacia",
                "Rumanía",
                "Hungría",
                "Bulgaria"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                paises
        );

        listaPaises.setAdapter(adaptador);

        listaPaises.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                txtPais.setText(paises[position]);

            }
        });
    }
}