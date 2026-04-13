/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import aplicacion.FachadaAplicacion;

/**
 *
 * @author alumnogreibd
 */
public class FachadaBaseDatos {
    private FachadaAplicacion fa;
    private java.sql.Connection conexion;
    private DAOEmpleados daoEmpleados;
    private DAOMascotas daoMascotas;

    public FachadaBaseDatos(FachadaAplicacion fa) {
        Properties configuracion = new Properties();
        this.fa = fa;
        FileInputStream arqConfiguracion;

        try {
            // Intenta leer el archivo de configuración
            arqConfiguracion = new FileInputStream("baseDatos.properties");
            configuracion.load(arqConfiguracion);
            arqConfiguracion.close();

            Properties usuario = new Properties();
            String gestor = configuracion.getProperty("gestor");

            usuario.setProperty("user", configuracion.getProperty("usuario"));
            usuario.setProperty("password", configuracion.getProperty("clave"));
            
            // Crea la conexión usando los datos del archivo .properties
            this.conexion = java.sql.DriverManager.getConnection("jdbc:" + gestor + "://"
                    + configuracion.getProperty("servidor") + ":"
                    + configuracion.getProperty("puerto") + "/"
                    + configuracion.getProperty("baseDatos"),
                    usuario);

            // Inicializa vuestros DAOs
            daoEmpleados = new DAOEmpleados(conexion, fa);
            daoMascotas = new DAOMascotas(conexion, fa);

        } catch (FileNotFoundException f) {
            System.out.println("Archivo de configuración no encontrado: " + f.getMessage());
        } catch (IOException i) {
            System.out.println("Error al leer configuración: " + i.getMessage());
        } catch (java.sql.SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    // Método para validar el login
    public boolean validarUsuario(String idUsuario, String clave) {
        return daoEmpleados.comprobarAutenticacion(idUsuario, clave);
    }
}
