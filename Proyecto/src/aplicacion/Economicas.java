/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Economicas extends Donaciones{
    private int cantidad;
    
    public Economicas(int id, String fecha, String donante, int cantidad){
        super(id,fecha,donante);
        this.cantidad=cantidad;
    }
    
    public int getCantidad(){
        return cantidad;
    }
}
