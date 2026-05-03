/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class DonacionesEconomicas extends Donaciones{
    private double cantidad;

    public DonacionesEconomicas (int id, String fecha, String donante, double cantidad){
        super(id, fecha, donante);
        this.cantidad=cantidad;
    }
    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    
    
    
}
