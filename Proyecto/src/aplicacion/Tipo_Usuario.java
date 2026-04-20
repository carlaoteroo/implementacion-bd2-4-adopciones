/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
<<<<<<< HEAD
<<<<<<<< HEAD:Proyecto/src/aplicacion/Tipo_Usuario.java
=======
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
public enum Tipo_Usuario {
    Adoptante,
    Voluntario,
    Empleado,
<<<<<<< HEAD
    Gerente
========
public class Empleados extends Usuario{
    
    private int sueldo;
    private boolean gerente;
    
    public Empleados(String dni, String contrasena, String nombre, String correo, String direccion, String telefono, String fecha, int sueldo, boolean gerente){
        super(dni,contrasena,nombre,correo,direccion,telefono,fecha);
        this.sueldo=sueldo;
        this.gerente=gerente;
    }
    
    public int getSueldo(){
        return sueldo;
    }
    
    @Override
    public Tipo_Usuario getTipo(){ 
        if(gerente){
            return Tipo_Usuario.Gerente;
        }
        else{
            return Tipo_Usuario.Empleado;
        }
        
    }
>>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a:Proyecto/src/aplicacion/Empleados.java
=======
    Gerente,
    Usuario
>>>>>>> 843263188652a0e5f981b4bbf927c93ac675815a
}
