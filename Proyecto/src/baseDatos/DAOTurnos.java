/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.sql.*;
import aplicacion.Voluntarios;
/**
 *
 * @author alumnogreibd
 */
public class DAOTurnos extends AbstractDAO{
    public DAOTurnos(Connection conexion, aplicacion.FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public void asignarVoluntarioTurno(Voluntarios v, String fecha, float hora) {
        Connection con = this.getConexion();
        String sql = "UPDATE turnos SET dni_voluntario = ? WHERE fecha = ? AND hora = ?";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, v.getDni());
            stmt.setString(2, fecha);
            stmt.setFloat(3, hora);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
