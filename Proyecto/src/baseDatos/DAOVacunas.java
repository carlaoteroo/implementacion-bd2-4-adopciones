/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.Vacunas;
import java.sql.Connection;
import java.util.List;
import javax.swing.JDialog;

/**
 *
 * @author alumnogreibd
 */
public class DAOVacunas extends AbstractDAO {
    
    public DAOVacunas (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public void CrearVacuna(String nombre, String Comp, String Dosis_n, String Dosis_a, JDialog Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean Editar_Vacuna(Vacunas vacuna, String Comp, String Dnec, String Dalm, JDialog Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void EliminarVacuna(Vacunas vacuna, JDialog Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Vacunas> BuscarVacunas(String Vacunas, JDialog Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void RegistrarVacunacion(String vacuna, String mascota, String dosis, JDialog Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
}
