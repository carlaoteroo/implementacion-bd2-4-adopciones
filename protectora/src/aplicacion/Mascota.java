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
public class Mascota {
    private Integer id;
    private String nombre;
    private String cuidado;
    private Date fechaNacimiento;
    private String tipo;
    private String raza;
    private String historialMedico;

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCuidado(String cuidado) {
        this.cuidado = cuidado;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setHistorialMedico(String historialMedico) {
        this.historialMedico = historialMedico;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCuidado() {
        return cuidado;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getTipo() {
        return tipo;
    }

    public String getRaza() {
        return raza;
    }

    public String getHistorialMedico() {
        return historialMedico;
    }

    // Constructor completo
    public Mascota(Integer id, String nombre, String cuidado, Date fechaNacimiento, String tipo, String raza, String historialMedico) {
        this.id = id;
        this.nombre = nombre;
        this.cuidado = cuidado;
        this.fechaNacimiento = fechaNacimiento;
        this.tipo = tipo;
        this.raza = raza;
        this.historialMedico = historialMedico;
    }
    

}
