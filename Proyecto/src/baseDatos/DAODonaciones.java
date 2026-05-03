/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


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
            System.out.println("Error al registrar donación económica: " + e.getMessage());
            getFachadaAplicacion().muestraError("Error al registrar donación: " + e.getMessage(),null);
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
            
            // Actualizar inventario (sumar al producto existente)
            actualizarInventario(donacion.getProducto(), donacion.getCantidad());
            
            System.out.println("Donación de suministro registrada. ID: " + nuevoId);
            
        } catch (SQLException e) {
            System.out.println("Error al registrar donación de suministro: " + e.getMessage());
            getFachadaAplicacion().muestraError("Error al registrar donación: " + e.getMessage(),null);
        }
    }
    
    // Actualizar inventario (incrementar cantidad del producto)
    private void actualizarInventario(String producto, int cantidad) {
        // Primero verificar si el producto ya existe en inventario
        String sqlCheck = "SELECT cantidad FROM Inventario WHERE producto = ?";
        String sqlUpdate = "UPDATE Inventario SET cantidad = cantidad + ? WHERE producto = ?";
        String sqlInsert = "INSERT INTO Inventario (producto, cantidad) VALUES (?, ?)";
        
        try {
            // Verificar si existe
            PreparedStatement stmtCheck = this.getConexion().prepareStatement(sqlCheck);
            stmtCheck.setString(1, producto);
            ResultSet rs = stmtCheck.executeQuery();
            
            if (rs.next()) {
                // Actualizar existente
                PreparedStatement stmtUpdate = this.getConexion().prepareStatement(sqlUpdate);
                stmtUpdate.setInt(1, cantidad);
                stmtUpdate.setString(2, producto);
                stmtUpdate.executeUpdate();
                stmtUpdate.close();
            } else {
                // Insertar nuevo producto
                PreparedStatement stmtInsert = this.getConexion().prepareStatement(sqlInsert);
                stmtInsert.setString(1, producto);
                stmtInsert.setInt(2, cantidad);
                stmtInsert.executeUpdate();
                stmtInsert.close();
            }
            stmtCheck.close();
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar inventario: " + e.getMessage());
        }
    }
    
    // Obtener todas las donaciones económicas
    public List<DonacionesEconomicas> getDonacionesEconomicas() {
        List<DonacionesEconomicas> lista = new ArrayList<>();
        String sql = "SELECT * FROM DonacionesEconomicas";
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DonacionesEconomicas d = new DonacionesEconomicas(
                    rs.getInt("ID"),
                    rs.getString("fecha"),
                    rs.getString("donante"),
                    rs.getDouble("cantidad")
                );
                lista.add(d);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener donaciones: " + e.getMessage());
        }
        return lista;
    }
    
    // Obtener todas las donaciones de suministro
    public List<DonacionesSuministros> getDonacionesSuministro() {
        List<DonacionesSuministros> lista = new ArrayList<>();
        String sql = "SELECT * FROM DonacionesSuministros";
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DonacionesSuministros d = new DonacionesSuministros(
                    rs.getInt("ID"),
                    rs.getString("fecha"),
                    rs.getString("donante"),
                    rs.getInt("cantidad"),
                    rs.getString("producto")
                );
                lista.add(d);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener donaciones: " + e.getMessage());
        }
        return lista;
    }
    
    // Obtener total de aportaciones económicas
    public double getTotalAportacionesEconomicas() {
        String sql = "SELECT SUM(cantidad) as total FROM DonacionesEconomicas";
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener total: " + e.getMessage());
        }
        return 0;
    }
    
    // Obtener inventario actual
    public List<Object[]> getInventario() {
        List<Object[]> inventario = new ArrayList<>();
        String sql = "SELECT producto, cantidad FROM Inventario ORDER BY producto";
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                inventario.add(new Object[]{
                    rs.getString("producto"),
                    rs.getInt("cantidad")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener inventario: " + e.getMessage());
        }
        return inventario;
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
    
    public void registrarDonacionEconomica(String donante, double cantidad) {
        String sql = "INSERT INTO DonacionesEconomicas (donante, cantidad, fecha) VALUES (?, ?, CURRENT_DATE)";
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            stm.setString(1, donante);
            stm.setDouble(2, cantidad);
            stm.executeUpdate();
        } catch (SQLException e) { 
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null); 
        }
    }

    public void registrarDonacionSuministros(String donante, int cantidad, String producto) {
        String sql = "INSERT INTO DonacionesSuministros (donante, cantidad, producto, fecha) VALUES (?, ?, ?, CURRENT_DATE)";
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            stm.setString(1, donante);
            stm.setInt(2, cantidad);
            stm.setString(3, producto);
            stm.executeUpdate();
        } catch (SQLException e) { 
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null); 
        }
    }
}