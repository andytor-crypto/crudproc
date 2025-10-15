package Crud;

import java.lang.reflect.Field;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class Helper {
     public static <T> TableModel listToTableModel(List<T> list) {
        if (list == null || list.isEmpty()) {
            return new DefaultTableModel();
        }

        // Tomamos la clase del primer elemento
        Class<?> clazz = list.get(0).getClass();

        // Obtenemos los campos declarados
        Field[] fields = clazz.getDeclaredFields();

        // Nombres de columnas
        String[] columnNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            columnNames[i] = fields[i].getName();
        }

        // Datos de las filas
        Object[][] data = new Object[list.size()][fields.length];
        try {
            for (int i = 0; i < list.size(); i++) {
                T obj = list.get(i);
                for (int j = 0; j < fields.length; j++) {
                    fields[j].setAccessible(true);
                    data[i][j] = fields[j].get(obj);
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        return new DefaultTableModel(data, columnNames);
    }
}
