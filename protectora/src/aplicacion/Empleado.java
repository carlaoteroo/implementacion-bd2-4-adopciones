/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Empleado {
    private String dni;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String correo;
    private Double sueldo;
    private String contrasena;
    private String dniGerente;

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setDniGerente(String dniGerente) {
        this.dniGerente = dniGerente;
    }

    public String getDni() {
        return dni;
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

    public Double getSueldo() {
        return sueldo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getDniGerente() {
        return dniGerente;
    }

    public Empleado(String dni, String nombre, String apellido1, String apellido2, String correo, Double sueldo, String contrasena, String dniGerente) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.correo = correo;
        this.sueldo = sueldo;
        this.contrasena = contrasena;
        this.dniGerente = dniGerente;
    }
}
