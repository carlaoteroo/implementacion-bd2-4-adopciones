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
public class Usuario_Empleado extends Usuario{
    private Double sueldo;
    private String dniGerente;

    public Double getSueldo() {
        return sueldo;
    }

    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }

    public String getDniGerente() {
        return dniGerente;
    }

    public void setDniGerente(String dniGerente) {
        this.dniGerente = dniGerente;
    }


    public Usuario_Empleado(String dni, String contrasena, String nombre, String apellido1, String apellido2, String correo, String direccion, Integer telefono, Date fechaNacimiento, Double sueldo, String dniGerente) {
        super(dni, contrasena, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento);
        this.sueldo = sueldo;
        this.dniGerente = dniGerente;
    }

    @Override
    public Tipo_Usuario getTipo() {
        return Tipo_Usuario.Empleado;
    }
}
