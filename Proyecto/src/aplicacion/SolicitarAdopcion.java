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
    private Usuario_Adoptante adoptante;
    private Mascota mascota;
    private Usuario_Empleado empleado;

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

    public Usuario_Adoptante getAdoptante() {
        return adoptante;
    }

    public void setAdoptante(Usuario_Adoptante adoptante) {
        this.adoptante = adoptante;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Usuario_Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Usuario_Empleado empleado) {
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
    
    public SolicitarAdopcion(Date fecha, int ID, Boolean aceptada, Usuario_Adoptante adoptante, Mascota mascota, Usuario_Empleado empleado){
        this.fecha = fecha;
        this.ID = ID;
        this.aceptada = aceptada;
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleado = empleado;
    }
}
