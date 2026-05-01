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
public class Adoptante extends Usuario{
    private FachadaGui fgui;
    private FachadaBaseDatos fbd;
    
    public Adoptante(String dni, String contrasena, String nombre,
                     String apellido1, String apellido2,
                     String correo, String direccion, String telefono, String fecha){
        super(dni, contrasena, nombre, apellido1, apellido2, 
              correo, direccion, telefono, fecha);

    }
    
    @Override
    public Tipo_Usuario getTipo(){        
        return Tipo_Usuario.Adoptante;
    }
}