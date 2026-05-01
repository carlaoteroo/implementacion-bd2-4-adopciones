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
    
    
}

