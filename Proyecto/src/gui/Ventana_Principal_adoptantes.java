/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Customizer.java to edit this template
 */
package gui;

import aplicacion.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class Ventana_Principal_adoptantes extends javax.swing.JDialog  {
    private FachadaGui fgui;
    private Mascotas mascotaSeleccionada;

    /**
     * Creates new Ventana_Principal_adoptantes
     */
    public Ventana_Principal_adoptantes(javax.swing.JDialog parent, boolean modal, FachadaGui fgui) {
        super(parent, modal);
        this.fgui = fgui;
        initComponents();
        
        // Configurar la tabla
        configurarTabla();
        
        // Cargar todas las mascotas disponibles al iniciar
        cargarMascotasDisponibles();
        
        // Configurar selección única en la tabla
        tabla.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
        // Añadir listener para seleccionar mascota de la tabla
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tabla.getSelectedRow();
                if (row >= 0) {
                    cargarMascotaSeleccionada(row);
                }
            }
        });
    }
    
    /**
     * Configura las columnas de la tabla
     */
    private void configurarTabla() {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);
        
        // Asegurar que las columnas tengan los nombres correctos
        tabla.getColumnModel().getColumn(0).setHeaderValue("Nombre");
        tabla.getColumnModel().getColumn(1).setHeaderValue("Raza");
        tabla.getColumnModel().getColumn(2).setHeaderValue("Tipo");
        tabla.getColumnModel().getColumn(3).setHeaderValue("Fecha Nac.");
        tabla.getColumnModel().getColumn(4).setHeaderValue("Cuidado");
        tabla.getColumnModel().getColumn(5).setHeaderValue("Historial Médico");
    }
    
    /**
     * Carga las mascotas disponibles
     */
    private void cargarMascotasDisponibles() {
        cargarMascotas(fgui.buscarMascotasDisponibles(null, null, null, null));
    }
    
    /**
     * Carga las mascotas según los filtros de búsqueda
     */
    private void buscarMascotas() {
        String nombre = texto_nombre.getText().trim();
        String raza = texto_raza.getText().trim();
        String tipo = texto_tipo.getText().trim();
        String fechaNac = testo_fecha.getText().trim(); 
        
        nombre = nombre.isEmpty() ? null : nombre;
        raza = raza.isEmpty() ? null : raza;
        tipo = tipo.isEmpty() ? null : tipo;
        fechaNac = fechaNac.isEmpty() ? null : fechaNac;
        
        List<Mascotas> mascotas = fgui.buscarMascotasDisponibles(nombre, raza, tipo, fechaNac);
        cargarMascotas(mascotas);
        
        if (mascotas.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No se encontraron mascotas con esos criterios",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Carga la lista de mascotas en la tabla
     */
    private void cargarMascotas(List<Mascotas> mascotas) {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);
        
        for (Mascotas m : mascotas) {
            model.addRow(new Object[]{
                m.getNombre(),
                m.getRaza() != null ? m.getRaza() : "",
                m.getTipo(),
                m.getFechaNac(),
                m.getCuidado() != null ? m.getCuidado() : "",
                m.getHistorialMedico() != null ? m.getHistorialMedico() : ""
            });
        }
    }
    
    /**
     * Carga la mascota seleccionada de la tabla
     */
    private void cargarMascotaSeleccionada(int row) {
        String nombre = (String) tabla.getValueAt(row, 0);
        String raza = (String) tabla.getValueAt(row, 1);
        String tipo = (String) tabla.getValueAt(row, 2);
        String fecha = (String) tabla.getValueAt(row, 3);
        
        // Buscar la mascota completa por nombre, raza y tipo
        List<Mascotas> mascotas = fgui.buscarMascotasDisponibles(nombre, raza, tipo, fecha);
        
        for (Mascotas m : mascotas) {
            if (m.getNombre().equals(nombre) && 
                (raza == null || raza.isEmpty() || (m.getRaza() != null && m.getRaza().equals(raza))) &&
                m.getTipo().equals(tipo)) {
                mascotaSeleccionada = m;
                break;
            }
        }
    }
    
    /**
     * Solicita la adopción de la mascota seleccionada
     */
    private void solicitarAdopcion() {
        if (mascotaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, 
                "Primero seleccione una mascota de la tabla",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Usuarios usuarioActual = fgui.getUsuarioActual();
        if (usuarioActual == null || usuarioActual.getTipo() != TipoUsuario.Adoptante) {
            JOptionPane.showMessageDialog(this, 
                "Debe iniciar sesión como adoptante",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verificar si la mascota ya tiene una solicitud pendiente
        if (fgui.mascotaTieneSolicitudActiva(mascotaSeleccionada)) {
            JOptionPane.showMessageDialog(this,
                "Esta mascota ya tiene una solicitud de adopción pendiente.\n" +
                "No se puede solicitar otra hasta que sea resuelta.",
                "Solicitud No Disponible",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de solicitar la adopción de?\n\n" +
            "Nombre: " + mascotaSeleccionada.getNombre() + "\n" +
            "Tipo: " + mascotaSeleccionada.getTipo() + "\n" +
            (mascotaSeleccionada.getRaza() != null && !mascotaSeleccionada.getRaza().isEmpty() ? 
             "Raza: " + mascotaSeleccionada.getRaza() + "\n" : "") +
            "\nSu solicitud quedará pendiente de aprobación por un empleado.",
            "Confirmar Solicitud",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                fgui.solicitarAdopcion((Adoptantes) usuarioActual, mascotaSeleccionada);
                JOptionPane.showMessageDialog(this,
                    "Solicitud de adopción registrada correctamente\n\n" +
                    "La mascota " + mascotaSeleccionada.getNombre() + " está en proceso de adopción.\n" +
                    "Un empleado revisará su solicitud.",
                    "Solicitud Enviada",
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Recargar la tabla (la mascota ya no debe aparecer)
                cargarMascotasDisponibles();
                
                // Limpiar selección
                mascotaSeleccionada = null;
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Error al registrar la solicitud: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Limpia los filtros de búsqueda y recarga todas las mascotas
     */
    private void limpiarBusqueda() {
        texto_nombre.setText("");
        texto_raza.setText("");
        texto_tipo.setText("");
        cargarMascotasDisponibles();
        mascotaSeleccionada = null;
    }
    
    
   

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the FormEditor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        boton_perfil = new javax.swing.JButton();
        boton_buscar = new javax.swing.JButton();
        boton_solicitar = new javax.swing.JButton();
        boton_salir = new javax.swing.JButton();
        texto_raza = new javax.swing.JTextField();
        testo_fecha = new javax.swing.JTextField();
        texto_nombre = new javax.swing.JTextField();
        etiqueta_nombre = new javax.swing.JLabel();
        etiqueta_tipo = new javax.swing.JLabel();
        etiqueta_raza = new javax.swing.JLabel();
        etiqueta_fecha = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        texto_tipo = new javax.swing.JTextField();

        boton_perfil.setText("Perfil");

        boton_buscar.setText("Buscar");

        boton_solicitar.setText("Solicitar Adopción");
        boton_solicitar.addActionListener(this::boton_solicitarActionPerformed);

        boton_salir.setText("Salir");

        texto_nombre.addActionListener(this::texto_nombreActionPerformed);

        etiqueta_nombre.setText("Nombre:");

        etiqueta_tipo.setText("Tipo:");

        etiqueta_raza.setText("Raza:");

        etiqueta_fecha.setText("Fecha:");

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Raza", "Tipo", "FechaNac", "Cuidado", "Historial Médico"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla);

        texto_tipo.addActionListener(this::texto_tipoActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(boton_buscar)
                .addGap(77, 77, 77))
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(boton_solicitar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(boton_perfil)
                        .addGap(18, 18, 18)
                        .addComponent(boton_salir))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 429, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(etiqueta_nombre)
                                    .addComponent(etiqueta_tipo))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(texto_nombre, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(texto_tipo))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(etiqueta_fecha)
                                    .addComponent(etiqueta_raza))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(texto_raza, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                                    .addComponent(testo_fecha))))
                        .addGap(0, 52, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(texto_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiqueta_nombre))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(texto_tipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiqueta_tipo)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(texto_raza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiqueta_raza))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiqueta_fecha)
                            .addComponent(testo_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(boton_buscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boton_salir)
                    .addComponent(boton_perfil)
                    .addComponent(boton_solicitar))
                .addGap(27, 27, 27))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void texto_nombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texto_nombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_texto_nombreActionPerformed

    private void boton_solicitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boton_solicitarActionPerformed
        // Botón "Solicitar Adopción"
        solicitarAdopcion();
    }//GEN-LAST:event_boton_solicitarActionPerformed

    private void texto_tipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_texto_tipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_texto_tipoActionPerformed

    private void boton_buscarActionPerformed(java.awt.event.ActionEvent evt) {
        // Botón "Buscar"
        buscarMascotas();
    }
    
    private void boton_perfilActionPerformed(java.awt.event.ActionEvent evt) {
        // Aquí puedes abrir la ventana de perfil del adoptante
        fgui.abrirPerfil(this, fgui.getUsuarioActual());

    }
    
    private void boton_salirActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton boton_buscar;
    private javax.swing.JButton boton_perfil;
    private javax.swing.JButton boton_salir;
    private javax.swing.JButton boton_solicitar;
    private javax.swing.JLabel etiqueta_fecha;
    private javax.swing.JLabel etiqueta_nombre;
    private javax.swing.JLabel etiqueta_raza;
    private javax.swing.JLabel etiqueta_tipo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField testo_fecha;
    private javax.swing.JTextField texto_nombre;
    private javax.swing.JTextField texto_raza;
    private javax.swing.JTextField texto_tipo;
    // End of variables declaration//GEN-END:variables
}
