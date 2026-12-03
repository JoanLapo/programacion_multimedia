package com.example.practica3listadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
public class ShoppingListAdapter extends BaseAdapter {

    private Context contexto;
    private ArrayList<Item> lista;
    private LayoutInflater inflater;

    public ShoppingListAdapter(Context contexto, ArrayList<Item> lista) {
        this.contexto = contexto;
        this.lista = lista;
        inflater = LayoutInflater.from(contexto);
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int posicion) {
        return lista.get(posicion);
    }

    @Override
    public long getItemId(int posicion) {
        return posicion;
    }

    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {

        if (vista == null) {
            vista = inflater.inflate(R.layout.item_shopping, padre, false);
        }

        ImageView imagen = vista.findViewById(R.id.imgArticulo);
        TextView nombre = vista.findViewById(R.id.txtNombre);
        TextView cantidad = vista.findViewById(R.id.txtCantidad);
        Button eliminar = vista.findViewById(R.id.btnEliminar);

        final Item articulo = lista.get(posicion);

        imagen.setImageResource(articulo.getImagen());
        nombre.setText(articulo.getNombre());
        cantidad.setText(contexto.getString(
                R.string.cantidad, articulo.getCantidad()));

        eliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.remove(articulo);
                notifyDataSetChanged();
            }
        });

        return vista;
    }
}
