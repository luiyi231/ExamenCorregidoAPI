package com.example.examenapi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.examenapi.Empresa;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(@Nullable Context context){
        super(context, "ep.db", null,3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE empresas(" +
                "id INTEGER PRIMARY KEY ,"+
                "nombre TEXT,"+
                "telefono TEXT,"+
                "domicilio TEXT,"+
                "observaciones TEXT," +
                "contacto TEXT," +
                "abreviatura TEXT)"
        );
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS empresas");
        onCreate(db);
    }
    public boolean insertarOActualizar(Empresa empresa){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("id", empresa.getId());
        values.put("nombre", empresa.getNombre());
        values.put("telefono", empresa.getTelefono());
        values.put("domicilio", empresa.getDomicilio());
        values.put("observaciones", empresa.getObservacion());
        values.put("contacto", empresa.getContacto());
        values.put("abreviatura", empresa.getAbreviatura());

        long result = db.insertWithOnConflict(
                "empresas",
                null,
                values,
                SQLiteDatabase.CONFLICT_REPLACE
        );

        return result != -1;
    }

    public ArrayList<Empresa> obtenerEmpresas(){
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM empresas", null);
        if (cursor.moveToFirst()) {
            do {
                Empresa e = new Empresa(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                );
                lista.add(e);
            } while(cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
