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
    
    public aplicacion.Usuarios autenticarUsuario(String dni, String clave, aplicacion.TipoUsuario rol) {
        Connection con = this.getConexion();
        String sql = "";

        switch(rol) {
            case Empleado:
            case Gerente:
                sql = "SELECT DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, sueldo, contrasena, gerente FROM Empleados WHERE DNI = ? AND contrasena = ?";
                break;
            case Adoptante:
                sql = "SELECT DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena FROM Adoptantes WHERE DNI = ? AND contrasena = ?";
                break;
            case Voluntario:
                sql = "SELECT DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena FROM Voluntarios WHERE DNI = ? AND contrasena = ?";
                break;
            default:
                return null;
        }

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, dni);
            stm.setString(2, clave);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    switch(rol) {
                        case Empleado:
                        case Gerente:
                            boolean esGerente = rs.getBoolean("gerente");
                            return new aplicacion.Empleados(
                                rs.getString("DNI"),
                                rs.getString("contrasena"),
                                rs.getString("nombre"),
                                rs.getString("apellido1"),
                                rs.getString("apellido2"),
                                rs.getString("correo"),
                                rs.getString("direccion"),
                                rs.getString("telefono"),
                                rs.getString("fechaNacimiento"),
                                rs.getInt("sueldo"),
                                esGerente
                            );
                        case Adoptante:
                            return new aplicacion.Adoptantes(
                                rs.getString("DNI"),
                                rs.getString("contrasena"),
                                rs.getString("nombre"),
                                rs.getString("apellido1"),
                                rs.getString("apellido2"),
                                rs.getString("correo"),
                                rs.getString("direccion"),
                                rs.getString("telefono"),
                                rs.getString("fechaNacimiento")
                            );
                        case Voluntario:
                            return new aplicacion.Voluntarios(
                                rs.getString("DNI"),
                                rs.getString("contrasena"),
                                rs.getString("nombre"),
                                rs.getString("apellido1"),
                                rs.getString("apellido2"),
                                rs.getString("correo"),
                                rs.getString("direccion"),
                                rs.getString("telefono"),
                                rs.getString("fechaNacimiento")
                            );
                    }
                }
            }
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
        return null;
    }
    
    public void actualizarDatosEmpleado(aplicacion.Empleados e) {
        Connection con = this.getConexion();
    
        // Actualizamos los datos generales en la tabla usuarios (Nombre, apellidos, correo, dirección, teléfono)
        String sqlGeneral = "UPDATE usuarios SET nombre=?, apellido1=?, apellido2=?, correo=?, direccion=?, telefono=? WHERE DNI=?";
    
        // Actualizamos los datos específicos en la tabla Empleados (Sueldo y si es gerente)
        String sqlEspecifico = "UPDATE Empleados SET sueldo=?, gerente=? WHERE DNI=?";

        try {
            // Desactivamos el autoCommit para que ambas actualizaciones sean una sola transacción
            con.setAutoCommit(false);

            // Ejecutamos la actualización general
            try (PreparedStatement stmtGen = con.prepareStatement(sqlGeneral)) {
                stmtGen.setString(1, e.getNombre());
                stmtGen.setString(2, e.getApellido1());
                stmtGen.setString(3, e.getApellido2());
                stmtGen.setString(4, e.getCorreo());
                stmtGen.setString(5, e.getDireccion());
                stmtGen.setString(6, e.getTelefono());
                stmtGen.setString(7, e.getDni());
                stmtGen.executeUpdate();
            }

            // Ejecutamos la actualización específica de empleado
            try (PreparedStatement stmtEsp = con.prepareStatement(sqlEspecifico)) {
                stmtEsp.setInt(1, e.getSueldo());
                stmtEsp.setBoolean(2, e.isGerente());
                stmtEsp.setString(3, e.getDni());
                stmtEsp.executeUpdate();
            }

            // Si todo ha ido bien, guardamos los cambios
            con.commit();
            System.out.println("Empleado actualizado correctamente en ambas tablas.");

        } catch (SQLException ex) {
            // Si algo falla, deshacemos los cambios para no dejar datos inconsistentes
            try {
                if (con != null) con.rollback();
            } catch (SQLException rollbackEx) {
                System.err.println("Error al hacer rollback: " + rollbackEx.getMessage());
            }
            System.err.println("Error al actualizar empleado: " + ex.getMessage());
        } finally {
            // Volvemos a activar el autoCommit
            try {
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println("Error al restaurar autoCommit: " + ex.getMessage());
            }
        }
    }
}
