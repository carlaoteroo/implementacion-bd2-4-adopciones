/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package aplicacion;

import gui.*;


/**
 *
 * @author basesdatos
 */
public class FachadaAplicacion {
    private gui.FachadaGui fgui;
    private baseDatos.FachadaBaseDatos fbd;
    private Usuario usuario;
    private Mascotas mascota;
    
    public FachadaAplicacion(){
        fgui=new gui.FachadaGui(this);
        fbd= new baseDatos.FachadaBaseDatos(this,null);
        this.usuario = null;
        this.mascota = null;
    }
    
    public void setUsuario(Usuario us){
        this.usuario = us;
    }
    
    public void setMascota(Mascotas mas){
        this.mascota = mas;
    }
    
    public void muestraError(String e, javax.swing.JDialog  Ventana){
        fgui.muestraError(e,Ventana);
    }

    /*Necesitamos:
    1. Autenticación
    2.Dar de alta mascota
    3.Solicitar adopción
    4.Registrar adoptante
    5.Editar mascota
    6.Registrar voluntario
    7.registrar doiaciones
    8.VIsualizar mascotas
    9.Asignación de voluntarios a turnos
    10-Registrar empleado
    11.Editar voluntario
    12.Editar adoptante
    13.Editar empleado
    14.Eliminar voluntario
    15.Eliminar adoptante
    16.Eliminar empleado
    17.Eliminar mascota
    18.Resolver adopción
    19.Vacunar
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

    

    public boolean CambiarContraseña(String Cont, String nueva, javax.swing.JDialog  Ventana) {
        return fbd.CambiarContraseña(Cont,nueva,usuario,Ventana);
    }

    public boolean CrearUsuario(String nombre, String primerapellido, String segundoapellido, String correo, String fechanac, String dni, String telefono, String direccion, String contrasena, javax.swing.JDialog  Ventana) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     
     
     
}


