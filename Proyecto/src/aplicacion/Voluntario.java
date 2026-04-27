/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;

/**
 *
 * @author alumnogreibd
 */
public class Voluntario extends Usuario{
    private FachadaGui fgui;
    private FachadaBaseDatos fbd;
    
    public Voluntario(String dni, String contrasena, String nombre, String correo, String direccion, String telefono, String fecha){
        super(dni,contrasena,nombre,correo,direccion,telefono,fecha);
    }
    
    @Override
    public Tipo_Usuario getTipo(){        
        return Tipo_Usuario.Voluntario;
    }
    
    @Override
    public void NuevoUsuario(){
        fbd.InsertarVoluntario(this);
    }
}
