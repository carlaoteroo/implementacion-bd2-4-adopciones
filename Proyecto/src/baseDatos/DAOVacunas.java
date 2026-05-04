/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.Mascotas;
import aplicacion.Vacunas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JDialog;

/**
 *
 * @author alumnogreibd
 */
public class DAOVacunas extends AbstractDAO {
    
    public DAOVacunas (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public void CrearVacuna(String nombre, String Comp, String Dosis_n, String Dosis_a, JDialog Ventana) {
        
        Connection con;
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;
        
        if(!getFachadaAplicacion().esEntero(Dosis_n)){
            FachadaAplicacion.muestraError("Las dosis necesarias deben ser un valor numérico.",Ventana);
            return;
        }
        if(!getFachadaAplicacion().esEntero(Dosis_a)){
            FachadaAplicacion.muestraError("Las dosis almacenadas deben ser un valor numérico.",Ventana);
            return;
        }
        con=this.getConexion();
        String consulta = "SELECT nombre, composicion, dosisNecesarias, dosisAlmacenadas FROM Vacunas WHERE nombre = ?";
        try  {
         stmUsuario=con.prepareStatement(consulta);
         stmUsuario.setString(1, nombre);
         rsUsuario=stmUsuario.executeQuery();
        while (rsUsuario.next())
        {
            FachadaAplicacion.muestraError("Ya existe una Vacuna con ese nombre.",Ventana);
            return;
        }
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally{
            try {if(stmUsuario != null) stmUsuario.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        PreparedStatement stmInsert = null;
        String insertSQL = "INSERT INTO Vacunas (nombre, composicion, dosisNecesarias, dosisAlmacenadas) VALUES (?, ?, ?, ?)";
        
        try  {
            stmInsert = con.prepareStatement(insertSQL);
            stmInsert.setString(1, nombre);
            stmInsert.setString(2, Comp);
            stmInsert.setInt(3, Integer.parseInt(Dosis_n));
            stmInsert.setInt(4, Integer.parseInt(Dosis_a));
            int filas = stmInsert.executeUpdate();
            if(filas > 0){
                
            } else {
                FachadaAplicacion.muestraError("No se pudo crear la vacuna.", Ventana);
            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally {
            try { if(stmInsert != null) stmInsert.close(); } catch(SQLException e){ System.out.println("Imposible cerrar cursores"); }
        }
        
    }

    public boolean Editar_Vacuna(Vacunas vacuna, String Comp, String Dnec, String Dalm, JDialog Ventana) {
        Connection con;
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;
        Boolean act = false;
        
        if(!getFachadaAplicacion().esEntero(Dnec)){
            FachadaAplicacion.muestraError("Las dosis necesarias deben ser un valor numérico.",Ventana);
            return false;
        }
        if(!getFachadaAplicacion().esEntero(Dalm)){
            FachadaAplicacion.muestraError("Las dosis almacenadas deben ser un valor numérico.",Ventana);
            return false;
        }
        con=this.getConexion();
        String consulta = "SELECT nombre, composicion, dosisNecesarias, dosisAlmacenadas FROM Vacunas WHERE nombre = ?";
        try  {
         stmUsuario=con.prepareStatement(consulta);
         stmUsuario.setString(1, vacuna.getNombre());
         rsUsuario=stmUsuario.executeQuery();
        while (rsUsuario.next())
        {
            if(!rsUsuario.getString("composicion").equals(vacuna.getComposicion())){act = true;}
            if(!(rsUsuario.getInt("dosisNecesarias") == vacuna.getDosisNecesarias())){act = true;}
            if(!(rsUsuario.getInt("dosisAlmacenadas") == vacuna.getDosisAlmacenadas())){act = true;}
            if(act){
                vacuna.setComposicion(rsUsuario.getString("composicion"));
                vacuna.setDosisNecesarias(rsUsuario.getInt("dosisNecesarias"));
                vacuna.setDosisAlmacenadas(rsUsuario.getInt("dosisAlmacenadas"));
                FachadaAplicacion.muestraError("La vacuna ya fue editada por otra persona, consulta los cambio antes de realizar esta operacion.",Ventana);
                return false;
            }
        }
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally{
            try {if(stmUsuario != null) stmUsuario.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        PreparedStatement stmUpdate = null;
        String updateSQL = "UPDATE Vacunas SET composicion = ?, dosisNecesarias = ?, dosisAlmacenadas = ? WHERE nombre = ?";
        
        try  {
            stmUpdate = con.prepareStatement(updateSQL);
            stmUpdate.setString(1, Comp);
            stmUpdate.setInt(2, Integer.parseInt(Dnec));
            stmUpdate.setInt(3, Integer.parseInt(Dalm));
            stmUpdate.setString(4, vacuna.getNombre());
            int filas = stmUpdate.executeUpdate();
            if(filas > 0){
                
            } else {
                FachadaAplicacion.muestraError("No existe la vacuna selecionada para la actualizacion.", Ventana);
                return false;
            }
        
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally {
            try { if(stmUpdate != null) stmUpdate.close(); } catch(SQLException e){ System.out.println("Imposible cerrar cursores"); }
        }
        return true;     
    }

    public void EliminarVacuna(Vacunas vacuna, JDialog Ventana) {
        Connection con;
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;
        
        con=this.getConexion();
        String consulta = "SELECT nombre, composicion, dosisNecesarias, dosisAlmacenadas FROM Vacunas WHERE nombre = ?";
        try  {
         stmUsuario=con.prepareStatement(consulta);
         stmUsuario.setString(1, vacuna.getNombre());
         rsUsuario=stmUsuario.executeQuery();
         boolean a = true;
        while (rsUsuario.next())
        {
            a = false;
        }
        if(a){
            FachadaAplicacion.muestraError("No existe la vacuna selecionada para la eliminacion.", Ventana);
            return ;
        }
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally{
            try {if(stmUsuario != null) stmUsuario.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        String deleteSQL = "DELETE FROM Vacunas WHERE nombre = ?";
        PreparedStatement stmDelete = null;
        
        try  {
            stmDelete = con.prepareStatement(deleteSQL);
            stmDelete.setString(1, vacuna.getNombre());
            
            int filas = stmDelete.executeUpdate();
            if(filas > 0){
                
            } else {
                FachadaAplicacion.muestraError("No se encontró la vacuna.", Ventana);
            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(),Ventana);
        }finally {
            try { if(stmDelete != null) stmDelete.close(); } catch(SQLException e){ System.out.println("Imposible cerrar cursores"); }
        }
    }

    public List<Vacunas> BuscarVacunas(String nombre, JDialog Ventana) {
        java.util.List<aplicacion.Vacunas> resultado = new java.util.ArrayList<>();
        String consulta = "SELECT nombre, composicion, dosisNecesarias, dosisAlmacenadas "
                        + "FROM Vacunas WHERE LOWER(nombre) LIKE LOWER(?)";
        try (PreparedStatement stm = this.getConexion().prepareStatement(consulta)) {
            stm.setString(1, "%" + nombre + "%");
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                resultado.add(new aplicacion.Vacunas(
                    rs.getString("nombre"),
                    rs.getString("composicion"),
                    rs.getInt("dosisNecesarias"),
                    rs.getInt("dosisAlmacenadas")
                ));
            }
        } catch (SQLException e) {
            FachadaAplicacion.muestraError(e.getMessage(), Ventana);
        }
        return resultado;
    }

    public void RegistrarVacunacion(String vacuna, String mascota, String dosis, JDialog Ventana) {
        Connection con = this.getConexion();
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;
        boolean existe = false;
        int dosis_alm = 0;
        
        if(!getFachadaAplicacion().esEntero(dosis)){
            FachadaAplicacion.muestraError("Las dosis deben ser un valor numérico.",Ventana);
            return;
        }
        if(!getFachadaAplicacion().esEntero(mascota)){
            FachadaAplicacion.muestraError("Los ID de las mascotas siempre deben ser un valor numérico.",Ventana);
            return;
        }
        // 1. Verificar que la vacuna existe y tiene stock suficiente
        String consulta = "SELECT nombre, dosisAlmacenadas FROM Vacunas WHERE nombre = ?";
        try {
            stmUsuario = con.prepareStatement(consulta);
            stmUsuario.setString(1, vacuna);
            rsUsuario = stmUsuario.executeQuery();
            while (rsUsuario.next()) {
                if (rsUsuario.getInt("dosisAlmacenadas") < Integer.parseInt(dosis)) {
                    FachadaAplicacion.muestraError("No hay en stock las dosis necesarias para la vacunacion", Ventana);
                    return;
                }
                dosis_alm = rsUsuario.getInt("dosisAlmacenadas");
                existe = true;
            }
            if (!existe) {
                FachadaAplicacion.muestraError("No existe la vacuna seleccionada", Ventana);
                return;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(), Ventana);
            return;
        } finally {
            try { if (stmUsuario != null) stmUsuario.close(); } catch (SQLException e) { System.out.println("Imposible cerrar cursores"); }
        }

        // 2. Verificar que la mascota existe
        String consulta2 = "SELECT ID FROM Mascotas WHERE ID = ?";
        PreparedStatement stmConsulta = null;
        existe = false;
        try {
            stmConsulta = con.prepareStatement(consulta2);
            stmConsulta.setInt(1, Integer.parseInt(mascota));
            rsUsuario = stmConsulta.executeQuery();
            while (rsUsuario.next()) {
                existe = true;
            }
            if (!existe) {
                FachadaAplicacion.muestraError("No existe la mascota seleccionada", Ventana);
                return;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(), Ventana);
            return;
        } finally {
            try { if (stmConsulta != null) stmConsulta.close(); } catch (SQLException e) { System.out.println("Imposible cerrar cursores"); }
        }

        // 3. UPDATE de dosis e INSERT de vacunación en una sola transacción atómica.
        // Si el INSERT falla después del UPDATE, el rollback evita que las dosis queden descontadas sin registrar la vacunación
        String Dosis = "UPDATE Vacunas SET dosisAlmacenadas = ? WHERE nombre = ?";
        String Insertar = "INSERT INTO Vacunar (dosis, mascota, vacuna) VALUES (?, ?, ?)";
        PreparedStatement stmDosis = null;
        PreparedStatement stmInsert = null;

        try {
            con.setAutoCommit(false);

            stmDosis = con.prepareStatement(Dosis);
            stmDosis.setInt(1, dosis_alm - Integer.parseInt(dosis));
            stmDosis.setString(2, vacuna);
            int filasDosis = stmDosis.executeUpdate();
            if (filasDosis == 0) {
                FachadaAplicacion.muestraError("Hay un error al intentar actualizar las dosis restantes.", Ventana);
                con.rollback();
                return;
            }

            stmInsert = con.prepareStatement(Insertar);
            stmInsert.setInt(1, Integer.parseInt(dosis));
            stmInsert.setInt(2, Integer.parseInt(mascota));
            stmInsert.setString(3, vacuna);
            int filasInsert = stmInsert.executeUpdate();
            if (filasInsert == 0) {
                FachadaAplicacion.muestraError("No se pudo registrar la vacunación.", Ventana);
                con.rollback();
                return;
            }

            con.commit();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            FachadaAplicacion.muestraError(e.getMessage(), Ventana);
            try { con.rollback(); } catch (SQLException rb) { System.out.println("Error en rollback: " + rb.getMessage()); }
        } finally {
            try { if (stmDosis != null) stmDosis.close(); } catch (SQLException e) { System.out.println("Imposible cerrar cursores"); }
            try { if (stmInsert != null) stmInsert.close(); } catch (SQLException e) { System.out.println("Imposible cerrar cursores"); }
            try { con.setAutoCommit(true); } catch (SQLException e) { System.out.println("Error al restaurar autoCommit"); }
        }
        
    }

    public List<aplicacion.Vacunar> consultarVacunasMascota(Mascotas mascota) {
        List<aplicacion.Vacunar> resultado = new ArrayList<>();
        Connection con = this.getConexion();
        
        // Unimos Vacunar con Vacunas
        String sql = "SELECT v.fecha, v.dosis, va.nombre, va.composicion, va.dosisNecesarias, va.dosisAlmacenadas " + "FROM Vacunar v JOIN Vacunas va ON v.vacuna = va.nombre " + "WHERE v.mascota = ? ORDER BY v.fecha DESC";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setInt(1, mascota.getID());
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                // Creamos el objeto Vacunas auxiliar
                Vacunas v = new Vacunas(rs.getString("nombre"), rs.getString("composicion"), rs.getInt("dosisNecesarias"), rs.getInt("dosisAlmacenadas"));
                // Creamos el objeto Vacunar con la mascota que recibimos por parámetro
                resultado.add(new aplicacion.Vacunar(rs.getString("fecha"), rs.getInt("dosis"), mascota, v));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return resultado;
    }
    
    public List<Vacunas> consultarStockVacunas() {
        List<Vacunas> resultado = new ArrayList<>();
        String sql = "SELECT nombre, composicion, dosisNecesarias, dosisAlmacenadas FROM Vacunas";
        try (PreparedStatement stm = this.getConexion().prepareStatement(sql)) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                resultado.add(new Vacunas(
                    rs.getString("nombre"),
                    rs.getString("composicion"),
                    rs.getInt("dosisNecesarias"),
                    rs.getInt("dosisAlmacenadas")
                ));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return resultado;
    }
    
}
