package com.example.layouts;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtResultado;

    boolean resultadoCalculado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculadora);

        txtResultado = findViewById(R.id.txtResultado);

        ponerBoton(R.id.btn0);
        ponerBoton(R.id.btn1);
        ponerBoton(R.id.btn2);
        ponerBoton(R.id.btn3);
        ponerBoton(R.id.btn4);
        ponerBoton(R.id.btn5);
        ponerBoton(R.id.btn6);
        ponerBoton(R.id.btn7);
        ponerBoton(R.id.btn8);
        ponerBoton(R.id.btn9);

        ponerBoton(R.id.btnSumar);
        ponerBoton(R.id.btnRestar);
        ponerBoton(R.id.btnMultiplicar);
        ponerBoton(R.id.btnDividir);

        ponerBoton(R.id.btnPunto);

        Button btnC = findViewById(R.id.btnC);

        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = txtResultado.getText().toString();

                if (texto.length() > 1) {
                    texto = texto.substring(0, texto.length() - 1);
                    txtResultado.setText(texto);
                } else {
                    txtResultado.setText("0");
                }
                resultadoCalculado = false;
            }
        });

        Button btnAC = findViewById(R.id.btnAC);

        btnAC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtResultado.setText("0");
                resultadoCalculado = false;
            }
        });
    }

    public void ponerBoton(int id) {
        Button boton = findViewById(id);

        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String caracter = boton.getText().toString();
                String texto = txtResultado.getText().toString();

                if (resultadoCalculado) {
                    if (caracter.equals("+") || caracter.equals("-")
                            || caracter.equals("x") || caracter.equals("/")) {
                        resultadoCalculado = false;
                    } else {
                        texto = "0";
                        resultadoCalculado = false;
                    }
                }

                if (caracter.equals("0") || caracter.equals("1")
                        || caracter.equals("2") || caracter.equals("3")
                        || caracter.equals("4") || caracter.equals("5")
                        || caracter.equals("6") || caracter.equals("7")
                        || caracter.equals("8") || caracter.equals("9")) {
                    int posicion = texto.lastIndexOf("+");
                    if (texto.lastIndexOf("-") > posicion) {
                        posicion = texto.lastIndexOf("-");
                    }
                    if (texto.lastIndexOf("×") > posicion) {
                        posicion = texto.lastIndexOf("×");
                    }
                    if (texto.lastIndexOf("/") > posicion) {
                        posicion = texto.lastIndexOf("/");
                    }

                    String numero = texto.substring(posicion + 1);

                    if (numero.equals("0")) {
                        if (!caracter.equals("0")) {
                            texto = texto.substring(0, posicion + 1) + caracter;
                        }
                    } else {
                        texto = texto + caracter;
                    }
                }

                else if (caracter.equals(".")) {
                    int posicion = texto.lastIndexOf("+");
                    if (texto.lastIndexOf("-") > posicion) {
                        posicion = texto.lastIndexOf("-");
                    }
                    if (texto.lastIndexOf("×") > posicion) {
                        posicion = texto.lastIndexOf("×");
                    }
                    if (texto.lastIndexOf("/") > posicion) {
                        posicion = texto.lastIndexOf("/");
                    }

                    String numero = texto.substring(posicion + 1);

                    if (!numero.contains(".")) {
                        if (numero.equals("")) {
                            texto = texto + "0.";
                        } else {
                            texto = texto + ".";
                        }
                    }
                }
            }
        });
    }
}