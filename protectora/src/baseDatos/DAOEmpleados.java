/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.sql.*;

/**
 *
 * @author alumnogreibd
 */
public class DAOEmpleados extends AbstractDAO {
    public boolean comprobarAutenticacion(String dni, String clave) {
        Connection con = this.getConexion();
        PreparedStatement stm = null;
        ResultSet rs = null;
        boolean resultado = false;

        try {
            // SQL seguro usando PreparedStatement para evitar inyección SQL
            stm = con.prepareStatement("SELECT dni FROM Empleados WHERE dni = ? AND contrasena = ?");
            stm.setString(1, dni);
            stm.setString(2, clave);
            
            rs = stm.executeQuery();
            if (rs.next()) {
                resultado = true; // Si hay resultado, el DNI y clave coinciden
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (stm != null) stm.close(); } catch (SQLException e) {}
        }
        return resultado;
    }
    
    public DAOEmpleados (java.sql.Connection conexion, aplicacion.FachadaAplicacion fa){
        this.setConexion(conexion);
        this.setFachadaAplicacion(fa);
    }
}
