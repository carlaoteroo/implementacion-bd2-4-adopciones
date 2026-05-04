/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Customizer.java to edit this template
 */
package gui;

import aplicacion.Empleados;

/**
 *
 * @author alumnogreibd
 */
public class Perfil extends javax.swing.JDialog  {
    
    private FachadaGui fgui;
    private boolean datosModificados = false;

    /**
     * Creates new customizer Perfil
     */
    public Perfil(javax.swing.JDialog parent, boolean modal, FachadaGui fgui) {
        super(parent, modal);
        this.fgui = fgui;
        initComponents();
        setTitle("Perfil");
        pack();
        setLocationRelativeTo(null);
        cargarDatos();
        agregarListeners();
    }
    
    private void cargarDatos() {
        aplicacion.Usuarios us = fgui.getUsuarioActual();
        txtNombre.setText(us.getNombre());
        txtDNI.setText(us.getDni());
        txtDNI.setEditable(false);
        txtCorreo.setText(us.getCorreo() != null ? us.getCorreo() : "");
        txtTlf.setText(us.getTelefono() != null ? us.getTelefono() : "");
        txtFechaNac.setText(us.getFecha() != null ? us.getFecha() : "");
        txtDir.setText(us.getDireccion() != null ? us.getDireccion() : "");
    }

    
    private void agregarListeners() {
        // Add listeners to detect when data is modified
        java.awt.event.KeyListener listener = new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                datosModificados = true;
            }
        };
        
        txtNombre.addKeyListener(listener);
        txtCorreo.addKeyListener(listener);
        txtTlf.addKeyListener(listener);
        txtDir.addKeyListener(listener);
    }
    
    private void guardarCambios() {
        if (!datosModificados) {
            this.dispose();
            return;
        }
        
        // Validate data
        if (!validarDatos()) {
            return;
        }
        
        // Get current user and create updated version
        aplicacion.Usuarios usuarioActual = fgui.getUsuarioActual();
        
        // Create updated user based on type
        aplicacion.Usuarios usuarioActualizado = null;
        
        String nombre = txtNombre.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTlf.getText().trim();
        String direccion = txtDir.getText().trim();
        
        if (usuarioActual instanceof aplicacion.Adoptantes) {
            usuarioActualizado = new aplicacion.Adoptantes(
                usuarioActual.getDni(),
                usuarioActual.getContrasena(),
                nombre,
                usuarioActual.getApellido1(),
                usuarioActual.getApellido2(),
                correo,
                direccion,
                telefono,
                usuarioActual.getFecha()
            );
        } else if (usuarioActual instanceof aplicacion.Voluntarios) {
            usuarioActualizado = new aplicacion.Voluntarios(
                usuarioActual.getDni(),
                usuarioActual.getContrasena(),
                nombre,
                usuarioActual.getApellido1(),
                usuarioActual.getApellido2(),
                correo,
                direccion,
                telefono,
                usuarioActual.getFecha()
            );
        } else if (usuarioActual instanceof aplicacion.Empleados) {
            aplicacion.Empleados emp = (aplicacion.Empleados) usuarioActual;
            usuarioActualizado = new aplicacion.Empleados(
                usuarioActual.getDni(),
                usuarioActual.getContrasena(),
                nombre,
                usuarioActual.getApellido1(),
                usuarioActual.getApellido2(),
                correo,
                direccion,
                telefono,
                usuarioActual.getFecha(),
                emp.getSueldo(),
                emp.isGerente()
            );
        }
        
        if (usuarioActualizado != null) {
            fgui.actualizarPerfil(usuarioActualizado);
            FachadaGui.muestraError("Perfil actualizado correctamente", this);
        }
        
        this.dispose();
    }
    
    private boolean validarDatos() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            FachadaGui.muestraError("El nombre no puede estar vacío", this);
            return false;
        }
        
        String correo = txtCorreo.getText().trim();
        if (!correo.isEmpty() && !correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            FachadaGui.muestraError("El correo electrónico no es válido", this);
            return false;
        }
        
        String telefono = txtTlf.getText().trim();
        if (!telefono.isEmpty() && !telefono.matches("^[0-9]{9,15}$")) {
            FachadaGui.muestraError("El teléfono debe contener solo números (9-15 dígitos)", this);
            return false;
        }
        
        return true;
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the FormEditor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblDNI = new javax.swing.JLabel();
        txtDNI = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblTlf = new javax.swing.JLabel();
        txtTlf = new javax.swing.JTextField();
        lblFechaNac = new javax.swing.JLabel();
        txtFechaNac = new javax.swing.JTextField();
        lblDir = new javax.swing.JLabel();
        txtDir = new javax.swing.JTextField();
        Salir = new javax.swing.JButton();
        Aceptar = new javax.swing.JButton();
        btnCambiarCont = new javax.swing.JButton();

        lblNombre.setText("Nombre:");

        lblDNI.setText("DNI:");

        lblCorreo.setText("Correo:");

        lblTlf.setText("Teléfono:");

        lblFechaNac.setText("Fecha nacimiento:");

        lblDir.setText("Dirección: ");

        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);

        Aceptar.setText("Aceptar");
        Aceptar.addActionListener(this::AceptarActionPerformed);

        btnCambiarCont.setText("Cambiar contraseña");
        btnCambiarCont.addActionListener(this::btnCambiarContActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCorreo)
                            .addComponent(lblDNI)
                            .addComponent(lblNombre))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNombre)
                            .addComponent(txtDNI)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTlf)
                                .addGap(18, 18, 18)
                                .addComponent(txtTlf, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblFechaNac)
                                    .addComponent(lblDir))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFechaNac)
                                    .addComponent(txtDir, javax.swing.GroupLayout.DEFAULT_SIZE, 149, Short.MAX_VALUE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnCambiarCont, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(39, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Aceptar)
                .addGap(28, 28, 28)
                .addComponent(Salir)
                .addGap(31, 31, 31))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTlf)
                        .addComponent(txtTlf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblNombre))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDNI)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFechaNac)
                        .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorreo)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDir)
                    .addComponent(txtDir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Salir)
                    .addComponent(Aceptar)
                    .addComponent(btnCambiarCont))
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        if (datosModificados) {
            // Optional: Ask for confirmation
            int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
                "¿Desea salir sin guardar los cambios?", 
                "Confirmar salida", 
                javax.swing.JOptionPane.YES_NO_OPTION);
            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                this.dispose();
            }
        } else {
            this.dispose();
        }
    }//GEN-LAST:event_SalirActionPerformed

    private void AceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AceptarActionPerformed
        guardarCambios();
    }//GEN-LAST:event_AceptarActionPerformed

    private void btnCambiarContActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarContActionPerformed
        Cambiar_Contrasenha va = new Cambiar_Contrasenha((java.awt.Frame)null, true, fgui.getFachadaAplicacion());
        va.pack();
        va.setLocationRelativeTo(null);
        va.setVisible(true);
    }//GEN-LAST:event_btnCambiarContActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Aceptar;
    private javax.swing.JButton Salir;
    private javax.swing.JButton btnCambiarCont;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDNI;
    private javax.swing.JLabel lblDir;
    private javax.swing.JLabel lblFechaNac;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTlf;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtDir;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTlf;
    // End of variables declaration//GEN-END:variables
}
