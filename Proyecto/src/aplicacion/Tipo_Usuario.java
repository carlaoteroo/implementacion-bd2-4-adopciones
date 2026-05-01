/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public enum Tipo_Usuario {

    Adoptante,
    Voluntario,
    Empleado,
    Gerente,
    Usuario;

    @Override
    public String toString() {
        switch(this) {
            case Adoptante: return "Adoptante";
            case Voluntario: return "Voluntario";
            case Empleado: return "Empleado";
            case Gerente: return "Gerente";
            case Usuario: return "Usuario";
            default: return name();
        }
    }
}
