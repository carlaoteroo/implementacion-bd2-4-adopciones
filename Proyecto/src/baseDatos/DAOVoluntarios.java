/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import java.sql.*;

/**
 *
 * @author alumnogreibd
 */
public class DAOVoluntarios extends AbstractDAO{
    
    public DAOVoluntarios(Connection conexion, FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public void asignarTurno(String dniVoluntario, String fecha, String hora, String actividad) {
        Connection con = this.getConexion();
        String sql = "INSERT INTO Turnos (voluntario, fecha, hora, actividad) VALUES (?, CAST(? AS DATE), CAST(? AS TIME), ?)";
    
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dniVoluntario);
            stm.setString(2, fecha);  // Formato "yyyy-MM-dd"
            stm.setString(3, hora);   // Formato "HH:mm:ss"
            stm.setString(4, actividad);
            stm.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error en DAOVoluntarios.asignarTurno: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al asignar turno: " + e.getMessage(), null);
        }
    }

    public void eliminarTurno(String dniVoluntario, String fecha, String hora) {
        Connection con = this.getConexion();
        String sql = "DELETE FROM Turnos WHERE voluntario = ? AND fecha = CAST(? AS DATE) AND hora = CAST(? AS TIME)";
        
        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dniVoluntario);
            stm.setString(2, fecha);
            stm.setString(3, hora);
            stm.executeUpdate();
        } catch (SQLException e) {
            System.err.println("ERROR SQL en T30: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al eliminar turno: " + e.getMessage(), null);
        }
    }
    
    public java.util.List<String[]> obtenerTurnosVoluntario(String dni) {
        java.util.List<String[]> lista = new java.util.ArrayList<>();
        Connection con = this.getConexion();
        String sql = "SELECT fecha, hora, actividad FROM Turnos WHERE voluntario = ? ORDER BY fecha, hora ASC";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dni);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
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
}
