/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 *
 * @author alumnogreibd
 */
public class DAODonaciones extends AbstractDAO {
    
    public DAODonaciones(Connection conexion, aplicacion.FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    // Registrar donación económica
    public void registrarDonacionEconomica(DonacionesEconomicas donacion) {
        String sql = "INSERT INTO DonacionesEconomicas (ID, fecha, donante, cantidad) VALUES (?, ?, ?, ?)";
        int nuevoId = generarNuevoId();
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setInt(1, nuevoId);
            stmt.setString(2, fechaActual);
            stmt.setString(3, donacion.getDonante());
            stmt.setDouble(4, donacion.getCantidad());
            
            stmt.executeUpdate();
            System.out.println("Donación económica registrada. ID: " + nuevoId);
            
        } catch (SQLException e) {
            super.getFachadaAplicacion().muestraError("Error al registrar donación: " + e.getMessage(),null);
        }
    }
    
    // Registrar donación de suministro
    public void registrarDonacionSuministro(DonacionesSuministros donacion) {
        String sql = "INSERT INTO DonacionesSuministros (ID, fecha, donante, cantidad, producto) VALUES (?, ?, ?, ?, ?)";
        int nuevoId = generarNuevoId();
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setInt(1, nuevoId);
            stmt.setString(2, fechaActual);
            stmt.setString(3, donacion.getDonante());
            stmt.setInt(4, donacion.getCantidad());
            stmt.setString(5, donacion.getProducto());
            
            stmt.executeUpdate();
            System.out.println("Donación de suministro registrada. ID: " + nuevoId);
            
        } catch (SQLException e) {
            super.getFachadaAplicacion().muestraError("Error al registrar donación: " + e.getMessage(),null);
        }
    }
    
    private int generarNuevoId() {
        String sql = "SELECT MAX(ID) FROM DonacionesEconomicas";
        int maxId = 0;
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                maxId = rs.getInt(1);
            }
        } catch (SQLException e) {
            // Puede que no haya registros
        }
        
        // También verificar en suministros
        String sql2 = "SELECT MAX(ID) FROM DonacionesSuministros";
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql2)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                maxId = Math.max(maxId, rs.getInt(1));
            }
        } catch (SQLException e) {
            // Puede que no haya registros
        }
        
        return maxId + 1;
    }
    
}