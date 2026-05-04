/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import aplicacion.*;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author alumno
 */
public class FachadaGui {
   private aplicacion.FachadaAplicacion fa;
   private Auntentificacion_de_Usuario vAutenticacion;
   private Ventana_Principal_adoptantes vPrincipalAdoptantes;
   private Ventana_Principal_voluntarios vPrincipalVoluntarios;
    
   public FachadaGui(aplicacion.FachadaAplicacion fa){
     this.fa=fa;
   } 
   
   public void nuevoEmpleado(String dni, String contrasena, String nombre,String apellido1, String apellido2, 
                               String correo, String direccion, String telefono, 
                               String fecha, int sueldo, boolean gerente) {
        // Creación del objeto Empleados
        Empleados e = new Empleados(dni, contrasena, nombre, apellido1, apellido2, correo, direccion, telefono, fecha, sueldo, gerente);
        
        // Llamada al método de la fachada de la aplicación para agregar al empleado
        fa.RegistrarEmpleado(e);
    }
   
   public void visualizarLogin() {
        // Si no existe la ventana, la creamos
        if (vAutenticacion == null) {
            vAutenticacion = new Auntentificacion_de_Usuario((javax.swing.JDialog)null,true, this);
        }
        vAutenticacion.setVisible(true);
    }
    
    // Obtener la fachada de aplicación (para casos necesarios)
    public aplicacion.FachadaAplicacion getFachadaAplicacion() {
        return fa;
    }
    
    // Autenticar usuario
    public boolean autentificarUsuario(String dni, String contrasena, TipoUsuario rol, javax.swing.JDialog ventana) {
        return fa.AutentificarUsuario(dni, contrasena, rol, ventana);
    }
    
    // Crear usuario
    public boolean crearUsuario(String nombre, String primerApellido, String segundoApellido,
                                String correo, String fechaNac, String dni, String telefono,
                                String direccion, String contrasena, TipoUsuario rol, 
                                javax.swing.JDialog ventana) {
        return fa.CrearUsuario(nombre, primerApellido, segundoApellido, correo, fechaNac,
                               dni, telefono, direccion, contrasena, rol, ventana);
    }
    
    // ========== MÉTODO PARA GESTIÓN DE PERFIL (T30) ==========

    /**
     * Abre la ventana de perfil para cualquier tipo de usuario
     * @param parent Ventana padre
     * @param usuario Usuario actual (puede ser Adoptante, Empleados, etc.)
     */
    public void abrirPerfil(javax.swing.JDialog parent, Usuarios usuario) {
        try {
            Perfil ventanaPerfil = new Perfil((javax.swing.JDialog)null, true, this);
            ventanaPerfil.setVisible(true);
        } catch (Exception e) {
            muestraError("Error al abrir el perfil: " + e.getMessage(), parent);
        }
    }

    public void actualizarPerfil(aplicacion.Usuarios usuarioActualizado) {
        fa.actualizarPerfil(usuarioActualizado);
    }
    
    
   // ========== MÉTODOS PARA T3 (SOLICITAR ADOPCIÓN) ==========
   /**
    * Muestra la ventana principal del adoptante
    */
   public void visualizarVentanaAdoptante() {
        if (vPrincipalAdoptantes == null) {
            vPrincipalAdoptantes = new Ventana_Principal_adoptantes((javax.swing.JDialog)null, true, this);
        }
        vPrincipalAdoptantes.setVisible(true);
   }
   
   /**
    * Cierra la ventana principal del adoptante
    */
   public void cerrarVentanaAdoptante() {
        if (vPrincipalAdoptantes != null) {
            vPrincipalAdoptantes.dispose();
            vPrincipalAdoptantes = null;
        }
   }
   
   /**
    * Busca mascotas disponibles para adopción
    */
   public List<Mascotas> buscarMascotasDisponibles(String nombre, String raza, String tipo, String fechaNac) {
        return fa.buscarMascotasDisponibles(nombre, raza, tipo, fechaNac);
   }
   
   /**
    * Obtiene una mascota por su ID
    */
   public Mascotas obtenerMascotaPorID(int id) {
        return fa.obtenerMascotaPorID(id);
   }
   
