/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Donacion_Suministro extends Donacion{
    private int cantidad;
    private String producto;

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }
    
    public Donacion_Suministro(int id, String fecha, String donante, int cantidad, String producto){
        super(id, fecha, donante);
        this.cantidad = cantidad;
        this.producto = producto;
    }
}
