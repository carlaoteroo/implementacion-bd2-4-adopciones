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
<<<<<<< HEAD
public abstract class Usuario {
    private String dni;
    private String contrasena;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String correo;
    private String direccion;
    private Integer telefono;
    private Date fechaNacimiento;

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido1() {
        return apellido1;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public Usuario(String dni, String contrasena, String nombre, String apellido1, String apellido2, String correo, String direccion, Integer telefono, Date fechaNacimiento){
        this.dni = dni;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.correo = correo;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }
    
    public abstract Tipo_Usuario getTipo();
=======
public class Usuario {
    private String dni;
    private String contrasena;
    private String nombre;
    private String correo;
    private String direccion;
    private String telefono;
    private String fecha;
    
    public Usuario(String dni, String contrasena, String nombre, String correo, String direccion, String telefono, String fecha){
        this.dni = dni;
        this.contrasena =contrasena;
        this.correo= correo;
        this.direccion=direccion;
        this.fecha=fecha;
        this.telefono=telefono;
        this.nombre=nombre;
    }
        
    public String getDni() {
        return dni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getNombre() {
        return nombre;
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
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
}
