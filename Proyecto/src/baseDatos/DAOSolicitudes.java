/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.Adoptante;
import aplicacion.Empleados;
import aplicacion.FachadaAplicacion;
import aplicacion.Mascotas;
import aplicacion.Solicitudes;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author alumnogreibd
 */
public class DAOSolicitudes extends AbstractDAO {
    
    public DAOSolicitudes(Connection conexion, aplicacion.FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    // Verificar si una mascota tiene solicitud activa
    public boolean tieneSolicitudActiva(Mascotas mascota) {
        String sql = "SELECT COUNT(*) FROM SolicitarAdopcion WHERE mascota = ? AND aceptada IS NULL";
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setInt(1, mascota.getID());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar solicitud activa: " + e.getMessage());
        }
        return false;
    }
    
    // Insertar nueva solicitud de adopción
    public void insertarSolicitud(Adoptante adoptante, Mascotas mascota) {
        // Primero verificar que no haya solicitud activa
        if (tieneSolicitudActiva(mascota)) {
            FachadaAplicacion.muestraError("Esta mascota ya tiene una solicitud de adopción pendiente",null);
            return;
        }
        
        String sql = "INSERT INTO SolicitarAdopcion (fecha, ID, aceptada, adoptante, mascota, empleado) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        // Generar ID único para la solicitud
        int nuevoId = generarNuevoId();
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setString(1, fechaActual);
            stmt.setInt(2, nuevoId);
            stmt.setNull(3, java.sql.Types.BOOLEAN); // aceptada = NULL (pendiente)
            stmt.setString(4, adoptante.getDni());
            stmt.setInt(5, mascota.getID());
            stmt.setNull(6, java.sql.Types.VARCHAR); // empleado = NULL (sin resolver aún)
            
            stmt.executeUpdate();
            System.out.println("Solicitud de adopción registrada correctamente. ID: " + nuevoId);
            
        } catch (SQLException e) {
            System.out.println("Error al insertar solicitud: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al registrar la solicitud: " + e.getMessage(),null);
        }
    }
    
    // Generar nuevo ID para la solicitud
    private int generarNuevoId() {
        String sql = "SELECT MAX(ID) FROM SolicitarAdopcion";
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            System.out.println("Error al generar ID: " + e.getMessage());
        }
        return 1;
    }
    
    // Obtener solicitudes pendientes (para T18 - Resolver adopción)
    public java.util.List<Solicitudes> getSolicitudesPendientes() {
        java.util.List<Solicitudes> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM SolicitarAdopcion WHERE aceptada IS NULL";
        
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Solicitudes s = new Solicitudes(
                    rs.getString("fecha"),
                    rs.getInt("ID"),
                    null, // aceptada = null
                    null, // adoptante (habría que cargarlo)
                    null, // mascota (habría que cargarla)
                    null  // empleado
                );
                lista.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitudes: " + e.getMessage());
        }
        return lista;
    }
    
    public Solicitudes getSolicitudPorId(int id) {
        String sql = "SELECT * FROM SolicitarAdopcion WHERE ID = ?";
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                // Cargar adoptante y mascota desde la BD
                Adoptante adoptante = cargarAdoptante(rs.getString("adoptante"));
                Mascotas mascota = cargarMascota(rs.getInt("mascota"));

                return new Solicitudes(
                    rs.getString("fecha"),
                    rs.getInt("ID"),
                    null,
                    adoptante,
                    mascota,
                    null
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public void resolverAdopcion(Solicitudes solicitud, boolean aceptada, Empleados empleado) {
        String sql = "UPDATE SolicitarAdopcion SET aceptada = ?, empleado = ? WHERE ID = ?";
        try (PreparedStatement stmt = this.getConexion().prepareStatement(sql)) {
            stmt.setBoolean(1, aceptada);
            stmt.setString(2, empleado.getDni());
            stmt.setInt(3, solicitud.getID());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}