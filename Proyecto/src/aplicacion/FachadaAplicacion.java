/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package aplicacion;

import gui.*;
import baseDatos.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;


/**
 *
 * @author basesdatos
 */
public class FachadaAplicacion {
    private gui.FachadaGui fgui;
    private baseDatos.FachadaBaseDatos fbd;

    private Usuarios usuario; //Usuario que se autenfificó en la base de datos
    private Mascotas mascota;
    
    public FachadaAplicacion(){
        fgui=new gui.FachadaGui(this);
        fbd= new baseDatos.FachadaBaseDatos(this,null);
        this.usuario = null;
        this.mascota = null;
    }
    

    public static void main(String[] args) {
        FachadaAplicacion fa = new FachadaAplicacion();
        fa.iniciarInterfaz();
    }

    public void iniciarInterfaz() {
        fgui.visualizarLogin();
    }
    
    public void setUsuario(Usuarios us){
        this.usuario = us;
    }
    
    public Usuarios getUsuario(){
        return usuario;
    }
    
    public FachadaGui getFGui(){
        return this.fgui;
    }
    
    public void setMascota(Mascotas mas){
        this.mascota = mas;
    }
    
    public static void muestraError(String e, javax.swing.JDialog  Ventana){
        FachadaGui.muestraError(e,Ventana);
    }

    /*Necesitamos:
    1. Autenticación
    2.Dar de alta mascota
    3.Solicitar adopción*/
    public void SolicitarAdopcion(Adoptantes adoptante, Mascotas mascota) {
        // Verificar que el usuario autenticado es un adoptante
        if (usuario == null || usuario.getTipo() != TipoUsuario.Adoptante) {
            muestraError("Debe iniciar sesión como adoptante para solicitar una adopción",null);
            return;
        }
    
        // Verificar que la mascota existe
        if (mascota == null) {
            muestraError("Mascota no válida",null);
            return;
        }
    
        fbd.insertarSolicitudAdopcion(adoptante, mascota);
    }
    
    /*4.Registrar adoptante*/
    public void RegistrarAdoptante(Adoptantes a){
        fbd.InsertarAdoptante(a);
    }
    
    /*5.Editar mascota
    6.Registrar voluntario*/
    public void RegistrarVoluntario(Voluntarios v){
        fbd.InsertarVoluntario(v);
    }
    
    /*7.registrar doiaciones*/
    public void registrarDonacionEconomica(String donante, double cantidad) {
        // Verificar que el usuario autenticado es empleado o gerente
        if (usuario == null) {
            muestraError("Debe iniciar sesión para registrar donaciones", null);
            return;
        }

        if (usuario.getTipo() != TipoUsuario.Empleado && usuario.getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los empleados pueden registrar donaciones", null);
            return;
        }

        // Validar datos
        if (donante == null || donante.trim().isEmpty()) {
            muestraError("El nombre del donante no puede estar vacío", null);
            return;
        }

        if (cantidad <= 0) {
            muestraError("La cantidad debe ser mayor que 0", null);
            return;
        }

        // Crear y registrar la donación
        DonacionesEconomicas donacion = new DonacionesEconomicas(0, null, donante, cantidad);
        fbd.registrarDonacionEconomica(donacion);
    }

    public void registrarDonacionSuministro(String donante, String producto, int cantidad) {
        // Verificar que el usuario autenticado es empleado o gerente
        if (usuario == null) {
            muestraError("Debe iniciar sesión para registrar donaciones", null);
            return;
        }

        if (usuario.getTipo() != TipoUsuario.Empleado && usuario.getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los empleados pueden registrar donaciones", null);
            return;
        }

        // Validar datos
        if (donante == null || donante.trim().isEmpty()) {
            muestraError("El nombre del donante no puede estar vacío", null);
            return;
        }

        if (producto == null || producto.trim().isEmpty()) {
            muestraError("El nombre del producto no puede estar vacío", null);
            return;
        }

        if (cantidad <= 0) {
            muestraError("La cantidad debe ser mayor que 0", null);
            return;
        }

        // Crear y registrar la donación
        DonacionesSuministros donacion = new DonacionesSuministros(0, null, donante, cantidad, producto);
        fbd.registrarDonacionSuministro(donacion);
    }
    
    
    /*8.VIsualizar mascotas
    9.Asignación de voluntarios a turnos
    10-Registrar empleado*/
    public void RegistrarEmpleado(Empleados e){
        if(usuario.getTipo()==TipoUsuario.Gerente){
            fbd.InsertarEmpleado(e);
        }
        
    }
    public boolean MascotaTieneSolicitudActiva(Mascotas mascota) {
        return fbd.tieneSolicitudActiva(mascota);
    }
    
