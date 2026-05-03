/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import java.sql.*;
import aplicacion.Voluntarios;
import javax.swing.JDialog;
/**
 *
 * @author alumnogreibd
 */
public class DAOTurnos extends AbstractDAO{
    public DAOTurnos(Connection conexion, aplicacion.FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public java.util.List<String[]> obtenerTurnos() {
        java.util.List<String[]> lista = new java.util.ArrayList<>();
        Connection con = this.getConexion();
        String sql = "SELECT voluntario, fecha, hora, actividad FROM Turnos ORDER BY fecha, hora ASC";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
                    rs.getString("voluntario"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("actividad")
                    });
                }
        } catch (SQLException e) {
            System.err.println("Error al obtener turnos: " + e.getMessage());
        }
        return lista;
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
    
    public void editarTurno(String[] turno, String fecha, String hora, String actividad, JDialog Ventana) {
        Connection con = this.getConexion();
        Boolean a = false;
        String sql = "SELECT voluntario FROM Turnos WHERE voluntario = ? AND fecha = ? AND hora = ?";
        try (PreparedStatement stm = con.prepareStatement(sql)) {           
            stm.setString(1, turno[0]);
            stm.setString(2, turno[1]); 
            stm.setString(3, turno[2]);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                a = true;
            }             
        } catch (SQLException e) {
            System.err.println("Error al obtener turnos: " + e.getMessage());
        } 
        if(!a){
            FachadaAplicacion.muestraError("No hay ningun turno  editable.", Ventana);
            return;
        }
        sql = "UPDATE Turnos SET fecha = ?, hora = ?, actividad = ? WHERE voluntario = ? AND fecha = ? AND hora = ?";
        try (PreparedStatement stm2 = con.prepareStatement(sql)) {
            stm2.setString(1, fecha);
            stm2.setString(2, hora); 
            stm2.setString(3, actividad);
        
            stm2.setString(4, turno[0]);
            stm2.setString(5, turno[1]); 
            stm2.setString(6, turno[2]);
            int filas = stm2.executeUpdate();
            if(filas > 0){
                
            } else {
                FachadaAplicacion.muestraError("No existe el turno selecionado para la actualizacion.", Ventana);
                return;
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener turnos: " + e.getMessage());
        }
    }
}
