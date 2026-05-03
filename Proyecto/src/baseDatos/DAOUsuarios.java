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
    
        try (PreparedStatement stmc = con.prepareStatement("SELECT * FROM usuarios")) {
            ResultSet rs = stmc.executeQuery();
            while (rs.next()) {
                String d = rs.getString("DNI");
                String clave = rs.getString("contrasena");
                String nom = rs.getString("nombre");
                String ap1 = rs.getString("apellido1");
                String ap2 = rs.getString("apellido2");
                String mail = rs.getString("correo");
                String dir = rs.getString("direccion");
                String telf = rs.getString("telefono");
                String fec = rs.getString("fechaNacimiento");

                if (rs.getBoolean("es_adoptante")) {
                    lista.add(new Adoptantes(d, clave, nom, ap1, ap2, mail, dir, telf, fec));
                } else if (rs.getBoolean("es_voluntario")) {
                    lista.add(new Voluntarios(d, clave, nom, ap1, ap2, mail, dir, telf, fec));
                } else if (rs.getBoolean("es_empleado")) {
                    lista.add(new Empleados(d, clave, nom, ap1, ap2, mail, dir, telf, fec, rs.getInt("sueldo"), rs.getBoolean("gerente")));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    public boolean CambiarContraseña(String contActual, String nueva, Usuarios us, JDialog Ventana) {
        Connection con = this.getConexion();
        // Verificamos que la contraseña actual coincida en la BD
        String sqlVerificar = "SELECT contrasena FROM usuarios WHERE DNI = ?";
        String sqlActualizar = "UPDATE usuarios SET contrasena = ? WHERE DNI = ?";

        try (PreparedStatement stmtVerificar = con.prepareStatement(sqlVerificar)) {
            stmtVerificar.setString(1, us.getDni());
            ResultSet rs = stmtVerificar.executeQuery();

            if (rs.next()) {
                String passBD = rs.getString("contrasena");
            
                if (passBD.equals(contActual)) {
                    // Si coincide, actualizamos
                    try (PreparedStatement stmtActualizar = con.prepareStatement(sqlActualizar)) {
                        stmtActualizar.setString(1, nueva);
                        stmtActualizar.executeUpdate();
                        return true; // Éxito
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
        String sql = "SELECT * FROM usuarios WHERE DNI = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Sacamos los datos comunes
                String d = rs.getString("DNI");
                String clave = rs.getString("contrasena");
                String nom = rs.getString("nombre");
                String ap1 = rs.getString("apellido1");
                String ap2 = rs.getString("apellido2");
                String mail = rs.getString("correo");
                String dir = rs.getString("direccion");
                String telf = rs.getString("telefono");
                String fec = rs.getString("fechaNacimiento");

                // Comprobamos qué tipo de usuario es para usar su constructor específico
                if (rs.getBoolean("es_adoptante")) {
                    return new Adoptantes(d, clave, nom, ap1, ap2, mail, dir, telf, fec);
                } else if (rs.getBoolean("es_voluntario")) {
                    return new Voluntarios(d, clave, nom, ap1, ap2, mail, dir, telf, fec);
                } else if (rs.getBoolean("es_empleado")) {
                    int sueldo = rs.getInt("sueldo");
                    boolean gerente = rs.getBoolean("gerente");
                    return new Empleados(d, clave, nom, ap1, ap2, mail, dir, telf, fec, sueldo, gerente);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar usuario: " + e.getMessage());
        }
        return null;
    }
    
    public void actualizarDatosUsuario(Usuarios u) {
        Connection con = this.getConexion();
        String sql = "UPDATE usuarios SET nombre=?, apellido1=?, apellido2=?, correo=?, direccion=?, telefono=? WHERE DNI=?";
    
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
        String sql = "DELETE FROM usuarios WHERE DNI = ?"; // O la tabla que corresponda
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, dni);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
    }
}

