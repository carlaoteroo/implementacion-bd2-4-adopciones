/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Donacion {
    private int id;
    private String fecha;
    private String donante;

    public void setId(int id) {
        this.id = id;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setDonante(String donante) {
        this.donante = donante;
    }

    public int getId() {
        return id;
    }

    public String getFecha() {
        return fecha;
    }

    public String getDonante() {
        return donante;
    }

    public Donacion (int id, String fecha, String Donante){
        this.id = id;
        this.fecha = fecha;
        this.donante = Donante;
    }
}
