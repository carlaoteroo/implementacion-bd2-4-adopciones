/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Customizer.java to edit this template
 */
package gui;


import aplicacion.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */

public class Gestionar_Adopciones extends javax.swing.JDialog  {
    
    private FachadaGui fgui;
    private Solicitudes solicitudSeleccionada;

    /**
     * Creates new customizer Adopciones
    */
     public Gestionar_Adopciones(javax.swing.JDialog parent, boolean modal, FachadaGui fgui) {
        super(parent, modal);
        this.fgui = fgui;
        initComponents();
        setTitle("Gestionar Adopciones - Solicitudes Pendientes");
        setLocationRelativeTo(null);
        
        // Configurar selección única en la tabla
        tabla_adopciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
        // Añadir listener para la tabla
        tabla_adopciones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla_adopcionesMouseClicked(evt);
            }
        });
        
        // Añadir listener para botón aceptar
        boton_aceptar.addActionListener(this::boton_aceptarActionPerformed);
        
        // Añadir listener para botón salir
        boton_salir.addActionListener(this::boton_salirActionPerformed);
        
        // Cargar solicitudes al abrir
        cargarSolicitudesPendientes();
        
        // Deshabilitar botones hasta seleccionar una solicitud
        boton_aceptar.setEnabled(false);
        boton_rechazar.setEnabled(false);
        texto_adoptante.setEditable(false);
        texto_mascota.setEditable(false);
    }
    
    /**
     * Configura las columnas de la tabla
     */
    private void configurarTabla() {
        DefaultTableModel model = (DefaultTableModel) tabla_adopciones.getModel();
        model.setRowCount(0);
    }
    
    /**
     * Carga las solicitudes pendientes en la tabla
     */
    private void cargarSolicitudesPendientes() {
        DefaultTableModel model = (DefaultTableModel) tabla_adopciones.getModel();
        model.setRowCount(0);

        List<Solicitudes> solicitudes = fgui.obtenerSolicitudesPendientes();

        for (Solicitudes s : solicitudes) {
            // Cargar la solicitud completa para obtener todos los datos
            Solicitudes solicitudCompleta = fgui.obtenerSolicitudPorId(s.getID());

            if (solicitudCompleta != null && solicitudCompleta.getAdoptante() != null && solicitudCompleta.getMascota() != null) {
                Adoptantes a = solicitudCompleta.getAdoptante();
                Mascotas m = solicitudCompleta.getMascota();

                model.addRow(new Object[]{
                    s.getID(),
                    s.getFecha(),
                    a.getNombre() + " " + a.getApellido1(),
                    a.getDni(),
                    m.getNombre(),
                    m.getID()
                });
            } else {
                model.addRow(new Object[]{
                    s.getID(),
                    s.getFecha(),
                    "Cargando...",
                    "Cargando...",
                    "Cargando...",
                    ""
                });
            }
        }

        if (solicitudes.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No hay solicitudes de adopción pendientes",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Carga los datos completos de la solicitud seleccionada
     */
    private void cargarDetalleSolicitud(int idSolicitud) {
        solicitudSeleccionada = fgui.obtenerSolicitudPorId(idSolicitud);
        
        if (solicitudSeleccionada == null) {
            fgui.muestraError("No se pudo cargar la solicitud", this);
            return;
        }
        
        Adoptantes adoptante = solicitudSeleccionada.getAdoptante();
        Mascotas mascota = solicitudSeleccionada.getMascota();
        
        // Mostrar información
        texto_adoptante.setText(adoptante.getNombre() + " " + adoptante.getApellido1() + 
                                " (DNI: " + adoptante.getDni() + ")");
        texto_mascota.setText(mascota.getNombre() + " - " + mascota.getTipo() + 
                              (mascota.getRaza() != null ? " (" + mascota.getRaza() + ")" : ""));
        
        // Actualizar la fila de la tabla con los datos completos
        actualizarFilaTabla(idSolicitud, adoptante, mascota);
        
        // Habilitar botones
        boton_aceptar.setEnabled(true);
        boton_rechazar.setEnabled(true);
    }
    
    /**
     * Actualiza la fila seleccionada con los datos completos
     */
    private void actualizarFilaTabla(int idSolicitud, Adoptantes adoptante, Mascotas mascota) {
        DefaultTableModel model = (DefaultTableModel) tabla_adopciones.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            if ((int) model.getValueAt(i, 0) == idSolicitud) {
                model.setValueAt(adoptante.getNombre() + " " + adoptante.getApellido1(), i, 2);
                model.setValueAt(adoptante.getDni(), i, 3);
                model.setValueAt(mascota.getNombre(), i, 4);
                break;
            }
        }
    }
    
    /**
     * Limpia los campos de detalle
     */
    private void limpiarDetalle() {
        texto_adoptante.setText("");
        texto_mascota.setText("");
        boton_aceptar.setEnabled(false);
        boton_rechazar.setEnabled(false);
        solicitudSeleccionada = null;
    }
    
    /**
     * Refresca la tabla completa
     */
    private void refrescarTabla() {
        cargarSolicitudesPendientes();
        limpiarDetalle();
    }
    
 
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the FormEditor.
     */     
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        boton_buscar = new javax.swing.JButton();
        boton_aceptar = new javax.swing.JButton();
        boton_rechazar = new javax.swing.JButton();
        boton_salir = new javax.swing.JButton();
        etiqueta_adoptante = new javax.swing.JLabel();
        etiqueta_mascota = new javax.swing.JLabel();
        texto_adoptante = new javax.swing.JTextField();
        texto_mascota = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_adopciones = new javax.swing.JTable();

        boton_buscar.setText("Buscar");
        boton_buscar.addActionListener(this::boton_buscarActionPerformed);

        boton_aceptar.setText("Aceptar");
        boton_aceptar.addActionListener(this::boton_aceptarActionPerformed);

        boton_rechazar.setText("Rechazar");
        boton_rechazar.addActionListener(this::boton_rechazarActionPerformed);

        boton_salir.setText("Salir");
        boton_salir.addActionListener(this::boton_salirActionPerformed);

        etiqueta_adoptante.setText("Adoptante:");

        etiqueta_mascota.setText("Mascota:");

        tabla_adopciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Fecha", "Adoptante", "DNI", "Mascota", "ID Mascota"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla_adopciones);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(etiqueta_adoptante)
                                .addGap(18, 18, 18)
                                .addComponent(texto_adoptante, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(etiqueta_mascota)
                                .addGap(18, 18, 18)
                                .addComponent(texto_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(191, 191, 191)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(boton_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(boton_rechazar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(boton_aceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(boton_salir, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(etiqueta_mascota)
                    .addComponent(etiqueta_adoptante)
                    .addComponent(texto_adoptante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(texto_mascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(boton_buscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boton_rechazar)
                    .addComponent(boton_aceptar)
                    .addComponent(boton_salir))
                .addGap(55, 55, 55))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void boton_buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton_buscarActionPerformed
        refrescarTabla();
    }//GEN-LAST:event_boton_buscarActionPerformed

    private void boton_rechazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton_rechazarActionPerformed
         if (solicitudSeleccionada == null) {
            fgui.muestraError("Debe seleccionar una solicitud", this);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de RECHAZAR esta adopción?\n\n" +
            "Adoptante: " + texto_adoptante.getText() + "\n" +
            "Mascota: " + texto_mascota.getText(),
            "Confirmar Rechazo",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            fgui.rechazarAdopcion(solicitudSeleccionada.getID());
            JOptionPane.showMessageDialog(this, 
                "✗ Adopción rechazada",
                "Adopción Rechazada",
                JOptionPane.INFORMATION_MESSAGE);
            refrescarTabla();
        }
    }//GEN-LAST:event_boton_rechazarActionPerformed

    private void boton_aceptarActionPerformed(java.awt.event.ActionEvent evt) {
        if (solicitudSeleccionada == null) {
            fgui.muestraError("Debe seleccionar una solicitud", this);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de ACEPTAR esta adopción?\n\n" +
            "Adoptante: " + texto_adoptante.getText() + "\n" +
            "Mascota: " + texto_mascota.getText(),
            "Confirmar Aceptación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            fgui.aceptarAdopcion(solicitudSeleccionada.getID());
            JOptionPane.showMessageDialog(this, 
                "✓ Adopción aceptada correctamente",
                "Adopción Aceptada",
                JOptionPane.INFORMATION_MESSAGE);
            refrescarTabla();
        }
    }
    
    private void boton_salirActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }
    
    private void tabla_adopcionesMouseClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = tabla_adopciones.getSelectedRow();
        if (selectedRow >= 0) {
            int idSolicitud = (int) tabla_adopciones.getValueAt(selectedRow, 0);
            cargarDetalleSolicitud(idSolicitud);
        }
    }

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton boton_aceptar;
    private javax.swing.JButton boton_buscar;
    private javax.swing.JButton boton_rechazar;
    private javax.swing.JButton boton_salir;
    private javax.swing.JLabel etiqueta_adoptante;
    private javax.swing.JLabel etiqueta_mascota;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabla_adopciones;
    private javax.swing.JTextField texto_adoptante;
    private javax.swing.JTextField texto_mascota;
    // End of variables declaration//GEN-END:variables
}