    /**
     * Obtiene todos los usuarios de la base de datos
     */
    public List<Usuarios> obtenerTodosLosUsuarios() {
        if (usuario == null || usuario.getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los gerentes pueden ver la lista de usuarios", null);
            return new ArrayList<>();
        }
        return fbd.consultarUsuarios();
    }
    
    /**
     * Edita un usuario existente
     */
    public void editarUsuario(Usuarios usuarioActualizado) {
        if (usuario == null || usuario.getTipo() != TipoUsuario.Gerente) {
            muestraError("Solo los gerentes pueden editar usuarios", null);
            return;
        }
        fbd.actualizarUsuario(usuarioActualizado);
    }
    
    /*11.Editar voluntario

    12.Editar adoptante
    13.Editar empleado
    14.Eliminar voluntario
    15.Eliminar adoptante
    16.Eliminar empleado
    17.Eliminar mascota
    18.Resolver adopción*/
    /**
     * Obtiene todas las solicitudes de adopción pendientes
     */
    public List<Solicitudes> obtenerSolicitudesPendientes() {
        return fbd.getSolicitudesPendientes();
    }

    /**
     * Obtiene una solicitud por su ID con todos los datos
     */
    public Solicitudes obtenerSolicitudPorId(int id) {
        return fbd.getSolicitudPorId(id);
    }

    /**
     * Acepta una solicitud de adopción
     * @param idSolicitud ID de la solicitud
     */
    public void aceptarAdopcion(int idSolicitud) {
        if (usuario == null || (usuario.getTipo() != TipoUsuario.Empleado && usuario.getTipo() != TipoUsuario.Gerente)) {
            muestraError("Solo los empleados pueden resolver adopciones", null);
            return;
        }

        fbd.resolverAdopcion(idSolicitud, true, usuario.getDni());
    }

    /**
     * Rechaza una solicitud de adopción
     * @param idSolicitud ID de la solicitud
     */
    public void rechazarAdopcion(int idSolicitud) {
        if (usuario == null || (usuario.getTipo() != TipoUsuario.Empleado && usuario.getTipo() != TipoUsuario.Gerente)) {
            muestraError("Solo los empleados pueden resolver adopciones", null);
            return;
        }

        fbd.resolverAdopcion(idSolicitud, false, usuario.getDni());
    }
    
    /*19.Vacunar
    20-Anhadir vacuna
    21.Modificar vacunas
    22.Eliminar vacunas
    23.Modificar turno
    24.Eliminar turno
    25.Buscar empleado
    26.Buscar vacuna
    27.Buscar voluntario
    28.Buscar adoptante
    29.Cambiar contraseña
    30.Editar perfil
    */
    
    public void actualizarPerfil(Usuarios usuarioActualizado) {
        if (this.usuario == null) {
            muestraError("No hay sesión activa", null);
            return;
        }
        fbd.actualizarUsuario(usuarioActualizado);
        this.usuario = usuarioActualizado;
    }
    
    
    // --- MÉTODOS DE COMUNICACIÓN ---
    
    // Métodos de mascotas
    public boolean insertarMascota(Mascotas m) {
        return fbd.insertarMascota(m);
    }

    public boolean eliminarMascota(int id) {
        return fbd.eliminarMascota(id);
    }

    public boolean actualizarMascota(Mascotas m) {
        return fbd.actualizarMascota(m);
    }

    public Mascotas obtenerMascotaPorID(int id) {
        return fbd.obtenerMascotaPorID(id);
    }

    public List<Mascotas> buscarMascotas(String nombre, String raza, String tipo, String id) {
        return fbd.buscarMascotas(nombre, raza, tipo, id);
    }

    public List<Mascotas> buscarMascotasDisponibles(String nombre, String raza, String tipo, String fechaNac) {
        return fbd.buscarMascotasDisponibles(nombre, raza, tipo, fechaNac);
    }
    
    public boolean CambiarContraseña(String Cont, String nueva, javax.swing.JDialog  Ventana) {
        return fbd.CambiarContraseña(Cont,nueva,usuario,Ventana);
    }

