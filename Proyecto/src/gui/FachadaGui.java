/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import aplicacion.*;

/**
 *
 * @author alumno
 */
public class FachadaGui {
   private aplicacion.FachadaAplicacion fa;
   private Auntentificacion_de_Usuario vAutenticacion;
    
   public FachadaGui(aplicacion.FachadaAplicacion fa){
     this.fa=fa;
   } 
   
   public void nuevoEmpleado(String dni, String contrasena, String nombre,String apellido1, String apellido2, 
                               String correo, String direccion, String telefono, 
                               String fecha, int sueldo, boolean gerente) {
        // Creación del objeto Empleados
        Empleados e = new Empleados(dni, contrasena, nombre, apellido1, apellido2, correo, direccion, telefono, fecha, sueldo, gerente);
        
        // Llamada al método de la fachada de la aplicación para agregar al empleado
        fa.RegistrarEmpleado(e);
    }
   
   public void visualizarLogin() {
        // Si no existe la ventana, la creamos
        if (vAutenticacion == null) {
            vAutenticacion = new Auntentificacion_de_Usuario((javax.swing.JDialog)null,true,fa);
        }
        vAutenticacion.setVisible(true);
    }
   
   
   
    /**
     *
     * @param MensajeError
     * @param Ventana
     */
    public static void muestraError(String MensajeError, javax.swing.JDialog  Ventana){
       Error va;
       va = new Error(Ventana, true, MensajeError);
       va.setVisible(true);

    }
}
