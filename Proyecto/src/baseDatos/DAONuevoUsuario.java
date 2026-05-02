/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.sql.*;
import aplicacion.Empleados;
import aplicacion.Adoptantes;
import aplicacion.Voluntarios;
import aplicacion.Tipo_Usuario;

/**
 *
 * @author alumnogreibd
 */
public class DAONuevoUsuario extends AbstractDAO {  
    
    private boolean gerente;
    private int sueldo;
    
    public DAONuevoUsuario (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public void InsertarEmpleado(Empleados e){
        String sql = "INSERT INTO Empleados"
                + "(DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, sueldo, contrasena, gerente)"
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        
        Connection con = this.getConexion();
        
        try (PreparedStatement stmc = con.prepareStatement(sql)){
            
            stmc.setString(1, e.getDni());
            stmc.setString(2, e.getNombre());
            stmc.setString(3, e.getApellido1());
            stmc.setString(4, e.getApellido2());
            stmc.setString(5, e.getCorreo());
            stmc.setString(6, e.getDireccion());
            stmc.setString(7, e.getTelefono());
            stmc.setString(8, e.getFecha());
            if(e.getSueldo()<0){
                sueldo = 0;
            }else{
                sueldo=e.getSueldo();
            }
            stmc.setInt(9,  sueldo);
            stmc.setString(10, e.getContrasena());
            if(e.getTipo() == Tipo_Usuario.Empleado){
                gerente = false;
            }else if(e.getTipo() == Tipo_Usuario.Gerente){
                gerente = true;
            }
            stmc.setBoolean(11, gerente);
            
            stmc.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
    
    public void InsertarVoluntario(Voluntarios v){
        String sql = "INSERT INTO Voluntarios"
                + "(DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena)"
                + "VALUES (?,?,?,?,?,?,?,?,?)";
        
        Connection con = this.getConexion();
        
        try(PreparedStatement stmc = con.prepareStatement(sql)) {
            
            stmc.setString(1, v.getDni());
            stmc.setString(2, v.getNombre());
            stmc.setString(3, v.getApellido1());
            stmc.setString(4, v.getApellido2());
            stmc.setString(5, v.getCorreo());
            stmc.setString(6, v.getDireccion());
            stmc.setString(7, v.getTelefono());
            stmc.setString(8, v.getFecha());
            stmc.setString(9,  v.getContrasena());
            
            stmc.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
    public void InsertarAdoptante(Adoptantes a){
        String sql = "INSERT INTO Adoptantes"
                + "(DNI, nombre, apellido1, apellido2, correo, direccion, telefono, fechaNacimiento, contrasena)"
                + "VALUES (?,?,?,?,?,?,?,?,?)";
        
        Connection con = this.getConexion();
        
        try(PreparedStatement stmc = con.prepareStatement(sql)) {
            
            stmc.setString(1, a.getDni());
            stmc.setString(2, a.getNombre());
            stmc.setString(3, a.getApellido1());
            stmc.setString(4, a.getApellido2());
            stmc.setString(5, a.getCorreo());
            stmc.setString(6, a.getDireccion());
            stmc.setString(7, a.getTelefono());
            stmc.setString(8, a.getFecha());
            stmc.setString(9,  a.getContrasena());
            
            stmc.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }




    
}
