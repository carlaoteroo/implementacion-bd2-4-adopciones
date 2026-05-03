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
import javax.swing.JDialog;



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
    private DAOVacunas daovacunas;
    private DAODonaciones daoDonaciones;
    private DAOVoluntarios daoVoluntarios;
    private DAOTurnos daoTurnos;
    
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
            this.daovacunas = new DAOVacunas(conexion, fa);
            this.daoDonaciones = new DAODonaciones(conexion, fa);
            this.daoVoluntarios = new DAOVoluntarios(conexion, fa);
            this.daoTurnos = new DAOTurnos(conexion, fa);

        } catch (FileNotFoundException f){
            System.out.println(f.getMessage());
            FachadaAplicacion.muestraError(f.getMessage(),Ventana);
        } catch (IOException i){
            System.out.println(i.getMessage());
            FachadaAplicacion.muestraError(i.getMessage(),Ventana);
        } 
        catch (java.sql.SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
            System.out.println("ERROR");
            System.out.flush();
        }
    }
    
    // 3. Método para que el resto de la App pueda usar el DAO
    public java.util.List<aplicacion.Usuarios> consultarUsuarios() {
        return daoUsuarios.consultarUsuarios();
    }
    public void InsertarEmpleado(Empleados e){
        daoNuevoUsuario.InsertarEmpleado(e);
    }
    public void InsertarVoluntario(Voluntarios v){
        daoNuevoUsuario.InsertarVoluntario(v);
    }
    public void InsertarAdoptante(Adoptantes a){
        daoNuevoUsuario.InsertarAdoptante(a);
    }

    // Método para validar el login
    public boolean validarUsuario(String idUsuario, String clave) {
        return daoEmpleados.comprobarAutenticacion(idUsuario, clave);
    }

    public boolean CambiarContraseña(String Cont, String nueva, Usuarios us, javax.swing.JDialog  Ventana) {
        return daoUsuarios.CambiarContraseña(Cont, nueva, us,  Ventana);
    }
    

    // Métodos T3 (solicitar adopción)
    public void insertarSolicitudAdopcion(Adoptantes adoptante, Mascotas mascota) {
        daoSolicitudes.insertarSolicitud(adoptante, mascota);
    }

    public boolean tieneSolicitudActiva(Mascotas mascota) {
        return daoSolicitudes.tieneSolicitudActiva(mascota);
    }
    
    public boolean Editar_Vacuna(Vacunas vacuna, String Comp, String Dnec, String Dalm, JDialog Ventana) {
        return daovacunas.Editar_Vacuna(vacuna,Comp,Dnec,Dalm,Ventana);
    }
    
    public void RegistrarVacunacion(String vacuna, String mascota, String dosis, JDialog Ventana) {
        daovacunas.RegistrarVacunacion(vacuna,mascota,dosis,Ventana);
    }

    public void EliminarVacuna(Vacunas vacuna, JDialog Ventana) {
        daovacunas.EliminarVacuna(vacuna,Ventana);
    }

    public void CrearVacuna(String nombre, String Comp, String Dosis_n, String Dosis_a, JDialog Ventana) {
        daovacunas.CrearVacuna(nombre,Comp,Dosis_n,Dosis_a,Ventana);
    }

    public List<Vacunas> BuscarVacunas(String Vacunas, JDialog Ventana) {
        return daovacunas.BuscarVacunas(Vacunas,Ventana);
    }
    
    //Métodos T7
    // Registra una donación económica en la base de datos
    public void registrarDonacionEconomica(DonacionesEconomicas donacion) {
        daoDonaciones.registrarDonacionEconomica(donacion);
    }

    //Registra una donación de suministro en la base de datos
    public void registrarDonacionSuministro(DonacionesSuministros donacion) {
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
    
    // Métodos de mascotas
    public boolean insertarMascota(Mascotas m) {
        return daoMascotas.insertarMascota(m);
    }

    public boolean eliminarMascota(int id) {
        return daoMascotas.eliminarMascota(id);
    }

    public boolean actualizarMascota(Mascotas m) {
        return daoMascotas.actualizarMascota(m);
    }

    public Mascotas obtenerMascotaPorID(int id) {
        return daoMascotas.obtenerMascotaPorID(id);
    }

    public List<Mascotas> buscarMascotas(String nombre, String raza, String tipo, String id) {
        return daoMascotas.buscarMascotas(nombre, raza, tipo, id);
    }

    public List<Mascotas> buscarMascotasDisponibles(String nombre, String raza, String tipo, String FechaNac) {
        return daoMascotas.buscarMascotasDisponibles(nombre, raza, tipo, FechaNac);
    }
    
    public aplicacion.Usuarios autenticarUsuario(String dni, String clave, aplicacion.TipoUsuario rol) {
        return daoEmpleados.autenticarUsuario(dni, clave, rol);
    }
    
    
    public void eliminarUsuario(String dni) {
        daoUsuarios.eliminarUsuario(dni);
    }

    public void cancelarTurno(String Voluntario, String fecha, String hora, JDialog Ventana) {
        daoTurnos.eliminarTurno(Voluntario, fecha, hora, Ventana);
    }
    
    //Métodos para editar un ususario
    /**
     * Actualiza los datos de un usuario
     * @param u
     */
    public void actualizarUsuario(Usuarios u) {
        daoUsuarios.actualizarDatosUsuario(u);
    }
        
    public java.util.List<Mascotas> obtenerMascotas() {
        return daoMascotas.obtenerMascotas();
    }

    public void asignarTurno(String dni, String fecha, String hora, String actividad) {
        daoVoluntarios.asignarTurno(dni, fecha, hora, actividad);
    }

    public java.util.List<String[]> obtenerTurnosVoluntario(String dni) {
        return daoVoluntarios.obtenerTurnosVoluntario(dni);
    }

    public List<String[]> obtenerTurnos() {
        return daoTurnos.obtenerTurnos();
    }

    public void editarTurno(String[] turno, String fecha, String hora, String actividad, javax.swing.JDialog  Ventana) {
        daoTurnos.editarTurno(turno,fecha,hora,actividad,Ventana);
    }
    
}
