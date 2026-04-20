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
    private Usuario usuario;
<<<<<<< HEAD
    private Mascota mascota;
=======
    private Mascotas mascota;
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
    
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
     
     
     
}


