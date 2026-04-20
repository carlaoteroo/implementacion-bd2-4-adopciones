/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Pedir {
    private Usuario_Empleado empleado;
    private Vacuna vacuna;

    public Usuario_Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Usuario_Empleado empleado) {
        this.empleado = empleado;
    }

    public Vacuna getVacuna() {
        return vacuna;
    }

    public void setVacuna(Vacuna vacuna) {
        this.vacuna = vacuna;
    }
    
    public Pedir(){
        this.empleado = null;
        this.vacuna = null;
    }
    
    public Pedir(Usuario_Empleado empleado, Vacuna vacuna){
        this.empleado = empleado;
        this.vacuna = vacuna;
    }
    
}
