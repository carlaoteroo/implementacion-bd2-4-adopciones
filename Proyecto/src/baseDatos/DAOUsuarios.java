/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;
import aplicacion.*;
import java.sql.*;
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

    boolean CambiarContraseña(String Cont, String nueva, Usuario us, JDialog Ventana) {
        //Confirmar contraseña actual  -->  implementar fallo de contraseña (Ventana de error y devolver false (fallo))
        //Cambiar contraseña
        
        return true;
    }
    
    
}
