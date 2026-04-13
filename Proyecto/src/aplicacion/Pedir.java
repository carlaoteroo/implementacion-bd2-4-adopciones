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
    private Empleados empleado;
    private Vacunas vacuna;
    
    public Pedir(){
        this.empleado=null;
        this.vacuna=null;
    }
    public Pedir(Empleados empleado, Vacunas vacuna){
        this.empleado= empleado;
        this.vacuna= vacuna;
    }
    
    //Getters
    public Empleados getEmpleado(){
        return this.empleado;
    }
    public Vacunas getVacuna(){
        return this.vacuna;
    }
    
    //Setters
    public void setEmpleado(Empleados empleado){
        this.empleado= empleado;
    }
    public void setVacuna(Vacunas vacuna){
        this.vacuna= vacuna;
    }
    
}
