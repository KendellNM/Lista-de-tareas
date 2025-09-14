package com.example.sqlite.dao;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;
import com.example.sqlite.config.BDHelper;
import com.example.sqlite.model.Tareas;

import java.util.ArrayList;
import java.util.List;

public class TareasDao {

    private BDHelper helper;
    private SQLiteDatabase database;
    public TareasDao(Context context){
        helper = new BDHelper(context);
    }
    private SQLiteDatabase getDatabase(){
        if(database == null){
            database = helper.getWritableDatabase();
        }
        return database;
    }
    private Tareas crearTareas(Cursor cursor){
        @SuppressLint("Range")
        Tareas tareas = new Tareas(
          cursor.getInt(cursor.getColumnIndex(BDHelper.Tareas._ID)),
                cursor.getString(cursor.getColumnIndex(BDHelper.Tareas.TITULO)),
                cursor.getString(cursor.getColumnIndex(BDHelper.Tareas.DESCRIPCION)),
                cursor.getInt(cursor.getColumnIndex(BDHelper.Tareas.ESTADO)) == 1
        );
        return tareas;
    }

    public List<Tareas> listarTareas(){
        Cursor cursor = getDatabase().query(BDHelper.Tareas.TABLE,BDHelper.Tareas.COLUMNAS, null, null, null, null, null);
        List<Tareas> lista = new ArrayList<Tareas>();
        try {
            while(cursor.moveToNext()){
                Tareas modelo = crearTareas(cursor);
                lista.add(modelo);
            }
        } finally {
            cursor.close();
        }
        return lista;
    }

    public long modificarTarea(Tareas tareas){

        ContentValues values = new ContentValues();
        values.put(BDHelper.Tareas.TITULO, tareas.getTitulo());
        values.put(BDHelper.Tareas.DESCRIPCION, tareas.getDescripcion());
        values.put(BDHelper.Tareas.ESTADO, tareas.getEstado() ? 1 : 0);
        if(tareas.get_Id() != null){
            return getDatabase().update(BDHelper.Tareas.TABLE, values,
                    "_id = ?", new String[]{tareas.get_Id().toString()});
        }
        return getDatabase().insert(BDHelper.Tareas.TABLE,null,values);
    }
    public boolean eliminarTarea(int id){
        return getDatabase().delete(BDHelper.Tareas.TABLE,"_id = ?", new String[]{Integer.toString(id)}) > 0;
    }
    public Tareas buscarTareaPorID(int id){
        Cursor cursor = getDatabase().query(BDHelper.Tareas.TABLE,
                BDHelper.Tareas.COLUMNAS, "_id = ?", new String[]{ Integer.toString(id)}, null, null, null);
        if(cursor.moveToNext()){
            Tareas model = crearTareas(cursor);
            cursor.close();
            return model;
        }
        return null;
    }
    // Métodos CRUD específicos según los requisitos
    public long insertTarea(Tareas tarea) {
        ContentValues values = new ContentValues();
        values.put(BDHelper.Tareas.TITULO, tarea.getTitulo());
        values.put(BDHelper.Tareas.DESCRIPCION, tarea.getDescripcion());
        values.put(BDHelper.Tareas.ESTADO, tarea.getEstado() ? 1 : 0);
        return getDatabase().insert(BDHelper.Tareas.TABLE, null, values);
    }

    public List<Tareas> getAllTareas() {
        return listarTareas();
    }

    public long updateTarea(Tareas tarea) {
        ContentValues values = new ContentValues();
        values.put(BDHelper.Tareas.TITULO, tarea.getTitulo());
        values.put(BDHelper.Tareas.DESCRIPCION, tarea.getDescripcion());
        values.put(BDHelper.Tareas.ESTADO, tarea.getEstado() ? 1 : 0);
        return getDatabase().update(BDHelper.Tareas.TABLE, values,
                "_id = ?", new String[]{tarea.get_Id().toString()});
    }

    public boolean deleteTarea(int id) {
        return eliminarTarea(id);
    }

    public void cerrarDB(){
        helper.close();
        database = null;
    }

}
