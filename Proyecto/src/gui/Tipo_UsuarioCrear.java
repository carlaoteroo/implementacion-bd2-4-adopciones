/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author alumnogreibd
 */
public enum Tipo_UsuarioCrear {
    Adoptante,
    Voluntario;
    
    @Override
    public String toString() {
        // Texto amigable para la UI
        switch(this) {
            case Adoptante: return "Adoptante";
            case Voluntario: return "Voluntario";
            default: return name();
        }
    }
}
