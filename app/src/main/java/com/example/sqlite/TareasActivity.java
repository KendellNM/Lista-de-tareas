package com.example.sqlite;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

import com.example.sqlite.dao.TareasDao;
import com.example.sqlite.model.Tareas;
import com.example.sqlite.util.Mensajes;

public class TareasActivity extends AppCompatActivity {

    private EditText edtNombre, edtUser;
    private CheckBox chkEstado;
    private Button btnGuardar, btnCancelar;
    private MaterialToolbar toolbar;
    private TareasDao tareasDAO;
    private Tareas tareas;
    private int iduser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuario);
        tareasDAO = new TareasDao(this);

        // Configurar toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        edtNombre = (EditText) findViewById(R.id.txtNombre);
        edtUser = (EditText) findViewById(R.id.txtUser);
        chkEstado = (CheckBox) findViewById(R.id.txtClave);
        btnGuardar = (Button) findViewById(R.id.btn_guardar);
        btnCancelar = (Button) findViewById(R.id.btn_cancelar);

        iduser = getIntent().getIntExtra("TAREA_ID",0);
        if(iduser > 0){
            Tareas model = tareasDAO.buscarTareaPorID(iduser);
            edtNombre.setText(model.getTitulo());
            edtUser.setText(model.getDescripcion());
            chkEstado.setChecked(model.getEstado() != null ? model.getEstado() : false);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Actualizar Tarea");
            }
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Nueva Tarea");
            }
        }
        
        // Configurar listeners de los botones
        configurarBotones();
    }
    @Override
    protected void onDestroy() {
        tareasDAO.cerrarDB();
        super.onDestroy();
    }
    
    private void configurarBotones() {
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrar();
            }
        });
        
        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    private void registrar(){
        boolean validar = true;
        String titulo = edtNombre.getText().toString().trim();
        String descripcion = edtUser.getText().toString().trim();
        boolean estado = chkEstado.isChecked();
        
        if(titulo.isEmpty()){
            validar = false;
            edtNombre.setError("El título es obligatorio");
        }
        if(descripcion.isEmpty()){
            validar = false;
            edtUser.setError("La descripción es obligatoria");
        }
        
        if(validar){
            tareas = new Tareas();
            tareas.setTitulo(titulo);
            tareas.setDescripcion(descripcion);
            tareas.setEstado(estado);
            
            if(iduser > 0){
                tareas.set_Id(iduser);
            }
            
            long resultado = tareasDAO.modificarTarea(tareas);
            if(resultado != -1){
                if(iduser > 0) {
                    Mensajes.Msg(this, "Tarea actualizada correctamente");
                }else{
                    Mensajes.Msg(this, "Tarea guardada correctamente");
                }
                finish();
            }else{
                Mensajes.Msg(this, "Error al guardar la tarea");
            }
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_usuario, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_menu_guardar) {
            this.registrar();
        } else if (id == R.id.action_menu_salir1) {
            finish();
        } else if (id == android.R.id.home) {
            finish();
        }

        return super.onOptionsItemSelected(item);
    }


}