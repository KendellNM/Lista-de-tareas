package com.example.sqlite.config;

import android.database.sqlite.SQLiteOpenHelper;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class BDHelper extends SQLiteOpenHelper {
    private static final String DB_NAME  = "DB2025";
    private static final int DB_VERSION = 1;
    public BDHelper(Context context){
        super(context,DB_NAME, null, DB_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        //creamos la tabla de tareas
        db.execSQL("create table tareas(_id integer primary key autoincrement, "
                +"titulo text not null, descripcion text not null, estado integer not null)");
        db.execSQL("insert into tareas(titulo, descripcion, estado) values('Redes', 'Crear capa física', 1)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
    public static class Tareas{
        public static final String TABLE = "tareas";
        public static final String _ID = "_id";
        public static final String TITULO = "titulo";
        public static final String DESCRIPCION = "descripcion";
        public static final String ESTADO = "estado";
        public static final String[] COLUMNAS = new String[]{_ID, TITULO, DESCRIPCION, ESTADO};
    }

}
