/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Turno {
    private String fecha;
    private String actividad;
    private float hora;
    private Usuario_Voluntario voluntario;

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public float getHora() {
        return hora;
    }

    public void setHora(float hora) {
        this.hora = hora;
    }

    public Usuario_Voluntario getVoluntario() {
        return voluntario;
    }

    public void setVoluntario(Usuario_Voluntario voluntario) {
        this.voluntario = voluntario;
    }
    
    public Turno(){
        this.fecha = null;
        this.actividad = null;
        this.hora = 0;
        this.voluntario = null;
    }
    
    public Turno(String fecha, String actividad, float hora, Usuario_Voluntario voluntario){
        this.fecha = fecha;
        this.actividad= actividad;
        this.hora= hora;
        this.voluntario= voluntario;
    }
}
