package com.example.sqlite.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.example.sqlite.R;

/**
 * Helper class para usar iconos con estilo Fluent UI
 * Implementación usando iconos vectoriales personalizados con diseño moderno
 */
public class FluentIconHelper {
    
    /**
     * Obtiene un icono con estilo Fluent UI como Drawable
     * @param context Contexto de la aplicación
     * @param iconName Nombre del icono
     * @return Drawable del icono
     */
    public static Drawable getFluentIcon(Context context, String iconName) {
        try {
            // Mapear nombres de iconos a recursos drawable
            int resourceId = getIconResourceId(iconName);
            if (resourceId != 0) {
                return ContextCompat.getDrawable(context, resourceId);
            } else {
                return ContextCompat.getDrawable(context, android.R.drawable.ic_menu_add);
            }
        } catch (Exception e) {
            // Si hay error, usar icono por defecto
            return ContextCompat.getDrawable(context, android.R.drawable.ic_menu_add);
        }
    }
    
    /**
     * Mapea nombres de iconos a recursos drawable
     */
    private static int getIconResourceId(String iconName) {
        switch (iconName) {
            case TaskIcons.ADD:
                return R.drawable.ic_add_24;
            case TaskIcons.EDIT:
                return R.drawable.ic_edit_24;
            case TaskIcons.DELETE:
                return R.drawable.ic_delete_24;
            case TaskIcons.SAVE:
                return R.drawable.ic_save_24;
            case TaskIcons.CHECK_CIRCLE:
                return R.drawable.ic_check_circle_24;
            case TaskIcons.TASK:
                return R.drawable.ic_task_24;
            case TaskIcons.ARROW_BACK:
                return R.drawable.ic_arrow_back_24;
            case TaskIcons.TITLE:
                return R.drawable.ic_title_24;
            case TaskIcons.DESCRIPTION:
                return R.drawable.ic_description_24;
            case TaskIcons.COMPLETE:
                return R.drawable.ic_check_circle_24;
            default:
                return 0;
        }
    }
    
    /**
     * Iconos específicos para la aplicación de tareas
     * Nombres consistentes con el estilo Fluent UI
     */
    public static class TaskIcons {
        public static final String ADD = "ic_fluent_add_24_regular";
        public static final String EDIT = "ic_fluent_edit_24_regular";
        public static final String DELETE = "ic_fluent_delete_24_regular";
        public static final String SAVE = "ic_fluent_save_24_regular";
        public static final String CHECK_CIRCLE = "ic_fluent_checkmark_circle_24_regular";
        public static final String TASK = "ic_fluent_task_list_24_regular";
        public static final String ARROW_BACK = "ic_fluent_arrow_left_24_regular";
        public static final String TITLE = "ic_fluent_text_24_regular";
        public static final String DESCRIPTION = "ic_fluent_document_24_regular";
        public static final String COMPLETE = "ic_fluent_checkmark_24_regular";
    }
}