   /**
    * Verifica si una mascota tiene solicitud activa
    */
   public boolean mascotaTieneSolicitudActiva(Mascotas mascota) {
        return fa.MascotaTieneSolicitudActiva(mascota);
   }
   
   /**
    * Solicita una adopción
    */
   public void solicitarAdopcion(Adoptantes adoptante, Mascotas mascota) {
        fa.SolicitarAdopcion(adoptante, mascota);
   }
   
   /**
    * Obtiene el usuario actual
    */
   public Usuarios getUsuarioActual() {
        return fa.getUsuario();
   }
   
   
   // ========== MÉTODOS PARA T18 (RESOLVER ADOPCIÓN) ==========
   
   /**
    * Muestra la ventana de gestión de adopciones para empleados
    */
   public void visualizarGestionarAdopciones(javax.swing.JDialog parent) {
        Gestionar_Adopciones ventana = new Gestionar_Adopciones(parent, true, this);
        ventana.setVisible(true);
   }
   
   /**
    * Obtiene todas las solicitudes pendientes
    */
   public List<Solicitudes> obtenerSolicitudesPendientes() {
        return fa.obtenerSolicitudesPendientes();
   }
   
   /**
    * Obtiene una solicitud por su ID
    */
   public Solicitudes obtenerSolicitudPorId(int id) {
        return fa.obtenerSolicitudPorId(id);
   }
   
   /**
    * Acepta una adopción
    */
   public void aceptarAdopcion(int idSolicitud) {
        fa.aceptarAdopcion(idSolicitud);
   }
   
   /**
    * Rechaza una adopción
    */
   public void rechazarAdopcion(int idSolicitud) {
        fa.rechazarAdopcion(idSolicitud);
   }
   
   // ========== MÉTODOS PARA T7 (Registrar donaciones) ==========

    /**
     * Registra una donación económica
     */
    public void registrarDonacionEconomica(String donante, double cantidad) {
        fa.registrarDonacionEconomica(donante, cantidad);
    }

    /**
     * Registra una donación de suministro
     */
    public void registrarDonacionSuministro(String donante, String producto, int cantidad) {
        fa.registrarDonacionSuministro(donante, producto, cantidad);
    }
   
   
   
    /**
     *
     * @param MensajeError
     * @param Ventana
     */
    public static void muestraError(String MensajeError, javax.swing.JDialog  Ventana){
       Error va;
       va = new Error(Ventana, true, MensajeError);
       va.setVisible(true);

    }
    
    public boolean insertarMascota(Mascotas m) {
        return fa.insertarMascota(m);
    }

    public boolean actualizarMascota(Mascotas m) {
        return fa.actualizarMascota(m);
    }

    public List<Mascotas> buscarMascotas(String nombre, String raza, String tipo, String id) {
        return fa.buscarMascotas(nombre, raza, tipo, id);
    }

    public boolean eliminarMascota(int id) {
        return fa.eliminarMascota(id);
    }
    
        /**
     * Obtiene todos los usuarios de la base de datos
     */
    public List<Usuarios> obtenerTodosLosUsuarios() {
        if (fa.getUsuario() == null || fa.getUsuario().getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los gerentes pueden ver la lista de usuarios", null);
            return new ArrayList<>();
        }
        return fa.obtenerTodosLosUsuarios();
    }
    
    /**
     * Edita un usuario existente
     */
    public void editarUsuario(Usuarios usuarioActualizado) {
        if (fa.getUsuario() == null || fa.getUsuario().getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los gerentes pueden editar usuarios", null);
            return;
        }
        fa.editarUsuario(usuarioActualizado);
    }
    
    public void visualizarVentanaVoluntario() {
        if (vPrincipalVoluntarios == null) {
            // Creamos la ventana pasando 'this' para que tenga acceso a la fachada
            vPrincipalVoluntarios = new Ventana_Principal_voluntarios((javax.swing.JDialog)null, true, this);
        }
        vPrincipalVoluntarios.setLocationRelativeTo(null); // La centra en pantalla
        vPrincipalVoluntarios.setVisible(true);
    }
    
}
