/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Customizer.java to edit this template
 */
package gui;

import aplicacion.*;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class Ventana_Principal_voluntarios extends javax.swing.JDialog  {
    
    private FachadaGui fgui;
    private Mascotas mascotaSeleccionada;

    public Ventana_Principal_voluntarios(javax.swing.JDialog parent, boolean modal, FachadaGui fgui) {
        super(parent, modal);
        this.fgui = fgui;
        initComponents();
        this.setTitle("Panel de Voluntarios - Centro de Adopción");
        buscarMascotas(); // Carga inicial
    }

    private void initComponents() {
        tabbedPane = new javax.swing.JTabbedPane();
        panelMascotas = new javax.swing.JPanel();
        panelVoluntario = new javax.swing.JPanel();
        
        // Componentes Pestaña Mascotas
        jLabel1 = new javax.swing.JLabel("Nombre:");
        jLabel2 = new javax.swing.JLabel("Raza:");
        jLabel3 = new javax.swing.JLabel("Id:");
        jLabel4 = new javax.swing.JLabel("Tipo:");
        
        txtNombre = new javax.swing.JTextField();
        txtRaza = new javax.swing.JTextField();
        txtId = new javax.swing.JTextField();
        txtTipo = new javax.swing.JTextField();
        
        btnBuscar = new javax.swing.JButton("Buscar");
        btnPerfil = new javax.swing.JButton("Perfil");
        btnSalir = new javax.swing.JButton("Salir");
        
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMascotas = new javax.swing.JTable();

        // Configuración de la tabla (usa el modelo de empleados o uno similar)
        tablaMascotas.setModel(new ModeloTablaPrincipalEmpleados());
        jScrollPane1.setViewportView(tablaMascotas);
        
        javax.swing.GroupLayout layoutMascotas = new javax.swing.GroupLayout(panelMascotas);
        panelMascotas.setLayout(layoutMascotas);
        layoutMascotas.setAutoCreateGaps(true);
        layoutMascotas.setAutoCreateContainerGaps(true);

        layoutMascotas.setHorizontalGroup(
            layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layoutMascotas.createSequentialGroup()
                    .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)
                        .addComponent(jLabel3)
                        .addComponent(jLabel4))
                    .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtNombre)
                        .addComponent(txtRaza)
                        .addComponent(txtId)
                        .addComponent(txtTipo)))
                .addGroup(layoutMascotas.createSequentialGroup()
                    .addComponent(btnBuscar)
                    .addComponent(btnPerfil)
                    .addComponent(btnSalir))
                .addComponent(jScrollPane1)
        );

        layoutMascotas.setVerticalGroup(
            layoutMascotas.createSequentialGroup()
                .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNombre))
                .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtRaza))
                .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtId))
                .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTipo))
                .addGroup(layoutMascotas.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar)
                    .addComponent(btnPerfil)
                    .addComponent(btnSalir))
                .addComponent(jScrollPane1)
        );
        
        javax.swing.GroupLayout layoutVoluntario = new javax.swing.GroupLayout(panelVoluntario);
        panelVoluntario.setLayout(layoutVoluntario);
        layoutVoluntario.setHorizontalGroup(
            layoutVoluntario.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 580, Short.MAX_VALUE)
        );
        layoutVoluntario.setVerticalGroup(
            layoutVoluntario.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 360, Short.MAX_VALUE)
        );

        // Añadir los paneles al tabbedPane
        tabbedPane.addTab("Mascotas", panelMascotas);
        tabbedPane.addTab("Voluntario", panelVoluntario);
        
        // Acciones
        btnBuscar.addActionListener(evt -> buscarMascotas());
        btnSalir.addActionListener(evt -> this.dispose());
        btnPerfil.addActionListener(evt -> abrirPerfilMascota());
        
        tabbedPane.addTab("Mascotas", panelMascotas);
        tabbedPane.addTab("Voluntario", panelVoluntario); // Aquí irían los turnos

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabbedPane, 600, 600, 600)
        );
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabbedPane, 400, 400, 400)
        );

        pack();
    }

    private void buscarMascotas() {
        ModeloTablaPrincipalEmpleados mt = (ModeloTablaPrincipalEmpleados) tablaMascotas.getModel();
        // Reutilizamos la lógica de búsqueda de la fachada
        List<Mascotas> lista = fgui.buscarMascotas(
                txtNombre.getText().trim(), 
                txtRaza.getText().trim(), 
                txtTipo.getText().trim(), 
                txtId.getText().trim()
        );
        mt.setFilas(lista);
    }

    private void abrirPerfilMascota() {
        int fila = tablaMascotas.getSelectedRow();
        if (fila != -1) {
            ModeloTablaPrincipalEmpleados mt = (ModeloTablaPrincipalEmpleados) tablaMascotas.getModel();
            mascotaSeleccionada = mt.obtenerMascota(fila);
            // Abrir ventana de edición/visualización (solo lectura si es necesario)
            Editar_Perfil_Mascota ve = new Editar_Perfil_Mascota(this, true, fgui.getFachadaAplicacion(), mascotaSeleccionada);
            ve.setVisible(true);
        } else {
            FachadaGui.muestraError("Debe seleccionar una mascota", this);
        }
    }

    // Declaración de variables
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JPanel panelMascotas;
    private javax.swing.JPanel panelVoluntario;
    private javax.swing.JTable tablaMascotas;
    private javax.swing.JTextField txtNombre, txtRaza, txtId, txtTipo;
    private javax.swing.JButton btnBuscar, btnPerfil, btnSalir;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    /*
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 622, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 356, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
    */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
