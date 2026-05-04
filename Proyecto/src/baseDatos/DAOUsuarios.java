/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.sql.*;
import java.util.ArrayList;
import aplicacion.*;
import javax.swing.JDialog;

/**
 *
 * @author alumnogreibd
 */
public class DAOUsuarios extends AbstractDAO {
    
    public DAOUsuarios (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public ArrayList<aplicacion.Usuarios> consultarUsuarios() {
        ArrayList<aplicacion.Usuarios> lista = new ArrayList<>();
        Connection con = this.getConexion(); 
        
        // Consultar Adoptantes
        String sql = "SELECT * FROM Adoptantes";
        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Adoptantes(
                    rs.getString("DNI"),
                    rs.getString("contrasena"),
                    rs.getString("nombre"),
                    rs.getString("apellido1"),
                    rs.getString("apellido2"),
                    rs.getString("correo"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("fechaNacimiento")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Adoptantes: " + e.getMessage());
        }
        
        // Consultar Voluntarios
        sql = "SELECT * FROM Voluntarios";
        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Voluntarios(
                    rs.getString("DNI"),
                    rs.getString("contrasena"),
                    rs.getString("nombre"),
                    rs.getString("apellido1"),
                    rs.getString("apellido2"),
                    rs.getString("correo"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("fechaNacimiento")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Voluntarios: " + e.getMessage());
        }
        
        // Consultar Empleados
        sql = "SELECT * FROM Empleados";
        try (PreparedStatement stmt = con.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Empleados(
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
                    rs.getBoolean("gerente")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Empleados: " + e.getMessage());
        }

        return lista;
    }
    
    //Método para no tener que tener un método por tipo de usuario
    private String obtenerTablaPorTipoUsuario(Usuarios us) {
        if (us instanceof Adoptantes) return "Adoptantes";
        if (us instanceof Voluntarios) return "Voluntarios";
        if (us instanceof Empleados) return "Empleados";
        return null;
    }


    public boolean CambiarContraseña(String contActual, String nueva, Usuarios us, JDialog Ventana) {
        Connection con = this.getConexion();
        String tabla = obtenerTablaPorTipoUsuario(us);
        if (tabla == null) return false;
        
        String sqlVerificar = "SELECT contrasena FROM "+ tabla + " WHERE DNI = ?";
        String sqlActualizar = "UPDATE "+ tabla + " SET contrasena = ? WHERE DNI = ?";

        try (PreparedStatement stmtVerificar = con.prepareStatement(sqlVerificar)) {
            stmtVerificar.setString(1, us.getDni());
            ResultSet rs = stmtVerificar.executeQuery();

            if (rs.next()) {
                String passBD = rs.getString("contrasena");
        
                if (passBD.equals(contActual)) {
                    try (PreparedStatement stmtActualizar = con.prepareStatement(sqlActualizar)) {
                        stmtActualizar.setString(1, nueva);
                        stmtActualizar.setString(2, us.getDni());
                        stmtActualizar.executeUpdate();
                        return true; 
                    }
                } else {
                    // Si no coincide, avisamos a la fachada
                    FachadaAplicacion.muestraError("La contraseña actual es incorrecta", Ventana);

                    return false;
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al cambiar contraseña: " + ex.getMessage());
        }
        return false;
    }

    /**
     * Carga un usuario por su DNI (para adoptantes, empleados, voluntarios)
     * @param dni
     * @return 
     */

        public Usuarios cargarUsuarioPorDNI(String dni) {
        Connection con = this.getConexion();
        
        // Buscar en Adoptantes
        String sql = "SELECT * FROM Adoptantes WHERE DNI = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Adoptantes(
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
        } catch (SQLException e) {
            System.out.println("Error al buscar en Adoptantes: " + e.getMessage());
        }
        
        // Buscar en Voluntarios
        sql = "SELECT * FROM Voluntarios WHERE DNI = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Voluntarios(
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
        } catch (SQLException e) {
            System.out.println("Error al buscar en Voluntarios: " + e.getMessage());
        }
        
        // Buscar en Empleados
        sql = "SELECT * FROM Empleados WHERE DNI = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Empleados(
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
                    rs.getBoolean("gerente")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar en Empleados: " + e.getMessage());
        }
        
        return null;
    }
        
    public void actualizarDatosUsuario(Usuarios u) {
        Connection con = this.getConexion();
        String tabla = obtenerTablaPorTipoUsuario(u);
        if(tabla == null) return;
        
        String sql = "UPDATE "+ tabla +" SET nombre=?, apellido1=?, apellido2=?, correo=?, direccion=?, telefono=? WHERE DNI=?";
    
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, u.getNombre());
            stmt.setString(2, u.getApellido1());
            stmt.setString(3, u.getApellido2());
            stmt.setString(4, u.getCorreo());
            stmt.setString(5, u.getDireccion());
            stmt.setString(6, u.getTelefono());
            stmt.setString(7, u.getDni());
        
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
        }
    }
    
    
    public void eliminarUsuario(String dni) {
        Connection con = this.getConexion();

        // Primero cargamos el usuario para saber qué tipo es
        Usuarios usuario = cargarUsuarioPorDNI(dni);

        if (usuario == null) {
            System.out.println("No se encontró ningún usuario con DNI: " + dni);
            return;
        }

        // Determinamos la tabla según el tipo de usuario
        String tabla = obtenerTablaPorTipoUsuario(usuario);
        if (tabla == null) return;

        String sql = "DELETE FROM " + tabla + " WHERE DNI = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Usuario eliminado correctamente de la tabla " + tabla);
            } else {
                System.out.println("No se pudo eliminar el usuario");
            }
            
        } catch (SQLException e) {
            System.out.println("Error SQL al eliminar de " + tabla + ": " + e.getMessage());
        }
    }
    
}

