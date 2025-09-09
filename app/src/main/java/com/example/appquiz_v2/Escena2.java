package com.example.appquiz_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Escena2 extends AppCompatActivity {

    private int puntajeAcumulado; // Puntaje recibido de Escena1
    private String nombreJugador;  // Nombre del jugador

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_escena2);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        puntajeAcumulado = getIntent().getIntExtra("puntajeAcumulado", 0);
        nombreJugador = getIntent().getStringExtra("nombre");


        Button button7 = findViewById(R.id.button7);
        Button button8 = findViewById(R.id.button8);
        Button button9 = findViewById(R.id.button9);
        Button button10 = findViewById(R.id.button10);
        Button button11 = findViewById(R.id.button11);
        Button button14 = findViewById(R.id.button14);


        Button[][] grupos = {
                {button14, button7, button8},
                {button9, button10, button11},
        };


        for (Button[] grupo : grupos) {
            for (Button b : grupo) {
                b.setOnClickListener(view -> {
                    boolean seleccion = !view.isSelected();
                    view.setSelected(seleccion);


                    for (Button otro : grupo) {
                        if (otro != view) {
                            otro.setEnabled(!seleccion);
                        }
                    }
                });
            }
        }


        Button btnSiguiente2 = findViewById(R.id.btn_siguiente2);
        btnSiguiente2.setOnClickListener(v -> {
            int puntajeEscena2 = 0;


            if (button7.isSelected()) puntajeEscena2++;
            if (button10.isSelected()) puntajeEscena2++;


            int puntajeTotal = puntajeAcumulado + puntajeEscena2;


            MiBaseDatos miBD = new MiBaseDatos(this);
            miBD.actualizarPuntaje(nombreJugador, puntajeTotal);


            Intent intent = new Intent(Escena2.this, Puntaje.class);
            intent.putExtra("puntajeTotal", puntajeTotal);
            startActivity(intent);
        });
    }
}

