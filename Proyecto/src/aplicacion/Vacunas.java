/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Vacunas {
    private String nombre;
    private String composicion;
    private int dosisnecesarias;
    private int dosisalmacenadas;
    
    public Vacunas(String nombre, String composicion, int nec, int alm){
        this.nombre=nombre;
        this.composicion=composicion;
        this.dosisalmacenadas=alm;
        this.dosisnecesarias=nec;
    }
    public String getNombre() {
        return nombre;
    }

    public String getComposicion() {
        return composicion;
    }

    public int getDosisNecesarias() {
        return dosisnecesarias;
    }

    public int getDosisAlmacenadas() {
        return dosisalmacenadas;
    }
    
    public void setComposicion(String composicion) {
        this.composicion = composicion;
    }

    public void setDosisNecesarias(int dosisnecesarias) {
        this.dosisnecesarias = dosisnecesarias;
    }

    public void setDosisAlmacenadas(int dosisalmacenadas) {
        this.dosisalmacenadas = dosisalmacenadas;
    }
}
