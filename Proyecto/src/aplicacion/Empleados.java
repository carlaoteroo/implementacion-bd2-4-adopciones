/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;

/**
 *
 * @author alumnogreibd
 */
public class Empleados extends Usuario{
    
    private int sueldo;
    private boolean gerente;
    private FachadaGui fgui;
    private FachadaBaseDatos fbd;
    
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
    
    @Override
    public void NuevoUsuario(Empleados e){
        if(this.getTipo()==Tipo_Usuario.Gerente){
            fbd.InsertarEmpleado(e);
        }
        
        
    }
    
}
