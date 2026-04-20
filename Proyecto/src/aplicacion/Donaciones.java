/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Donaciones {
    private int id;
    private String fecha;
    private String donante;
    
    public Donaciones (int id, String fecha, String Donante){
        this.id = id;
        this.fecha = fecha;
        this.donante = Donante;
    }
    
    public int getId(){
        return id;
    }
    
    public String getFecha(){
        return fecha;
    }
    
    public String getDonante(){
        return donante;
    }
}
