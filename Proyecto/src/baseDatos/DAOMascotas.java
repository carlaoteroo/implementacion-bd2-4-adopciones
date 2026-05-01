/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.Mascota;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class DAOMascotas extends AbstractDAO {
    // Por ahora lo dejamos vacío o con un método básico para que no de error
    public List<Mascota> obtenerMascotas() {
        List<Mascota> resultado = new ArrayList<>();
        Connection con = this.getConexion();
        // Aquí irá el SQL más adelante
        return resultado;
    }
    
    public DAOMascotas (java.sql.Connection conexion, aplicacion.FachadaAplicacion fa){
        this.setConexion(conexion);
        this.setFachadaAplicacion(fa);
    }
}
