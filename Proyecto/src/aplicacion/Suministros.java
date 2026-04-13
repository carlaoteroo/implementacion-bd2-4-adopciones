/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Suministros extends Donaciones{
    private int cantidad;
    private String producto;
    
    public Suministros(int id, String fecha, String donante, int cantidad, String producto){
        super(id,fecha,donante);
        this.cantidad=cantidad;
        this.producto=producto;
    }
    
    public int getCantidad(){
        return cantidad;
    }
    
    public String getProducto(){
        return producto;
    }
}
