/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.Mascotas;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOMascotas extends AbstractDAO {

    public DAOMascotas(java.sql.Connection conexion, aplicacion.FachadaAplicacion fa) {
        this.setConexion(conexion);
        this.setFachadaAplicacion(fa);
    }

    // T2 - Dar de alta una mascota
    public boolean insertarMascota(Mascotas m) {
        String sql = "INSERT INTO Mascotas (nombre, cuidado, fechaNacimiento, tipo, raza, historialMedico) " + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getCuidado());
            ps.setString(3, m.getFechaNac());
            ps.setString(4, m.getTipo());
            ps.setString(5, m.getRaza());
            ps.setString(6, m.getHistorialMedico());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
            return false;
        }
    }

    // T17 - Eliminar mascota
    public boolean eliminarMascota(int id) {
        String sql = "DELETE FROM Mascotas WHERE ID = ?";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
            return false;
        }
    }

    // T5 - Editar mascota
    public boolean actualizarMascota(Mascotas m) {
        String sql = "UPDATE Mascotas SET nombre=?, cuidado=?, fechaNacimiento=?, tipo=?, raza=?, historialMedico=? " + "WHERE ID=?";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getCuidado());
            ps.setString(3, m.getFechaNac());
            ps.setString(4, m.getTipo());
            ps.setString(5, m.getRaza());
            ps.setString(6, m.getHistorialMedico());
            ps.setInt(7, m.getID());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
            return false;
        }
    }

    // Obtener mascota por ID
    public Mascotas obtenerMascotaPorID(int id) {
        String sql = "SELECT * FROM Mascotas WHERE ID = ?";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Mascotas m = new Mascotas(
                    rs.getInt("ID"),
                    rs.getString("nombre"),
                    rs.getString("cuidado"),
                    rs.getString("fechaNacimiento"),
                    rs.getString("tipo"),
                    rs.getString("raza"),
                    rs.getString("historialMedico")
                );
                rs.close();
                ps.close();
                return m;
            }
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }
        return null;
    }

    // T8 - Buscar mascotas con filtros (consulta compleja)
    public List<Mascotas> buscarMascotas(String nombre, String raza, String tipo, String id) {
        List<Mascotas> resultado = new ArrayList<>();
        String sql = "SELECT * FROM Mascotas WHERE " + "(?::text IS NULL OR LOWER(nombre) LIKE LOWER(?)) AND " + "(?::text IS NULL OR LOWER(raza) LIKE LOWER(?)) AND " + "(?::text IS NULL OR LOWER(tipo) LIKE LOWER(?)) AND " + "(?::int IS NULL OR ID = ?::int)";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            String n = (nombre == null || nombre.isEmpty()) ? null : "%" + nombre + "%";
            String r = (raza == null || raza.isEmpty()) ? null : "%" + raza + "%";
            String t = (tipo == null || tipo.isEmpty()) ? null : "%" + tipo + "%";
            String i = (id == null || id.isEmpty()) ? null : id;
            ps.setString(1, n); ps.setString(2, n);
            ps.setString(3, r); ps.setString(4, r);
            ps.setString(5, t); ps.setString(6, t);
            ps.setString(7, i); ps.setString(8, i);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                resultado.add(new Mascotas(
                    rs.getInt("ID"),
                    rs.getString("nombre"),
                    rs.getString("cuidado"),
                    rs.getString("fechaNacimiento"),
                    rs.getString("tipo"),
                    rs.getString("raza"),
                    rs.getString("historialMedico")
                ));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }
        return resultado;
    }

    // T8 - Solo mascotas disponibles (para adoptantes)
    public List<Mascotas> buscarMascotasDisponibles(String nombre, String raza, String tipo) {
        List<Mascotas> resultado = new ArrayList<>();
        String sql = "SELECT m.* FROM Mascotas m " + "WHERE m.ID NOT IN (SELECT mascota FROM SolicitarAdopcion WHERE aceptada = false) " + "AND (?::text IS NULL OR LOWER(m.nombre) LIKE LOWER(?)) " + "AND (?::text IS NULL OR LOWER(m.raza) LIKE LOWER(?)) " + "AND (?::text IS NULL OR LOWER(m.tipo) LIKE LOWER(?))";
        try {
            PreparedStatement ps = this.getConexion().prepareStatement(sql);
            String n = (nombre == null || nombre.isEmpty()) ? null : "%" + nombre + "%";
            String r = (raza == null || raza.isEmpty()) ? null : "%" + raza + "%";
            String t = (tipo == null || tipo.isEmpty()) ? null : "%" + tipo + "%";
            ps.setString(1, n); ps.setString(2, n);
            ps.setString(3, r); ps.setString(4, r);
            ps.setString(5, t); ps.setString(6, t);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                resultado.add(new Mascotas(
                    rs.getInt("ID"),
                    rs.getString("nombre"),
                    rs.getString("cuidado"),
                    rs.getString("fechaNacimiento"),
                    rs.getString("tipo"),
                    rs.getString("raza"),
                    rs.getString("historialMedico")
                ));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }
        return resultado;
    }
}