    public boolean CrearUsuario(String nombre, String primerapellido, String segundoapellido, String correo, String fechanac, String dni, String telefono, String direccion, String contrasena, TipoUsuario rol, javax.swing.JDialog Ventana) {
        try {
            switch (rol) {
                case Adoptante:
                    Adoptantes a = new Adoptantes(dni, contrasena, nombre, primerapellido, segundoapellido, correo, direccion, telefono, fechanac);
                    fbd.InsertarAdoptante(a);
                    break;
                
                case Voluntario:
                    Voluntarios v = new Voluntarios(dni, contrasena, nombre, primerapellido, segundoapellido, correo, direccion, telefono, fechanac);
                    fbd.InsertarVoluntario(v);
                    break;
                
                case Empleado:
                    Empleados e = new Empleados(dni, contrasena, nombre, primerapellido, segundoapellido, correo, direccion, telefono, fechanac, 0, false);
                    fbd.InsertarEmpleado(e);
                    break;
                
                default:
                    return false;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            muestraError("Error al registrar: " + e.getMessage(), Ventana);
            return false;
        }
    }

    public boolean AutentificarUsuario(String DNI, String Contrasena, TipoUsuario rol, javax.swing.JDialog Ventana) {
        Usuarios us = fbd.autenticarUsuario(DNI, Contrasena, rol);
        if (us != null) {
            this.usuario = us;
            return true;
        } else {
            muestraError("Usuario o contraseña incorrectos", Ventana);
            return false;
        }
    }

    public List<Vacunas> BuscarVacunas(String Vacunas, javax.swing.JDialog  Ventana) {
        return fbd.BuscarVacunas(Vacunas,Ventana);
    }

    public void CrearVacuna(String nombre, String Comp, String Dosis_n, String Dosis_a, javax.swing.JDialog  Ventana) {
        fbd.CrearVacuna(nombre,Comp,Dosis_n,Dosis_a,Ventana);
    }

    public void EliminarVacuna(Vacunas vacuna, javax.swing.JDialog  Ventana) {
        fbd.EliminarVacuna(vacuna,Ventana);
    }

    public void RegistrarVacunacion(String vacuna, String mascota, String dosis, javax.swing.JDialog  Ventana) {
        fbd.RegistrarVacunacion(vacuna,mascota,dosis,Ventana);
    }

    public boolean comprobarAutenticacion(String dni, String clave) {
        return fbd.validarUsuario(dni, clave);
    }

    public boolean Editar_Vacuna(Vacunas vacuna, String Comp, String Dnec, String Dalm, javax.swing.JDialog  Ventana) {
        return fbd.Editar_Vacuna(vacuna,Comp,Dnec,Dalm,Ventana);
    }
    
    public boolean esFechaValida(String fecha,javax.swing.JDialog  Ventana) {
        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("uuuu-MM-dd")
                .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate.parse(fecha, formatter);
            return true;
        } catch (DateTimeParseException e) {
            muestraError("El formato de fecha es invalido o no existe la fecha " + fecha + ".\n Comprueba que la fecha sigue el esquema aaaa-mm-dd o selecciona una fecha existente.",Ventana);
            return false;
        }
    }
    
    public boolean esHoraValida(String hora,javax.swing.JDialog ventana) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalTime.parse(hora, formatter); // intenta parsear la hora
            return true; // si no lanza excepción, la hora es válida
        } catch (DateTimeParseException e) {
            muestraError("El formato de hora es inválido o no existe la hora " + hora + ".\n" +
            "Comprueba que sigue el esquema HH:mm:ss.",ventana);
            return false;
        }
    }
    
    public boolean esEntero(String str) {
        if (str == null || str.isEmpty()) return false;

        try {
            int a = Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public void eliminarUsuario(String dni) {
        if (this.usuario == null) {
            muestraError("No hay sesión activa", null);
            return;
        }

        if (this.usuario.getTipo() == TipoUsuario.Gerente) {
            fbd.eliminarUsuario(dni); // Llama a la fachada de BD, que llamará al DAO
        } else {
            muestraError("Acción denegada: Solo el Gerente puede eliminar usuarios", null);
        }
    }

    public void cancelarTurno(String Voluntario, String fecha, String hora, javax.swing.JDialog  Ventana){
        fbd.cancelarTurno(Voluntario,fecha,hora,Ventana);
    }
    
    public java.util.List<Mascotas> obtenerMascotas() {
        return fbd.obtenerMascotas();
    }
    
    public void asignarTurno(String dni, String fecha, String hora, String actividad) {
        fbd.asignarTurno(dni, fecha, hora, actividad);
    }

    public java.util.List<String[]> obtenerTurnosVoluntario(String dni) {
        return fbd.obtenerTurnosVoluntario(dni);

    }

    public List<String[]> obtenerTurnos() {
        return fbd.obtenerTurnos();
    }

    public void editarTurno(String[] turno, String fecha, String hora, String actividad, javax.swing.JDialog  Ventana) {
        fbd.editarTurno(turno,fecha,hora,actividad,Ventana);
    }
}
