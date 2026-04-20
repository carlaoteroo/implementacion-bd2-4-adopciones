/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Vacuna {
    private String nombre;
    private String composicion;
    private int dosisNecesarias;
    private int dosisAlmacenadas;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComposicion() {
        return composicion;
    }

    public void setComposicion(String composicion) {
        this.composicion = composicion;
    }

    public int getDosisNecesarias() {
        return dosisNecesarias;
    }

    public void setDosisNecesarias(int dosisNecesarias) {
        this.dosisNecesarias = dosisNecesarias;
    }

    public int getDosisAlmacenadas() {
        return dosisAlmacenadas;
    }

    public void setDosisAlmacenadas(int dosisAlmacenadas) {
        this.dosisAlmacenadas = dosisAlmacenadas;
    }
    
    public Vacuna(String nombre, String composicion, int dosisNecesarias, int dosisAlmacenadas){
        this.nombre = nombre;
        this.composicion = composicion;
        this.dosisAlmacenadas = dosisAlmacenadas;
        this.dosisNecesarias = dosisNecesarias;
    }
}
