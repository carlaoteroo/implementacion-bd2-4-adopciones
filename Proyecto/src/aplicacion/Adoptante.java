/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Adoptante extends Usuario{
    
    public Adoptante(String dni, String contrasena, String nombre, String correo, String direccion, String telefono, String fecha){
        super(dni,contrasena,nombre,correo,direccion,telefono,fecha);
    }
    
    @Override
    public Tipo_Usuario getTipo(){        
        return Tipo_Usuario.Adoptante;
    }
}
