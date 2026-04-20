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
<<<<<<< HEAD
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
=======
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
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
    }
    
}
