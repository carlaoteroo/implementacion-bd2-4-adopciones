/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */

public abstract class Usuarios {
    private String dni;
    private String contrasena;
    private String nombre;
    private String correo;
    private String direccion;
    private String telefono;
    private String fecha;
    private String apellido1;
    private String apellido2;
    
     // Constructor
    public Usuarios(String dni, String contrasena, String nombre, 
                   String apellido1, String apellido2,
                   String correo, String direccion, String telefono, String fecha){
        this.dni = dni;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fecha = fecha;
    }
    //Getters
    public String getDni() {return dni;}
    public String getContrasena() {return contrasena;}
    public String getNombre() {return nombre;}
    public String getApellido1() {return apellido1;}
    public String getApellido2() {return apellido2;}
    public String getCorreo() {return correo;}
    public String getDireccion() {return direccion;}
    public String getTelefono() {return telefono;}
    public String getFecha() {return fecha;}
    public TipoUsuario getTipo(){return TipoUsuario.Usuario;}
    
    //Setters
    
    //Métodos

}
