/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import aplicacion.*;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author alumnogreibd
 */
public class ModeloTablaPrincipalEmpleados extends AbstractTableModel{
    
    private java.util.List<Mascotas> mascotas;
    
    public ModeloTablaPrincipalEmpleados(){
        this.mascotas=new java.util.ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return mascotas.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "ID"; break;
            case 1: nombre= "nombre"; break;
            case 2: nombre= "raza"; break;
            case 3: nombre= "tipo"; break;
            case 4: nombre= "fechaNac"; break;
            case 5: nombre= "cuidado"; break;
            case 6: nombre= "historial medico"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase= java.lang.Integer.class; break;
            case 1: clase= java.lang.String.class; break;
            case 2: clase= java.lang.String.class; break;
            case 3: clase= java.lang.String.class; break;
            case 4: clase= java.lang.String.class; break;
            case 5: clase= java.lang.String.class; break;
            case 6: clase= java.lang.String.class; break;
        }
        return clase;
    }
    
    @Override
    public boolean isCellEditable(int row, int col){
        return false;
    }
    
    @Override
    public Object getValueAt(int row, int col){
        Object resultado=null;

        switch (col){
            case 0: resultado= mascotas.get(row).getID(); break;
            case 1: resultado= mascotas.get(row).getNombre(); break;
            case 2: resultado= mascotas.get(row).getRaza(); break;
            case 3: resultado= mascotas.get(row).getTipo();break;
            case 4: resultado= mascotas.get(row).getFechaNac(); break;
            case 5: resultado= mascotas.get(row).getCuidado(); break;
            case 6: resultado= mascotas.get(row).getHistorialMedico();break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Mascotas> mascotas){
        this.mascotas=mascotas;
        fireTableDataChanged();
    }

    public Mascotas obtenerMascota(int i){
        return this.mascotas.get(i);
    }
}
