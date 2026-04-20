/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;


/**
 *
 * @author alumno
 */
public class FachadaGui {
   aplicacion.FachadaAplicacion fa;
   
    
   public FachadaGui(aplicacion.FachadaAplicacion fa){
     this.fa=fa;
   } 
   
   public void muestraError(String MensajeError, javax.swing.JDialog  Ventana){
       Error va;
       va = new Error(Ventana, true, MensajeError);
       va.setVisible(true);
    }
}
