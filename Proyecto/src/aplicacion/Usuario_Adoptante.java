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
public class Usuario_Adoptante extends Usuario{
    public Usuario_Adoptante(String dni, String contrasena, String nombre, String apellido1, String apellido2, String correo, String direccion, Integer telefono, Date fecha){
        super(dni, contrasena, nombre, apellido1, apellido2, correo, direccion, telefono, fecha);
    }

    public Tipo_Usuario getTipo() {
        return Tipo_Usuario.Adoptante;
    }
    
}
