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
                // Aquí extraes los datos: rs.getString("nombre"), etc.
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    boolean CambiarContraseña(String Cont, String nueva, Usuarios us, JDialog Ventana) {
        //Confirmar contraseña actual  -->  implementar fallo de contraseña (Ventana de error y devolver false (fallo))
        //Cambiar contraseña
        
        return true;
    }

    /**
     * Carga un usuario por su DNI (para adoptantes, empleados, voluntarios)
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
    
}

