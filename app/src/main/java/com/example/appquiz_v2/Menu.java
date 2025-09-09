package com.example.appquiz_v2;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;

public class Menu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText inputTexto = findViewById(R.id.txt_nombre);
        Button btnComenzar = findViewById(R.id.btn_Comenzar);


        btnComenzar.setEnabled(false);


        inputTexto.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnComenzar.setEnabled(s.toString().trim().length() > 0);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });


        MiBaseDatos miBD = new MiBaseDatos(this);

        btnComenzar.setOnClickListener(v -> {
            String nombre = inputTexto.getText().toString().trim();
            if (!nombre.isEmpty()) {
                miBD.guardarPuntaje(nombre, 0);
                Intent intent = new Intent(Menu.this, Escena1.class);
                intent.putExtra("nombre", nombre);
                startActivity(intent);
            }
        });

        Button btnSalir = findViewById(R.id.btn_salir);
        btnSalir.setOnClickListener(v -> finishAffinity());



    }

}