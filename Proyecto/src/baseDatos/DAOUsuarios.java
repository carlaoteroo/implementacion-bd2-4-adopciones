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

    public ArrayList<aplicacion.Usuario> consultarUsuarios() {
        
        ArrayList<aplicacion.Usuario> lista = new ArrayList<>();
        
        Connection con = this.getConexion(); 
        
        try (PreparedStatement stmc = con.prepareStatement("SELECT * FROM usuarios")) {
            ResultSet rs = stmc.executeQuery();
            while (rs.next()) {
                // Aquí extraes los datos: rs.getString("nombre"), etc.
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    boolean CambiarContraseña(String Cont, String nueva, Usuario us, JDialog Ventana) {
        //Confirmar contraseña actual  -->  implementar fallo de contraseña (Ventana de error y devolver false (fallo))
        //Cambiar contraseña
        
        return true;
    }

    /**
     * Carga un usuario por su DNI (para adoptantes, empleados, voluntarios)
     */
    public Usuario cargarUsuarioPorDni(String dni) {
        Connection con = this.getConexion();
        String sql = "SELECT * FROM Usuarios WHERE DNI = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Determinar el tipo de usuario por los discriminantes
                if (rs.getBoolean("es_adoptante")) {
                    return new Adoptante(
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
                } else if (rs.getBoolean("es_voluntario")) {
                    return new Voluntario(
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
                } else if (rs.getBoolean("es_empleado")) {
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
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar usuario por DNI: " + e.getMessage());
            getFachadaAplicacion().muestraError("Error al cargar usuario: " + e.getMessage(), null);
        }
        return null;
    }
    
}

