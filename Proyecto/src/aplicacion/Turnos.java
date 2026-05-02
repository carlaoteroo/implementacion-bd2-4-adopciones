/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Turnos {
    private String fecha;
    private String actividad;
    private float hora;
    private Voluntarios voluntario;
    
    public Turnos(){
        this.fecha = null;
        this.actividad = null;
        this.hora = 0;
        this.voluntario = null;
    }
    
    public Turnos(String fecha, String actividad, float hora, Voluntarios voluntario){
        this.fecha = fecha;
        this.actividad= actividad;
        this.hora= hora;
        this.voluntario= voluntario;
    }
    
    //Getters
    public String getFecha(){
        return this.fecha;
    }
    public String getActividad(){
        return this.actividad;
    }
    public float getHora(){
        return this.hora;
    }
    public Voluntarios getVoluntario(){
        return this.voluntario;
    }
    
    //Setters
    public void setFecha(String fecha){
        this.fecha= fecha;
    }
    public void setActividad(String actividad){
        this.actividad= actividad;
    }
    public void setHora(float hora){
        this.hora= hora;
    }
    public void setVoluntario(Voluntarios voluntario){
        this.voluntario= voluntario;
    }
    
    
    
}
