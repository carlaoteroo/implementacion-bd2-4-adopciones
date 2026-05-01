/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Vacunar {
    private String fecha;
    private int dosis;
    private Mascotas mascota;
    private Vacunas vacuna;
    
    public Vacunar(String fecha, int dosis, Mascotas mascota, Vacunas vacuna) {
        this.fecha = fecha;
        this.dosis = dosis;
        this.mascota = mascota;
        this.vacuna = vacuna;
    }
    
    public String getFecha() {
        return fecha;
    }

    public int getDosis() {
        return dosis;
    }

    public Mascotas getMascota() {
        return mascota;
    }

    public Vacunas getVacuna() {
        return vacuna;
    }
}
