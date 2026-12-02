package com.example.cuentabar;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etCuenta;
    CheckBox cbPropina;
    SeekBar seekPropina;
    TextView tvPorcentaje;
    RadioButton rbEfectivo, rbTarjeta;
    RatingBar ratingServicio;
    Button btnCalcular;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCuenta = findViewById(R.id.etCuenta);
        cbPropina = findViewById(R.id.cbPropina);
        seekPropina = findViewById(R.id.seekPropina);
        tvPorcentaje = findViewById(R.id.tvPorcentaje);
        rbEfectivo = findViewById(R.id.rbEfectivo);
        rbTarjeta = findViewById(R.id.rbTarjeta);
        ratingServicio = findViewById(R.id.ratingServicio);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        tvPorcentaje.setText(getString(R.string.porcentaje, 10));

        seekPropina.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvPorcentaje.setText(getString(R.string.porcentaje, progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnCalcular.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                String texto = etCuenta.getText().toString();

                if (texto.isEmpty()) {
                    tvResultado.setText(R.string.error_vacio);
                    tvResultado.setTextColor(0xFFFF0000);
                } else {

                    double cuenta = 0;

                    try {
                        cuenta = Double.parseDouble(texto.replace(",", "."));

                        if (cuenta <= 0) {
                            tvResultado.setText(R.string.error_cuenta);
                            tvResultado.setTextColor(0xFFFF0000);
                        } else {

                            int porcentaje = seekPropina.getProgress();
                            double propina = 0;

                            if (cbPropina.isChecked()) {
                                propina = cuenta * porcentaje / 100;
                            }

                            double total = cuenta + propina;

                            String metodo;

                            if (rbEfectivo.isChecked()) {
                                metodo = getString(R.string.efectivo);
                            } else {
                                metodo = getString(R.string.tarjeta);
                            }

                            float valoracion = ratingServicio.getRating();

                            tvResultado.setText(getString(R.string.resultado,
                                    String.format("%.2f", cuenta), porcentaje,
                                    String.format("%.2f", propina),
                                    String.format("%.2f", total), metodo, valoracion));

                            tvResultado.setTextColor(0xFF1565C0);
                        }

                    } catch (NumberFormatException e) {

                        tvResultado.setText(R.string.error_numero);
                        tvResultado.setTextColor(0xFFFF0000);
                    }
                }
            }
        });
    }
}