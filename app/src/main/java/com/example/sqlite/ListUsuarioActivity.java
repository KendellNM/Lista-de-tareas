package com.example.sqlite;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import com.example.sqlite.adapter.TareasAdapter;
import com.example.sqlite.dao.TareasDao;
import com.example.sqlite.model.Tareas;
import com.example.sqlite.util.Mensajes;

import java.util.List;

public class ListUsuarioActivity extends AppCompatActivity implements AdapterView.OnItemClickListener, DialogInterface.OnClickListener {

    private ListView lista1;
    private List<Tareas> listaList;
    private TareasAdapter adapter;
    private TareasDao tareasDAO;
    private int idposi;
    private AlertDialog alertDialog, alertconfirm;
    
    // Nuevos elementos del diseño
    private TextView txtTotalTareas, txtCompletadas, txtPendientes;
    private com.google.android.material.floatingactionbutton.FloatingActionButton fabAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_usuario_activity);
        
        try {
            // Configurar toolbar
            com.google.android.material.appbar.MaterialToolbar toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
            
            // Inicializar elementos del diseño
            txtTotalTareas = findViewById(R.id.txt_total_tareas);
            txtCompletadas = findViewById(R.id.txt_completadas);
            txtPendientes = findViewById(R.id.txt_pendientes);
            fabAgregar = findViewById(R.id.fab_agregar);
            
            // Configurar FAB
            fabAgregar.setOnClickListener(v -> {
                Intent intent = new Intent(this, TareasActivity.class);
                startActivity(intent);
            });
            
            alertDialog = Mensajes.crearAlertaDialog(this);
            alertconfirm = Mensajes.crearDialogConfirmacion(this);

            tareasDAO = new TareasDao(this);
            listaList = tareasDAO.listarTareas();
            adapter = new TareasAdapter(this, listaList);

            lista1 = (ListView) findViewById(R.id.lvUsuarios);
            lista1.setAdapter(adapter);

            // Remover el OnItemClickListener ya que ahora usamos botones específicos
            // lista1.setOnItemClickListener(this);
            
            // Actualizar estadísticas
            actualizarEstadisticas();
        } catch (Exception e) {
            android.widget.Toast.makeText(this, "Error al cargar: " + e.getMessage(), android.widget.Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_list_usuarios, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            finish();
            return true;
        }
        
        if (id == R.id.action_menu_guardar) {
            startActivity(new Intent(this, TareasActivity.class));
        }
        if(id==R.id.action_menu_salir1){
            finish();
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        int id = listaList.get(idposi).get_Id();
        switch (which){
            case 0:
                Intent intent = new Intent(this, TareasActivity.class);
                intent.putExtra("TAREA_ID",id);
                startActivity(intent);
                break;
            case 1:alertconfirm.show();
                break;
            case DialogInterface.BUTTON_POSITIVE:
                listaList.remove(idposi);
                tareasDAO.eliminarTarea(id);
                lista1.invalidateViews();
                break;
            case DialogInterface.BUTTON_NEGATIVE:
                alertconfirm.dismiss();break;
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        idposi = position;
        alertDialog.show();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Recargar datos cuando se regresa a la actividad
        listaList = tareasDAO.listarTareas();
        adapter = new TareasAdapter(this, listaList);
        lista1.setAdapter(adapter);
        actualizarEstadisticas();
    }
    
    private void actualizarEstadisticas() {
        if (listaList != null) {
            int total = listaList.size();
            int completadas = 0;
            
            for (Tareas tarea : listaList) {
                if (tarea.getEstado()) {
                    completadas++;
                }
            }
            
            int pendientes = total - completadas;
            
            txtTotalTareas.setText(String.valueOf(total));
            txtCompletadas.setText(String.valueOf(completadas));
            txtPendientes.setText(String.valueOf(pendientes));
        }
    }
    
}