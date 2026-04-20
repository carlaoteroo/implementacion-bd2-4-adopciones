/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import java.util.Date;

/**
 *
 * @author alumnogreibd
 */
public class Usuario_Voluntario extends Usuario{
     
    public Usuario_Voluntario(String dni, String contrasena, String nombre, String apellido1, String apellido2, String correo, String direccion, Integer telefono, Date fechaNacimiento){
        super(dni, contrasena, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento);
    }
    
    public Tipo_Usuario getTipo(){        
        return Tipo_Usuario.Voluntario;
    }
}
