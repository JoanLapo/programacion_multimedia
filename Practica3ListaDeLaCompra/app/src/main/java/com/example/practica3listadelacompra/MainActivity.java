package com.example.practica3listadelacompra;

import android.os.Bundle;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.Menu;
import android.view.ContextMenu.ContextMenuInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtNombre, edtCantidad;
    Button btnAgregar;
    ListView listView;
    Spinner spinner;

    ArrayList<Item> lista;
    ShoppingListAdapter adaptador;

    int[] imagenes = {
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_crop,
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_agenda
    };

    String[] categorias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        listView = findViewById(R.id.listViewCompra);
        spinner = findViewById(R.id.spinnerCategorias);

        lista = new ArrayList<>();

        adaptador = new ShoppingListAdapter(this, lista);
        listView.setAdapter(adaptador);

        // Categorias del Spinner
        categorias = new String[]{
                getString(R.string.fruta),
                getString(R.string.verdura),
                getString(R.string.bebida),
                getString(R.string.pan),
                getString(R.string.otros)
        };

        // Configurar Spinner
        AdaptadorSpinner adaptadorSpinner =
                new AdaptadorSpinner();

        spinner.setAdapter(adaptadorSpinner);

        // Boton para añadir
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarArticulo();
            }
        });

        // Activar menu contextual
        registerForContextMenu(listView);
    }

    // Metodo para añadir un articulo
    private void agregarArticulo() {

        String nombre = edtNombre.getText().toString().trim();
        String textoCantidad = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, R.string.completar_campos,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(textoCantidad);

        if (cantidad <= 0) {
            Toast.makeText(this, R.string.cantidad_incorrecta,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int posicion = spinner.getSelectedItemPosition();
        int imagen = imagenes[posicion];

        Item articulo = new Item(nombre, cantidad, imagen);

        lista.add(articulo);
        adaptador.notifyDataSetChanged();

        edtNombre.setText("");
        edtCantidad.setText("");
    }

    // Crear menu contextual
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle(R.string.opciones);

        menu.add(Menu.NONE, 1, Menu.NONE, R.string.agregar);
        menu.add(Menu.NONE, 2, Menu.NONE, R.string.eliminar);
    }

    // Acciones del menu contextual
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null) {
            return super.onContextItemSelected(item);
        }

        int posicion = info.position;

        if (item.getItemId() == 1) {

            Item articulo = lista.get(posicion);

            Item nuevo = new Item(
                    articulo.getNombre(),
                    articulo.getCantidad(),
                    articulo.getImagen()
            );

            lista.add(nuevo);
            adaptador.notifyDataSetChanged();

            return true;
        }

        if (item.getItemId() == 2) {

            lista.remove(posicion);
            adaptador.notifyDataSetChanged();

            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Adaptador del Spinner con imagenes
    private class AdaptadorSpinner extends ArrayAdapter<String> {

        public AdaptadorSpinner() {
            super(MainActivity.this,
                    R.layout.item_spinner, categorias);
        }

        @Override
        public View getView(int posicion, View vista, android.view.ViewGroup padre) {
            return crearVista(posicion, vista, padre);
        }

        @Override
        public View getDropDownView(int posicion, View vista,
                                    android.view.ViewGroup padre) {
            return crearVista(posicion, vista, padre);
        }

        private View crearVista(int posicion, View vista,
                                android.view.ViewGroup padre) {

            if (vista == null) {
                vista = getLayoutInflater().inflate(
                        R.layout.item_spinner, padre, false);
            }

            ImageView imagen = vista.findViewById(R.id.imgSpinner);
            TextView texto = vista.findViewById(R.id.txtSpinner);

            imagen.setImageResource(imagenes[posicion]);
            texto.setText(categorias[posicion]);

            return vista;
        }
    }
}