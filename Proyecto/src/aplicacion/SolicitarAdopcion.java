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
public class SolicitarAdopcion {
    private Date fecha;
    private int ID;
    private Boolean aceptada;
    private Adoptante adoptante;
    private Mascotas mascota;
    private Empleados empleado;

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Boolean getAceptada() {
        return aceptada;
    }

    public void setAceptada(Boolean aceptada) {
        this.aceptada = aceptada;
    }

    public Adoptante getAdoptante() {
        return adoptante;
    }

    public void setAdoptante(Adoptante adoptante) {
        this.adoptante = adoptante;
    }

    public Mascotas getMascota() {
        return mascota;
    }

    public void setMascota(Mascotas mascota) {
        this.mascota = mascota;
    }

    public Empleados getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleados empleado) {
        this.empleado = empleado;
    }
    
    public SolicitarAdopcion(){
        this.fecha = null;
        this.ID = 0; //MAL
        this.aceptada = false;
        this.adoptante = null;
        this.mascota = null;
        this.empleado = null;
    }
    
    public SolicitarAdopcion(Date fecha, int ID, Boolean aceptada, Adoptante adoptante, Mascotas mascota, Empleados empleado){
        this.fecha = fecha;
        this.ID = ID;
        this.aceptada = aceptada;
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleado = empleado;
    }
}
