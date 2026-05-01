/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package baseDatos;

import aplicacion.*;
import java.awt.Frame;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import aplicacion.Adoptante;
import aplicacion.Voluntario;
import aplicacion.Empleados;



/**
 *
 * @author basesdatos
 */
public class FachadaBaseDatos {
    private java.sql.Connection conexion;

    private DAOUsuarios daoUsuarios; // 1. Declarar el DAO
    private DAONuevoUsuario daoNuevoUsuario; // 1. Declarar el DAO
    private javax.swing.JDialog  Ventana;
    
    public FachadaBaseDatos (aplicacion.FachadaAplicacion fa, javax.swing.JDialog  Ventana){
        
        this.Ventana = Ventana;
        Properties configuracion = new Properties();
        FileInputStream arqConfiguracion;

        try {
            arqConfiguracion = new FileInputStream("baseDatos.properties");
            configuracion.load(arqConfiguracion);
            arqConfiguracion.close();

            Properties usuario = new Properties();
     

            String gestor = configuracion.getProperty("gestor");

            usuario.setProperty("user", configuracion.getProperty("usuario"));
            usuario.setProperty("password", configuracion.getProperty("clave"));
            
            System.out.println("jdbc:"+gestor+"://"+
                    configuracion.getProperty("servidor")+":"+
                    configuracion.getProperty("puerto")+"/"+
                    configuracion.getProperty("baseDatos"));
            
            System.out.println(usuario);
            
            this.conexion=java.sql.DriverManager.getConnection("jdbc:"+gestor+"://"+
                    configuracion.getProperty("servidor")+":"+
                    configuracion.getProperty("puerto")+"/"+
                    configuracion.getProperty("baseDatos"),
                    usuario);
            
            // 2. INICIALIZACIÓN: Creas el DAO y le pasas la conexión
            this.daoUsuarios = new DAOUsuarios(conexion, fa);
            this.daoNuevoUsuario = new DAONuevoUsuario(conexion, fa);

        } catch (FileNotFoundException f){
            System.out.println(f.getMessage());
            fa.muestraError(f.getMessage(),Ventana);
        } catch (IOException i){
            System.out.println(i.getMessage());
            fa.muestraError(i.getMessage(),Ventana);
        } 
        catch (java.sql.SQLException e){
            System.out.println(e.getMessage());
            fa.muestraError(e.getMessage(),Ventana);
            System.out.println("ERROR");
            System.out.flush();
        }
    }
    
    // 3. Método para que el resto de la App pueda usar el DAO
    public java.util.List<aplicacion.Usuario> consultarUsuarios() {
        return daoUsuarios.consultarUsuarios();
    }
    public void InsertarEmpleado(Empleados e){
        daoNuevoUsuario.InsertarEmpleado(e);
    }
    public void InsertarVoluntario(Voluntario v){
        daoNuevoUsuario.InsertarVoluntario(v);
    }
    public void InsertarAdoptante(Adoptante a){
        daoNuevoUsuario.InsertarAdoptante(a);
    }

    

    public boolean CambiarContraseña(String Cont, String nueva, Usuario us, javax.swing.JDialog  Ventana) {
        return daoUsuarios.CambiarContraseña(Cont, nueva, us,  Ventana);
    }
}
