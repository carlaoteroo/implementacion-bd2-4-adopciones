/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Solicitudes {
    //Equivale a SolicitarAdopcion -> se simplificó el nombre para facilitar el código
    private String fecha;
    private int ID;
    private Boolean aceptada;
    private Adoptantes adoptante;
    private Mascotas mascota;
    private Empleados empleado;
    
    public Solicitudes(){
        this.fecha=null;
        this.ID=0;
        this.aceptada=false;
        this.adoptante=null;
        this.mascota=null;
        this.empleado=null;
    }
    
    public Solicitudes(String fecha, int ID, Boolean aceptada, Adoptantes adoptante, Mascotas mascota, Empleados empleado){
        this.fecha= fecha;
        this.ID= ID;
        this.aceptada= aceptada;
        this.adoptante= adoptante;
        this.mascota= mascota;
        this.empleado= empleado;
    }
    
    //Getters
    public String getFecha(){
        return this.fecha;
    }
    public int getID(){
        return this.ID;
    }
    public Boolean getAceptada(){
        return this.aceptada;
    }
    public Adoptantes getAdoptante(){
        return this.adoptante;
    }
    public Mascotas getMascota(){
        return this.mascota;
    }
    public Empleados getEmpleado(){
        return this.empleado;
    }
    
    //Setters
    public void setFecha(String fecha){
        this.fecha= fecha;
    }
    //Set ID no existe porque no es modificable
    public void setAceptada(Boolean aceptada){
        this.aceptada= aceptada;
    }
    public void setAdoptante(Adoptantes adoptante){
        this.adoptante= adoptante;
    }
    public void setMascota(Mascotas mascota){
        this.mascota= mascota;
    }
    public void setEmpleado(Empleados empleado){
        this.empleado= empleado;
    }
}
