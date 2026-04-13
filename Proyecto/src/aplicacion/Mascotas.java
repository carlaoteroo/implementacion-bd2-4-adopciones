/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author alumnogreibd
 */
public class Mascotas {
    private int ID;
    private String nombre;
    private String cuidado;
    private String fechaNac;
    private String tipo;
    private String raza;
    private String historialMedico;
    
    public Mascotas(){
        ID = -1;
        nombre= null;
        cuidado = null;
        fechaNac = null;
        tipo = null;
        raza = null;
        historialMedico = null;
    }
    
    public Mascotas(int ID, String nombre, String cuidado, String fechaNac, String tipo, String raza, String historialMedico){
        this.ID = ID; //Falta aquí la comprobación por si acaso de las cosas
        this.nombre= nombre;
        this.cuidado = cuidado;
        this.fechaNac = fechaNac;
        this.tipo = tipo;
        this.raza = raza;
        this.historialMedico = historialMedico;
    }
    
    //Getters
    public int getID(){
        return this.ID;
    }
    public String getNombre(){
        return this.nombre;
    }
    public String getCuidado(){
        return this.cuidado;
    }
    public String getFechaNac(){
        return this.fechaNac;
    }
    public String getTipo(){
        return this.tipo;
    }
    public String getRaza(){
        return this.raza;
    }
    public String getHistorialMedico(){
        return this.historialMedico;
    }
    
    //Setters
    public void setID(int ID){
        this.ID= ID;
    }
    public void setNombre(String nombre){
        this.nombre= nombre;
    }
    public void setCuidado(String cuidado){
        this.cuidado= cuidado;
    }
    public void setfechaNac(String fechaNac){
        this.fechaNac= fechaNac;
    }
    public void setTipo(String tipo){
        this.tipo= tipo;
    }
    public void setRaza(String raza){
        this.raza= raza;
    }
    public void setHistorialMedico(String historialMedico){
        this.historialMedico= historialMedico;
    }
    
}
