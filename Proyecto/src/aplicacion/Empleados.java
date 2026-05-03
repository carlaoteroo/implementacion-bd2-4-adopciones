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
public class Empleados extends Usuarios{
    
    private int sueldo;
    private boolean gerente;

    private FachadaGui fgui;
    private FachadaBaseDatos fbd;
    
    public Empleados(String dni, String contrasena, String nombre,String apellido1, String apellido2, String correo, String direccion, String telefono, String fecha, int sueldo, boolean gerente){
        super(dni,contrasena,nombre, apellido1, apellido2,correo,direccion,telefono,fecha);
        this.sueldo=sueldo;
        this.gerente=gerente;
    }
    
    public int getSueldo(){
        return sueldo;
    }
    
    public boolean isGerente(){
        return gerente;
    }
    
    @Override
    public TipoUsuario getTipo(){ 
        if(gerente){
            return TipoUsuario.Gerente;
        }
        else{
            return TipoUsuario.Empleado;
        }
        
    }
}
