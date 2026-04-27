/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.table.AbstractTableModel;
import aplicacion.*;
/**
 *
 * @author alumnogreibd
 */
public class ModeloTablaVacunas extends AbstractTableModel{
    private java.util.List<Vacunas> vacunas;
    
    public ModeloTablaVacunas(){
        this.vacunas=new java.util.ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return vacunas.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "nombre"; break;
            case 1: nombre= "composicion"; break;
            case 2: nombre= "dosis necesarias"; break;
            case 3: nombre= "dosis almacenadas"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase= java.lang.String.class; break;
            case 1: clase= java.lang.String.class; break;
            case 2: clase= java.lang.Integer.class; break;
            case 3: clase= java.lang.Integer.class; break;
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
            case 0: resultado= vacunas.get(row).getNombre(); break;
            case 1: resultado= vacunas.get(row).getComposicion(); break;
            case 2: resultado= vacunas.get(row).getDosisNecesarias(); break;
            case 3: resultado= vacunas.get(row).getDosisAlmacenadas();break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Vacunas> vacunas){
        this.vacunas=vacunas;
        fireTableDataChanged();
    }

    public Vacunas obtenerVacuna(int i){
        return this.vacunas.get(i);
    }
}
