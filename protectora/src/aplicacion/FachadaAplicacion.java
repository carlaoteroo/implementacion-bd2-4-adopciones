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
public class FachadaAplicacion {
    private FachadaGui fgui;
    private FachadaBaseDatos fbd;

    public FachadaAplicacion() {
        // Inicializamos las otras fachadas
        this.fgui = new FachadaGui(this);
        this.fbd = new FachadaBaseDatos(this);
    }

    public static void main(String[] args) {
        FachadaAplicacion fa = new FachadaAplicacion();
        fa.iniciarInterfaz();
    }

    public void iniciarInterfaz() {
        fgui.visualizarLogin();
    }

    // --- MÉTODOS DE COMUNICACIÓN ---
    // Aquí irás añadiendo métodos que la GUI llamará. 
    // Por ejemplo, para validar el login:
    
    public boolean comprobarAutenticacion(String dni, String clave) {
        return fbd.validarUsuario(dni, clave);
    }
}
