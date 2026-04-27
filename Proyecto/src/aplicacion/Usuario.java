/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Usuario {
    private String dni;
    private String contrasena;
    private String nombre;
    private String correo;
    private String direccion;
    private String telefono;
    private String fecha;
    private String apellido1;
    private String apellido2;
    
    public Usuario(String dni, String contrasena, String nombre, String correo, String direccion, String telefono, String fecha){
        this.dni = dni;
        this.contrasena =contrasena;
        this.correo= correo;
        this.direccion=direccion;
        this.fecha=fecha;
        this.telefono=telefono;
        this.nombre=nombre;
    }
    //Getters
    public String getDni() {
        return dni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getApellido1() {
        return apellido1;
    }
    
    public String getApellido2() {
        return apellido2;
    }

    public String getCorreo() {
        return correo;
    }
    
    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getFecha() {
        return fecha;
    }
    
    public Tipo_Usuario getTipo(){        
        return Tipo_Usuario.Usuario;
    }
    
    //Setters
    
    //Métodos
    //Introducir un usuario
    abstract void NuevoUsuario();
    
}
