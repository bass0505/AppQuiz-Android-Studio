package com.example.appquiz_v2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Puntaje extends AppCompatActivity {

    private ListView listView;
    private MiBaseDatos dbHelper;
    private ArrayList<String> listaUsuarios;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_puntaje);

        listView = findViewById(R.id.listViewPuntaje);
        dbHelper = new MiBaseDatos(this);


        Button btnBorrar = findViewById(R.id.btn_borrar);
        btnBorrar.setOnClickListener(v -> {

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            db.delete("puntajes", null, null);
            db.close();


            if (listaUsuarios != null) listaUsuarios.clear();
            if (adapter != null) adapter.notifyDataSetChanged();

            Toast.makeText(this, "Todos los registros fueron eliminados", Toast.LENGTH_SHORT).show();
        });


        int puntajeTotal = getIntent().getIntExtra("puntajeTotal", 0);

        String nombreJugador = getIntent().getStringExtra("nombreJugador");
        dbHelper.guardarPuntaje(nombreJugador, puntajeTotal);


        cargarUsuarios();
    }

    private void cargarUsuarios() {
        listaUsuarios = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT nombre, puntaje FROM puntajes ORDER BY puntaje DESC", null);

        if (cursor.moveToFirst()) {
            do {
                String fila = cursor.getString(0) + " - " + cursor.getInt(1);
                listaUsuarios.add(fila);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaUsuarios);
        listView.setAdapter(adapter);
    }
}

