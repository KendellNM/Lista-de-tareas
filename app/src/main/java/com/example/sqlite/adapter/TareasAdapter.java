package com.example.sqlite.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.sqlite.R;
import com.example.sqlite.model.Tareas;
import com.example.sqlite.util.FluentIconHelper;

import java.util.List;

public class TareasAdapter extends BaseAdapter {

    private Context context;
    private List<Tareas> lista;

    public TareasAdapter(Context context, List<Tareas> model) {
        this.context = context;
        this.lista = model;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Tareas tareas = lista.get(position);
        if(convertView == null){
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.usuarios, null);
        }
        
        // Obtener referencias a los elementos
        TextView txtTitulo = (TextView) convertView.findViewById(R.id.usuario_lista_nombre);
        TextView txtDescripcion = (TextView) convertView.findViewById(R.id.txt_descripcion);
        TextView txtEstado = (TextView) convertView.findViewById(R.id.txt_estado);
        ImageView iconEstado = (ImageView) convertView.findViewById(R.id.icon_estado);
        ImageButton btnEditar = (ImageButton) convertView.findViewById(R.id.btn_editar);
        ImageButton btnEliminar = (ImageButton) convertView.findViewById(R.id.btn_eliminar);
        
        // Configurar el contenido
        txtTitulo.setText(tareas.getTitulo());
        txtDescripcion.setText(tareas.getDescripcion());
        
        // Configurar estado usando iconos de Fluent UI
        if (tareas.getEstado()) {
            txtEstado.setText("Completada");
            txtEstado.setTextColor(context.getResources().getColor(R.color.accent_color));
            iconEstado.setImageDrawable(FluentIconHelper.getFluentIcon(context, FluentIconHelper.TaskIcons.CHECK_CIRCLE));
            iconEstado.setColorFilter(context.getResources().getColor(R.color.accent_color));
            
            // Tachar el texto si está completada
            txtTitulo.setPaintFlags(txtTitulo.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
            txtTitulo.setAlpha(0.6f);
        } else {
            txtEstado.setText("Pendiente");
            txtEstado.setTextColor(context.getResources().getColor(R.color.text_secondary));
            iconEstado.setImageDrawable(FluentIconHelper.getFluentIcon(context, FluentIconHelper.TaskIcons.TASK));
            iconEstado.setColorFilter(context.getResources().getColor(R.color.primary_color));
            
            // Quitar tachado si no está completada
            txtTitulo.setPaintFlags(txtTitulo.getPaintFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
            txtTitulo.setAlpha(1.0f);
        }
        
        // Configurar listeners de los botones
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, com.example.sqlite.TareasActivity.class);
                intent.putExtra("TAREA_ID", tareas.get_Id());
                context.startActivity(intent);
            }
        });
        
        // Listener para cambiar estado al hacer clic en el estado
        txtEstado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Cambiar el estado de la tarea
                boolean nuevoEstado = !tareas.getEstado();
                tareas.setEstado(nuevoEstado);
                
                // Actualizar en la base de datos
                com.example.sqlite.dao.TareasDao tareasDao = new com.example.sqlite.dao.TareasDao(context);
                tareasDao.modificarTarea(tareas);
                
                // Actualizar la vista
                notifyDataSetChanged();
                
                String mensaje = nuevoEstado ? "Tarea completada" : "Tarea marcada como pendiente";
                Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show();
            }
        });
        
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mostrar diálogo de confirmación
                new android.app.AlertDialog.Builder(context)
                    .setTitle("Eliminar Tarea")
                    .setMessage("¿Estás seguro de que quieres eliminar esta tarea?")
                    .setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Eliminar la tarea
                            com.example.sqlite.dao.TareasDao tareasDao = new com.example.sqlite.dao.TareasDao(context);
                            tareasDao.eliminarTarea(tareas.get_Id());
                            
                            // Remover de la lista y actualizar
                            lista.remove(position);
                            notifyDataSetChanged();
                            
                            Toast.makeText(context, "Tarea eliminada", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
            }
        });

        return convertView;
    }
}
