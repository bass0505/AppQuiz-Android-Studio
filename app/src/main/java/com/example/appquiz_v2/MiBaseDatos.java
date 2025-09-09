package com.example.appquiz_v2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

public class MiBaseDatos extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "appquiz.db";
    private static final int DATABASE_VERSION = 1;

    public MiBaseDatos(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String crearTablaPuntaje = "CREATE TABLE puntajes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "puntaje INTEGER NOT NULL)";
        db.execSQL(crearTablaPuntaje);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS puntajes");
        onCreate(db);
    }


    public long guardarPuntaje(String nombre, int puntaje) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", nombre);
        values.put("puntaje", puntaje);
        long id = db.insert("puntajes", null, values);
        db.close();
        return id;
    }
    public void actualizarPuntaje(String nombre, int puntaje) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("puntaje", puntaje);
        db.update("puntajes", values, "nombre = ?", new String[]{nombre});
        db.close();
    }
}
