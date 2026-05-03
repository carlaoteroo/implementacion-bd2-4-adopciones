package baseDatos;

import aplicacion.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOMascotas extends AbstractDAO {

    public DAOMascotas(java.sql.Connection conexion, aplicacion.FachadaAplicacion fa) {
        this.setConexion(conexion);
        this.setFachadaAplicacion(fa);
    }

    // T10 - Visualizar todas las mascotas
    public List<Mascotas> obtenerMascotas() {
        List<Mascotas> resultado = new ArrayList<>();
        String sql = "SELECT * FROM Mascotas ORDER BY ID ASC";
        
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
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
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
        return resultado;
    }

    // T2 - Dar de alta una mascota
    public boolean insertarMascota(Mascotas m) {
        String sql = "INSERT INTO Mascotas (nombre, cuidado, fechaNacimiento, tipo, raza, historialMedico) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getCuidado());
            ps.setString(3, m.getFechaNac());
            ps.setString(4, m.getTipo());
            ps.setString(5, m.getRaza());
            ps.setString(6, m.getHistorialMedico());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
            return false;
        }
    }

    // T17 - Eliminar mascota
    public boolean eliminarMascota(int id) {
        String sql = "DELETE FROM Mascotas WHERE ID = ?";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
            return false;
        }
    }

    // T5 - Editar mascota
    public boolean actualizarMascota(Mascotas m) {
        String sql = "UPDATE Mascotas SET nombre=?, cuidado=?, fechaNacimiento=?, tipo=?, raza=?, historialMedico=? "
                   + "WHERE ID=?";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getCuidado());
            ps.setString(3, m.getFechaNac());
            ps.setString(4, m.getTipo());
            ps.setString(5, m.getRaza());
            ps.setString(6, m.getHistorialMedico());
            ps.setInt(7, m.getID());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
            return false;
        }
    }

    // Obtener mascota por ID
    public Mascotas obtenerMascotaPorID(int id) {
        String sql = "SELECT * FROM Mascotas WHERE ID = ?";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Mascotas(
                        rs.getInt("ID"),
                        rs.getString("nombre"),
                        rs.getString("cuidado"),
                        rs.getString("fechaNacimiento"),
                        rs.getString("tipo"),
                        rs.getString("raza"),
                        rs.getString("historialMedico")
                    );
                }
            }
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
        return null;
    }

    // Alias para compatibilidad
    public Mascotas cargarMascotaPorId(int id) {
        return obtenerMascotaPorID(id);
    }

    // T8 - Buscar mascotas con filtros (consulta compleja)
    public List<Mascotas> buscarMascotas(String nombre, String raza, String tipo, String id) {
        List<Mascotas> resultado = new ArrayList<>();
        String sql = "SELECT * FROM Mascotas WHERE "
                   + "(?::text IS NULL OR LOWER(nombre) LIKE LOWER(?)) AND "
                   + "(?::text IS NULL OR LOWER(raza) LIKE LOWER(?)) AND "
                   + "(?::text IS NULL OR LOWER(tipo) LIKE LOWER(?)) AND "
                   + "(?::int IS NULL OR ID = ?::int)";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            String n = (nombre == null || nombre.isEmpty()) ? null : "%" + nombre + "%";
            String r = (raza == null || raza.isEmpty()) ? null : "%" + raza + "%";
            String t = (tipo == null || tipo.isEmpty()) ? null : "%" + tipo + "%";
            String i = (id == null || id.isEmpty()) ? null : id;
            ps.setString(1, n); ps.setString(2, n);
            ps.setString(3, r); ps.setString(4, r);
            ps.setString(5, t); ps.setString(6, t);
            ps.setString(7, i); ps.setString(8, i);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
        return resultado;
    }

    public List<Mascotas> buscarMascotasDisponibles(String nombre, String raza, String tipo, String fechaNac) {
        List<Mascotas> resultado = new ArrayList<>();
        String sql = "SELECT m.* FROM Mascotas m "
                   + "WHERE m.ID NOT IN "
                   + "(SELECT mascota FROM SolicitarAdopcion WHERE aceptada = false) "
                   + "AND (?::text IS NULL OR LOWER(m.nombre) LIKE LOWER(?)) "
                   + "AND (?::text IS NULL OR LOWER(m.raza) LIKE LOWER(?)) "
                   + "AND (?::text IS NULL OR LOWER(m.tipo) LIKE LOWER(?))"
                   + "AND (?::date IS NULL OR m.fechaNacimiento = ?::date)";
        try (PreparedStatement ps = this.getConexion().prepareStatement(sql)) {
            String n = (nombre == null || nombre.isEmpty()) ? null : "%" + nombre + "%";
            String r = (raza == null || raza.isEmpty()) ? null : "%" + raza + "%";
            String t = (tipo == null || tipo.isEmpty()) ? null : "%" + tipo + "%";
            java.sql.Date fechaSQL = null;
            // Convertir la fecha
            if (fechaNac != null && !fechaNac.isEmpty()) {
                try {
                    // Intentar diferentes formatos de fecha
                    java.text.SimpleDateFormat formato1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
                    java.text.SimpleDateFormat formato2 = new java.text.SimpleDateFormat("yyyy-MM-dd");
                    java.util.Date fechaUtil = null;

                    if (fechaNac.contains("/")) {
                        fechaUtil = formato1.parse(fechaNac);
                    } else {
                        fechaUtil = formato2.parse(fechaNac);
                    }
                    fechaSQL = new java.sql.Date(fechaUtil.getTime());
                } catch (java.text.ParseException e) {
                    System.err.println("Error al parsear la fecha: " + fechaNac);
                    fechaSQL = null;
                }
            }

            
            ps.setString(1, n); ps.setString(2, n);
            ps.setString(3, r); ps.setString(4, r);
            ps.setString(5, t); ps.setString(6, t);
            
            if (fechaSQL != null) {
                ps.setDate(7, fechaSQL);
                ps.setDate(8, fechaSQL);
            } else {
                ps.setNull(7, java.sql.Types.DATE);
                ps.setNull(8, java.sql.Types.DATE);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
        return resultado;
    }
    
    public List<String> obtenerTiposMascotas() {
        List<String> resultado = new ArrayList<>();
        String sql = "SELECT DISTINCT tipo FROM Mascotas"; 
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                resultado.add(rs.getString("tipo"));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return resultado;
    }

    public List<String> obtenerRazasPorTipo(String tipo) {
        List<String> resultado = new ArrayList<>();
        String sql = "SELECT DISTINCT raza FROM Mascotas WHERE tipo = ?"; 
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            stm.setString(1, tipo);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                resultado.add(rs.getString("raza"));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return resultado;
    }
    
    public void insertarTipoMascota(String nombre) {
        String sql = "INSERT INTO TiposMascotas (nombre) VALUES (?)";
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            stm.setString(1, nombre);
            stm.executeUpdate();
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
    }

    public void insertarRaza(String nombre, String tipo) {
        String sql = "INSERT INTO Razas (nombre, tipo) VALUES (?, ?)";
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            stm.setString(1, nombre);
            stm.setString(2, tipo);
            stm.executeUpdate();
        } catch (SQLException e) {
            aplicacion.FachadaAplicacion.muestraError(e.getMessage(), null);
        }
    }
}
