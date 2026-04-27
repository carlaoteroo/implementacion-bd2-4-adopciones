/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package aplicacion;


/**
 *
 * @author basesdatos
 */
public class FachadaAplicacion {
    private gui.FachadaGui fgui;
    private baseDatos.FachadaBaseDatos fbd;
    private Usuario usuario; //Usuario que se autenfificó en la base de datos
    private Mascotas mascota;
    
    public FachadaAplicacion(){
        fgui=new gui.FachadaGui(this);
        fbd= new baseDatos.FachadaBaseDatos(this);
    }
    public void muestraExcepcion(String e){
        fgui.muestraExcepcion(e);
    }

    /*Necesitamos:
    1. Autenticación
    2.Dar de alta mascota
    3.Solicitar adopción
    4.Registrar adoptante*/
    public void RegistrarAdoptante(Adoptante a){
        fbd.InsertarAdoptante(a);
    }
    
    /*5.Editar mascota
    6.Registrar voluntario*/
    public void RegistrarVoluntario(Voluntario v){
        fbd.InsertarVoluntario(v);
    }
    
    /*7.registrar doiaciones
    8.VIsualizar mascotas
    9.Asignación de voluntarios a turnos
    10-Registrar empleado*/
    public void RegistrarEmpleado(Empleados e){
        if(usuario.getTipo()==Tipo_Usuario.Gerente){
            fbd.InsertarEmpleado(e);
        }
        
    }
    
    /*11.Editar voluntario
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
     
     
     
}


