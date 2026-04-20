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
<<<<<<< HEAD
    private Mascota mascota;
    private Vacuna vacuna;

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getDosis() {
        return dosis;
    }

    public void setDosis(int dosis) {
        this.dosis = dosis;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Vacuna getVacuna() {
        return vacuna;
    }

    public void setVacuna(Vacuna vacuna) {
        this.vacuna = vacuna;
    }
    
    public Vacunar(String fecha, int dosis, Mascota mascota, Vacuna vacuna) {
=======
    private Mascotas mascota;
    private Vacunas vacuna;
    
    public Vacunar(String fecha, int dosis, Mascotas mascota, Vacunas vacuna) {
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
        this.fecha = fecha;
        this.dosis = dosis;
        this.mascota = mascota;
        this.vacuna = vacuna;
    }
<<<<<<< HEAD
=======
    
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
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
}
