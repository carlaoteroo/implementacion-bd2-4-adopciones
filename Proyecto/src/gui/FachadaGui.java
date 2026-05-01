/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import aplicacion.Empleados;

/**
 *
 * @author alumno
 */
public class FachadaGui {
   aplicacion.FachadaAplicacion fa;
   
    
   public FachadaGui(aplicacion.FachadaAplicacion fa){
     this.fa=fa;
   } 
   
   public void nuevoEmpleado(String dni, String contrasena, String nombre, 
                               String correo, String direccion, String telefono, 
                               String fecha, int sueldo, boolean gerente) {
        // Creación del objeto Empleados
        Empleados e = new Empleados(dni, contrasena, nombre, correo, direccion, telefono, fecha, sueldo, gerente);
        
        // Llamada al método de la fachada de la aplicación para agregar al empleado
        fa.RegistrarEmpleado(e);
    }
   
   
   
   
   public void muestraExcepcion(String txtExcepcion){
       //VAviso va;
       
       //va = new VAviso(vp, true, txtExcepcion);
       //va.setVisible(true);
   }

   public void muestraError(String MensajeError, javax.swing.JDialog  Ventana){
       Error va;
       va = new Error(Ventana, true, MensajeError);
       va.setVisible(true);

    }
}
