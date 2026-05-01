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
import java.util.List;



/**
 *
 * @author basesdatos
 */
public class FachadaBaseDatos {
    private java.sql.Connection conexion;
    private aplicacion.FachadaAplicacion fa;
    private DAOUsuarios daoUsuarios; // 1. Declarar el DAO
    private DAONuevoUsuario daoNuevoUsuario; // 1. Declarar el DAO
    private javax.swing.JDialog  Ventana;
    private DAOEmpleados daoEmpleados;
    private DAOMascotas daoMascotas;
    private DAOSolicitudes daoSolicitudes;
    private DAODonaciones daoDonaciones;
    
    public FachadaBaseDatos (aplicacion.FachadaAplicacion fa, javax.swing.JDialog  Ventana){
        
        this.Ventana = Ventana;
        this.fa = fa;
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
            
            // Inicializa vuestros DAOs
            this.daoEmpleados = new DAOEmpleados(conexion, fa);
            this.daoMascotas = new DAOMascotas(conexion, fa);
            this.daoUsuarios = new DAOUsuarios(conexion, fa);
            this.daoNuevoUsuario = new DAONuevoUsuario(conexion, fa);
            this.daoSolicitudes = new DAOSolicitudes(conexion, fa);
            this.daoDonaciones = new DAODonaciones(conexion, fa);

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

    // Método para validar el login
    public boolean validarUsuario(String idUsuario, String clave) {
        return daoEmpleados.comprobarAutenticacion(idUsuario, clave);
    }

    public boolean CambiarContraseña(String Cont, String nueva, Usuario us, javax.swing.JDialog  Ventana) {
        return daoUsuarios.CambiarContraseña(Cont, nueva, us,  Ventana);
    }
    

    // Métodos T3 (solicitar adopción)
    public void insertarSolicitudAdopcion(Adoptante adoptante, Mascotas mascota) {
        daoSolicitudes.insertarSolicitud(adoptante, mascota);
    }

    public boolean tieneSolicitudActiva(Mascotas mascota) {
        return daoSolicitudes.tieneSolicitudActiva(mascota);
    }
    
    //Métodos T7
    // Registra una donación económica en la base de datos
    public void registrarDonacionEconomica(Donacion_Economica donacion) {
        daoDonaciones.registrarDonacionEconomica(donacion);
    }

    //Registra una donación de suministro en la base de datos
    public void registrarDonacionSuministro(Donacion_Suministro donacion) {
        daoDonaciones.registrarDonacionSuministro(donacion);
    }

    //Métodos T18
    public List<Solicitudes> getSolicitudesPendientes() {
        return daoSolicitudes.getSolicitudesPendientes();
    }

    public Solicitudes getSolicitudPorId(int id) {
        return daoSolicitudes.getSolicitudPorId(id);
    }

    public void resolverAdopcion(int idSolicitud, boolean aceptada, String dniEmpleado) {
        daoSolicitudes.resolverAdopcion(idSolicitud, aceptada, dniEmpleado);
    }
    
}
