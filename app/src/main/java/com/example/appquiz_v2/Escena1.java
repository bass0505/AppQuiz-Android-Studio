package com.example.appquiz_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Escena1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_escena1);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        Button button4 = findViewById(R.id.button4);
        Button button5 = findViewById(R.id.button5);
        Button button6 = findViewById(R.id.button6);


        Button[][] grupos = {
                {button1, button2},
                {button3, button4},
                {button5, button6}
        };

        // Configurar comportamiento de selección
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


        String nombreJugador = getIntent().getStringExtra("nombre");


        Button btnSiguiente = findViewById(R.id.btn_siguiente);
        btnSiguiente.setOnClickListener(v -> {
            int puntajeEscena1 = 0;

            // Sumar 1 punto por cada respuesta correcta
            if (button1.isSelected()) puntajeEscena1++;
            if (button3.isSelected()) puntajeEscena1++;
            if (button5.isSelected()) puntajeEscena1++;


            Intent intent = new Intent(Escena1.this, Escena2.class);
            intent.putExtra("puntajeAcumulado", puntajeEscena1);
            intent.putExtra("nombre", nombreJugador);
            startActivity(intent);
        });
    }
}
