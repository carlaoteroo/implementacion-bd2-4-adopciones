/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.Turnos;
import java.sql.*;
import java.util.List;
import javax.swing.JDialog;

/**
 *
 * @author alumnogreibd
 */
public class DAOVoluntarios extends AbstractDAO{
    
    public DAOVoluntarios(Connection conexion, FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public void asignarTurno(String dniVoluntario, String fecha, String hora, String actividad, JDialog Ventana) {
        Connection con = this.getConexion();
        // Usamos CAST(? AS DATE) para que sea la base de datos la que gestione el formato
        String sql = "INSERT INTO Turnos (voluntario, fecha, hora, actividad) VALUES (?, CAST(? AS DATE), CAST(? AS TIME), ?)";
        
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dniVoluntario);
            stm.setString(2, fecha);  // Asegúrate de enviar "2024-05-01"
            stm.setString(3, hora);   // Asegúrate de enviar "10:00:00"
            stm.setString(4, actividad);
            stm.executeUpdate();
        } catch (SQLException e) {
            System.err.println("ERROR SQL en T29: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al asignar turno: " + e.getMessage(), Ventana);
        }
    }

    public void eliminarTurno(String dniVoluntario, String fecha, String hora, JDialog Ventana) {
        Connection con = this.getConexion();
        String sql = "DELETE FROM Turnos WHERE voluntario = ? AND fecha = CAST(? AS DATE) AND hora = CAST(? AS TIME)";
        
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dniVoluntario);
            stm.setString(2, fecha);
            stm.setString(3, hora);
            stm.executeUpdate();
        } catch (SQLException e) {
            System.err.println("ERROR SQL en T30: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al eliminar turno: " + e.getMessage(), Ventana);
        }
    }

    void editarTurno(Turnos org,String Voluntario, String fecha, String hora, String Actividad, JDialog Ventana) {
        Connection con = this.getConexion();
        String sql = "";
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, Voluntario);
            stm.setString(2, fecha);  
            stm.setString(3, hora);   
            stm.setString(4, Actividad);
        } catch (SQLException e) {
            System.err.println("ERROR SQL en T29: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al editar turno: " + e.getMessage(), Ventana);
        }
    }

    List<Turnos> listarTurnos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
