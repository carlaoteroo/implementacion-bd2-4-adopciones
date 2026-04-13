/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import aplicacion.FachadaAplicacion;

/**
 *
 * @author alumnogreibd
 */
public class FachadaGui {
    private FachadaAplicacion fa;
    private VAutenticacion vAutenticacion;

    public FachadaGui(FachadaAplicacion fa) {
        this.fa = fa;
    }

    public void visualizarLogin() {
        // Si no existe la ventana, la creamos
        if (vAutenticacion == null) {
            vAutenticacion = new VAutenticacion(fa);
        }
        vAutenticacion.setVisible(true);
    }
    
    // Aquí iréis añadiendo métodos para abrir el resto de ventanas:
    // public void visualizarMenuPrincipal() { ... }
}
