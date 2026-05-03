// baseDatos/DAOSolicitudes.java
package baseDatos;

import aplicacion.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DAOSolicitudes extends AbstractDAO {
    
    private DAOUsuarios daoUsuarios;
    private DAOMascotas daoMascotas;
    
    public DAOSolicitudes(Connection conexion, aplicacion.FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
        
        this.daoUsuarios = new DAOUsuarios(conexion, fa);
        this.daoMascotas = new DAOMascotas(conexion, fa);
    }
    
    /**
     * Obtiene todas las solicitudes de adopción pendientes (aceptada IS NULL)
<<<<<<< HEAD
     * @return 
=======
     * Cargando los datos de Adoptante y Mascota para que la tabla no salga vacía.
>>>>>>> c8f68e4c9b37256519f9663bdc1bad315d14c4a5
     */
    public List<Solicitudes> getSolicitudesPendientes() {
        List<Solicitudes> lista = new ArrayList<>();
        Connection con = this.getConexion();
        
        // JOIN para traer info de adoptante y mascota de una sola vez
        String sql = "SELECT s.*, u.nombre as nomU, u.apellido1 as apeU, m.nombre as nomM " + "FROM SolicitarAdopcion s " + "JOIN usuarios u ON s.adoptante = u.DNI " + "JOIN Mascotas m ON s.mascota = m.ID " + "WHERE s.aceptada IS NULL ORDER BY s.fecha ASC";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Adoptantes adop = new Adoptantes(
                    rs.getString("adoptante"), // dni
                    null, // contrasena
                    rs.getString("nomU"), // nombre
                    rs.getString("apeU"), // apellido1
                    null, // apellido2
                    null, // correo
                    null, // direccion
                    null, // telefono
                    null // fecha
                );

                // Creamos la mascota
                Mascotas masc = new Mascotas();
                masc.setNombre(rs.getString("nomM"));
                
                // Creamos la solicitud vinculando el adoptante y la mascota
                Solicitudes s = new Solicitudes(
                    rs.getString("fecha"),
                    rs.getInt("ID"),
                    null, // aceptada (es NULL porque son pendientes)
                    adop, // el adoptante que acabamos de crear
                    masc, // la mascota que acabamos de crear
                    null // empleado (aún no hay empleado asignado)
                );
                
                lista.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitudes pendientes: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al obtener solicitudes: " + e.getMessage(), null);
        }
        return lista;
    }
    
    /**
     * Obtiene una solicitud por su ID con todos los datos cargados
     * @param id
     * @return 
     */
    public Solicitudes getSolicitudPorId(int id) {
        Connection con = this.getConexion();
        String sql = "SELECT * FROM SolicitarAdopcion WHERE ID = ?";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Cargar adoptante usando DAOUsuarios
                var adoptante = (Adoptantes) daoUsuarios.cargarUsuarioPorDNI(rs.getString("adoptante"));
                // Cargar mascota usando DAOMascotas
                Mascotas mascota = daoMascotas.cargarMascotaPorId(rs.getInt("mascota"));
                
                // Determinar si aceptada es null o tiene valor
                Boolean aceptada = null;
                try {
                    aceptada = rs.getBoolean("aceptada");
                    if (rs.wasNull()) {
                        aceptada = null;
                    }
                } catch (Exception e) {
                    aceptada = null;
                }
                
                return new Solicitudes(
                    rs.getString("fecha"),
                    rs.getInt("ID"),
                    aceptada,
                    adoptante,
                    mascota,
                    null
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener solicitud por ID: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al obtener solicitud: " + e.getMessage(), null);
        }
        return null;
    }
    
    /**
     * Resuelve una adopción (aceptar o rechazar)
     * @param idSolicitud
     * @param aceptada
     * @param dniEmpleado
     */
    public void resolverAdopcion(int idSolicitud, boolean aceptada, String dniEmpleado) {
        Connection con = this.getConexion();
        String sql = "UPDATE SolicitarAdopcion SET aceptada = ?, empleado = ? WHERE ID = ?";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setBoolean(1, aceptada);
            stmt.setString(2, dniEmpleado);
            stmt.setInt(3, idSolicitud);
            stmt.executeUpdate();
            
            String resultado = aceptada ? "ACEPTADA" : "RECHAZADA";
            System.out.println("Solicitud " + idSolicitud + " " + resultado);
            
        } catch (SQLException e) {
            System.out.println("Error al resolver adopción: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al resolver la adopción: " + e.getMessage(), null);
        }
    }
    
    /**
     * Inserta una nueva solicitud de adopción (para T3)
     * @param adoptante
     * @param mascota
     */
    public void insertarSolicitud(Adoptantes adoptante, Mascotas mascota) {
        // Verificar si ya tiene solicitud activa
        if (tieneSolicitudActiva(mascota)) {
            FachadaAplicacion.muestraError("Esta mascota ya tiene una solicitud de adopción pendiente", null);
            return;
        }
        
        Connection con = this.getConexion();
        String sql = "INSERT INTO SolicitarAdopcion (fecha, ID, aceptada, adoptante, mascota, empleado) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        
        int nuevoId = generarNuevoId();
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, fechaActual);
            stmt.setInt(2, nuevoId);
            stmt.setNull(3, java.sql.Types.BOOLEAN);
            stmt.setString(4, adoptante.getDni());
            stmt.setInt(5, mascota.getID());
            stmt.setNull(6, java.sql.Types.VARCHAR);
            
            stmt.executeUpdate();
            System.out.println("Solicitud de adopción creada. ID: " + nuevoId);
            
        } catch (SQLException e) {
            System.out.println("Error al insertar solicitud: " + e.getMessage());
            FachadaAplicacion.muestraError("Error al registrar la solicitud: " + e.getMessage(), null);

        }
    }
    
    /**
     * Verifica si una mascota tiene solicitud activa
     * @param mascota
     * @return 
     */
    public boolean tieneSolicitudActiva(Mascotas mascota) {
        Connection con = this.getConexion();
        String sql = "SELECT COUNT(*) FROM SolicitarAdopcion WHERE mascota = ? AND aceptada IS NULL";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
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
    
    /**
     * Genera un nuevo ID para una solicitud
     */
    private int generarNuevoId() {
        Connection con = this.getConexion();
        String sql = "SELECT MAX(ID) FROM SolicitarAdopcion";
        
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            System.out.println("Error al generar ID: " + e.getMessage());
        }
        return 1;
    }
    
    // Cambio de prueba para forzar commit
}