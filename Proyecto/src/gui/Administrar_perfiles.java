/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Customizer.java to edit this template
 */
package gui;

import aplicacion.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author alumnogreibd
 */
public class Administrar_perfiles extends javax.swing.JDialog {
    private FachadaGui fgui;
    private Usuarios usuarioSeleccionado;
    
    /**
     * Creates new customizer Administrar_perfiles
     */
    public Administrar_perfiles(javax.swing.JDialog parent, boolean modal, FachadaGui fgui) {
        super(parent, modal);
        this.fgui = fgui;
        this.usuarioSeleccionado = null;
        initComponents();
        setTitle("Administrar Perfiles");
        setLocationRelativeTo(null);
        
        // Configurar la tabla
        configurarTabla();
        
        // Configurar selección única en la tabla
        tabla.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        
        // Añadir listener para seleccionar usuario de la tabla
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMouseClicked(evt);
            }
        });
        
        // Configurar combo box de tipos
        configurarComboBoxTipo();
        
        // Cargar todos los usuarios al iniciar
        cargarUsuarios();
        
        // Limpiar campos al inicio
        limpiarCampos();
        
        // Deshabilitar botones de edición/borrado hasta seleccionar
        boton_editar.setEnabled(false);
        boton_borrar.setEnabled(false);
        
        // Ocultar campo sueldo por defecto (solo visible para empleados)
        etiqueta_sueldo.setVisible(false);
        texto_sueldo.setVisible(false);
        
    }
    
    /**
     * Configura las columnas de la tabla
     */
    private void configurarTabla() {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);
    }
    
    /**
     * Configura el combo box de tipos de usuario
     */
    private void configurarComboBoxTipo() {
        String[] tipos = {"Empleado", "Adoptante", "Voluntario", "Gerente"};
        
        javax.swing.JComboBox<String> combo = (javax.swing.JComboBox<String>) caja_tipo;
        combo.setModel(new DefaultComboBoxModel<>(tipos));
        combo.addActionListener(e -> actualizarVisibilidadCampos());
    }
    
    /**
     * Obtiene el tipo seleccionado del campo tipo
     */
    private String getTipoSeleccionado() {
        javax.swing.JComboBox<String> combo = (javax.swing.JComboBox<String>) caja_tipo;
        return (String) combo.getSelectedItem();
    }
    
    /**
     * Actualiza la visibilidad de campos según el tipo seleccionado
     */
    private void actualizarVisibilidadCampos() {
        String tipo = getTipoSeleccionado();
        boolean esEmpleado = tipo != null && tipo.equalsIgnoreCase("Empleado");
        
        etiqueta_sueldo.setVisible(esEmpleado);
        texto_sueldo.setVisible(esEmpleado);
        
        if (!esEmpleado) {
            texto_sueldo.setText("");
        }
    }
    
    /**
     * Carga todos los usuarios en la tabla
     */
    private void cargarUsuarios() {
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);
        
        List<Usuarios> usuarios = fgui.obtenerTodosLosUsuarios();
        
        for (Usuarios u : usuarios) {
            String tipo = "";
            String sueldoStr = "";
            
            if (u instanceof Empleados) {
                Empleados e = (Empleados) u;
                tipo = e.isGerente() ? "Gerente" : "Empleado";
                sueldoStr = String.valueOf(e.getSueldo());
            } else if (u instanceof Adoptantes) {
                tipo = "Adoptante";
                sueldoStr = "-";
            } else if (u instanceof Voluntarios) {
                tipo = "Voluntario";
                sueldoStr = "-";
            }
            
            model.addRow(new Object[]{
                u.getDni(),
                u.getNombre()+ u.getApellido1() + u.getApellido2(),
                u.getDireccion() != null ? u.getDireccion() : "",
                u.getTelefono() != null ? u.getTelefono() : "",
                u.getCorreo(),
                tipo,
                u.getFecha(),
                sueldoStr
            });
        }
    }
    
    /**
     * Limpia todos los campos del formulario
     */
    private void limpiarCampos() {
        texto_dni.setText("");
        texto_constrasena.setText("");
        texto_nombre.setText("");
        texto_apellido1.setText("");
        texto_apellido2.setText("");
        texto_correo.setText("");
        texto_direccion.setText("");
        texto_telefono.setText("");
        texto_fecha.setText("");
        texto_sueldo.setText("");
        javax.swing.JComboBox<String> combo = (javax.swing.JComboBox<String>) caja_tipo;
        combo.setSelectedIndex(0);
        
        usuarioSeleccionado = null;
        boton_editar.setEnabled(false);
        boton_borrar.setEnabled(false);
        etiqueta_sueldo.setVisible(false);
        texto_sueldo.setVisible(false);
    }
    
    /**
     * Valida los campos del formulario para un nuevo empleado
     */
    private boolean validarCamposEmpleado() {
        if (texto_dni.getText().trim().isEmpty()) {
            FachadaAplicacion.muestraError("El DNI no puede estar vacío", this);
            texto_dni.requestFocus();
            return false;
        }
        
        if (texto_constrasena.getText().trim().isEmpty()) {
            FachadaAplicacion.muestraError("La contraseña no puede estar vacía", this);
            texto_constrasena.requestFocus();
            return false;
        }
        
        if (texto_nombre.getText().trim().isEmpty()) {
            FachadaAplicacion.muestraError("El nombre no puede estar vacío", this);
            texto_nombre.requestFocus();
            return false;
        }
        
        if (texto_correo.getText().trim().isEmpty()) {
            FachadaAplicacion.muestraError("El correo no puede estar vacío", this);
            texto_correo.requestFocus();
            return false;
        }
        
        if (texto_fecha.getText().trim().isEmpty()) {
            FachadaAplicacion.muestraError("La fecha de nacimiento no puede estar vacía", this);
            texto_fecha.requestFocus();
            return false;
        }
        
        // Validar fecha
        if (!fgui.getFachadaAplicacion().esFechaValida(texto_fecha.getText().trim(), this)) {
            texto_fecha.requestFocus();
            return false;
        }
        
        // Validar sueldo si es empleado
        String tipo = getTipoSeleccionado();
        if (tipo.equalsIgnoreCase("Empleado")) {
            if (texto_sueldo.getText().trim().isEmpty()) {
                FachadaAplicacion.muestraError("El sueldo no puede estar vacío", this);
                texto_sueldo.requestFocus();
                return false;
            }
            
            try {
                int sueldo = Integer.parseInt(texto_sueldo.getText().trim());
                if (sueldo < 0) {
                    FachadaAplicacion.muestraError("El sueldo no puede ser negativo", this);
                    texto_sueldo.requestFocus();
                    return false;
                }
            } catch (NumberFormatException e) {
                FachadaAplicacion.muestraError("El sueldo debe ser un número válido", this);
                texto_sueldo.requestFocus();
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Crea un nuevo empleado
     */
    private void crearEmpleado() {
        if (!validarCamposEmpleado()) {
            return;
        }
        
        try {
            String dni = texto_dni.getText().trim();
            String contrasena = texto_constrasena.getText().trim();
            String nombre = texto_nombre.getText().trim();
            String apellido1 = texto_apellido1.getText().trim();
            String apellido2 = texto_apellido2.getText().trim();
            String correo = texto_correo.getText().trim();
            String direccion = texto_direccion.getText().trim();
            String telefono = texto_telefono.getText().trim();
            String fecha = texto_fecha.getText().trim();
            int sueldo = Integer.parseInt(texto_sueldo.getText().trim());
            
            String tipo = getTipoSeleccionado();
            boolean esGerente = false;
            
            // Preguntar si es gerente (solo si es empleado)
            if (tipo.equalsIgnoreCase("Gerente")) {
                sueldo = Integer.parseInt(texto_sueldo.getText().trim());
                esGerente =  true;
            } else {
                FachadaAplicacion.muestraError("Solo se pueden registrar empleados desde esta ventana.\n" +
                    "Para registrar adoptantes o voluntarios use la ventana de autenticación.", this);
                return;
            }
            
            // Crear el empleado a través de la fachada
            fgui.nuevoEmpleado(dni, contrasena, nombre, apellido1, apellido2, 
                              correo, direccion, telefono, fecha, sueldo, esGerente);
            
            // Limpiar campos y recargar tabla
            limpiarCampos();
            cargarUsuarios();
            
        } catch (Exception e) {
            FachadaAplicacion.muestraError("Error al registrar empleado: " + e.getMessage(), this);
        }
    }
    
    /**
     * Edita el usuario seleccionado
     */
    private void editarUsuario() {
        if (usuarioSeleccionado == null) {
            FachadaAplicacion.muestraError("Debe seleccionar un usuario para editar", this);
            return;
        }
        
        fgui.editarUsuario(usuarioSeleccionado);
        FachadaAplicacion.muestraError("Funcionalidad en desarrollo", this);
    }
    
    /**
     * Borra el usuario seleccionado
     */
    private void borrarUsuario() {
        if (usuarioSeleccionado == null) {
            FachadaAplicacion.muestraError("Debe seleccionar un usuario para eliminar", this);
            return;
        }

        try {
            fgui.getFachadaAplicacion().eliminarUsuario(usuarioSeleccionado.getDni());
            limpiarCampos();
            cargarUsuarios();
        } catch (Exception e) {
            FachadaAplicacion.muestraError("Error al eliminar usuario: " + e.getMessage(), this);
        }

    }
    
    /**
     * Maneja la selección de un usuario en la tabla
     */
    private void tablaMouseClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = tabla.getSelectedRow();
        if (selectedRow >= 0) {
            boton_editar.setEnabled(true);
            boton_borrar.setEnabled(true);
            
            // Cargar datos del usuario seleccionado en los campos
            String dni = (String) tabla.getValueAt(selectedRow, 0);
            List<Usuarios> usuarios = fgui.obtenerTodosLosUsuarios();
            
            for (Usuarios u : usuarios) {
                if (u.getDni().equals(dni)) {
                    usuarioSeleccionado = u;
                    texto_dni.setText(u.getDni());
                    texto_nombre.setText(u.getNombre());
                    texto_apellido1.setText(u.getApellido1());
                    texto_apellido2.setText(u.getApellido2());
                    texto_correo.setText(u.getCorreo());
                    texto_direccion.setText(u.getDireccion());
                    texto_telefono.setText(u.getTelefono());
                    texto_fecha.setText(u.getFecha());
                    
                    // Cargar tipo y sueldo si es empleado
                    if (u instanceof Empleados) {
                        Empleados e = (Empleados) u;

                        javax.swing.JComboBox<String> combo = (javax.swing.JComboBox<String>) caja_tipo;
                        combo.setSelectedItem(e.isGerente() ? "Gerente" : "Empleado");

                        texto_sueldo.setText(String.valueOf(e.getSueldo()));
                        etiqueta_sueldo.setVisible(true);
                        texto_sueldo.setVisible(true);
                    } else {
                        javax.swing.JComboBox<String> combo = (javax.swing.JComboBox<String>) caja_tipo;
                        combo.setSelectedItem(u instanceof Adoptantes ? "Adoptante" : "Voluntario");
                    
                        texto_sueldo.setText("");
                        etiqueta_sueldo.setVisible(false);
                        texto_sueldo.setVisible(false);
                    }
                    break;
                }
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the FormEditor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        etiqueta_dni = new javax.swing.JLabel();
        etiqueta_contrasena = new javax.swing.JLabel();
        etiqueta_nombre = new javax.swing.JLabel();
        etiqueta_direccion = new javax.swing.JLabel();
        etiqueta_correo = new javax.swing.JLabel();
        etiqueta_tipo = new javax.swing.JLabel();
        etiqueta_fecha = new javax.swing.JLabel();
        etiqueta_sueldo = new javax.swing.JLabel();
        etiqueta_telefono = new javax.swing.JLabel();
        texto_constrasena = new javax.swing.JTextField();
        texto_dni = new javax.swing.JTextField();
        texto_nombre = new javax.swing.JTextField();
        texto_direccion = new javax.swing.JTextField();
        texto_telefono = new javax.swing.JTextField();
        texto_fecha = new javax.swing.JTextField();
        texto_sueldo = new javax.swing.JTextField();
        texto_correo = new javax.swing.JTextField();
        boton_crear = new javax.swing.JButton();
        boton_limpiar = new javax.swing.JButton();
        boton_borrar = new javax.swing.JButton();
        boton_editar = new javax.swing.JButton();
        boton_salir = new javax.swing.JButton();
        boton_buscar = new javax.swing.JButton();
        caja_tipo = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        texto_apellido1 = new javax.swing.JTextField();
        texto_apellido2 = new javax.swing.JTextField();

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "DNI", "Nombre", "Dirección", "Teléfono", "Correo", "Tipo", "Fecha Nac.", "Sueldo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla);

        etiqueta_dni.setText("DNI:");

        etiqueta_contrasena.setText("Constraseña:");

        etiqueta_nombre.setText("Nombre:");

        etiqueta_direccion.setText("Dirección:");

        etiqueta_correo.setText("Correo:");

        etiqueta_tipo.setText("Tipo:");

        etiqueta_fecha.setText("Fecha Nacimiento:");

        etiqueta_sueldo.setText("Sueldo:");

        etiqueta_telefono.setText("Teléfono:");

        boton_crear.setText("Crear");
        boton_crear.addActionListener(this::boton_crearActionPerformed);

        boton_limpiar.setText("Limpiar");
        boton_limpiar.addActionListener(this::boton_limpiarActionPerformed);

        boton_borrar.setText("Borrar");
        boton_borrar.addActionListener(this::boton_borrarActionPerformed);

        boton_editar.setText("Editar");
        boton_editar.addActionListener(this::boton_editarActionPerformed);

        boton_salir.setText("Salir");
        boton_salir.addActionListener(this::boton_salirActionPerformed);

        boton_buscar.setText("Buscar");
        boton_buscar.addActionListener(this::boton_buscarActionPerformed);

        caja_tipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Empleado", "Voluntario", "Adoptante", "Gerente" }));

        jLabel1.setText("1º apellido:");

        jLabel2.setText("2º apellido:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(boton_crear)
                            .addGap(45, 45, 45)
                            .addComponent(boton_editar)
                            .addGap(40, 40, 40)
                            .addComponent(boton_borrar)
                            .addGap(43, 43, 43)
                            .addComponent(boton_limpiar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(boton_salir)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(etiqueta_dni)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(etiqueta_contrasena)
                                    .addComponent(etiqueta_direccion)
                                    .addComponent(etiqueta_nombre)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(texto_dni, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                                    .addComponent(texto_constrasena)
                                    .addComponent(texto_nombre)
                                    .addComponent(texto_apellido1)
                                    .addComponent(texto_apellido2)
                                    .addComponent(texto_direccion))))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(187, 187, 187)
                                .addComponent(texto_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(92, 92, 92)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(etiqueta_correo)
                                            .addComponent(etiqueta_tipo))
                                        .addGap(48, 48, 48))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(etiqueta_telefono)
                                            .addComponent(etiqueta_fecha)
                                            .addComponent(etiqueta_sueldo))
                                        .addGap(26, 26, 26)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(caja_tipo, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(texto_correo, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(texto_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(texto_sueldo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(boton_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(etiqueta_dni)
                    .addComponent(etiqueta_correo)
                    .addComponent(texto_dni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(texto_correo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(etiqueta_contrasena)
                        .addComponent(texto_constrasena, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(etiqueta_tipo)
                        .addComponent(caja_tipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(etiqueta_fecha)
                        .addComponent(texto_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(texto_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(etiqueta_nombre))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(texto_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(etiqueta_telefono))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(texto_apellido1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(texto_apellido2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(texto_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiqueta_direccion))
                        .addGap(0, 19, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(texto_sueldo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiqueta_sueldo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(boton_buscar)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boton_borrar)
                    .addComponent(boton_crear)
                    .addComponent(boton_editar)
                    .addComponent(boton_limpiar)
                    .addComponent(boton_salir))
                .addGap(42, 42, 42))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void boton_crearActionPerformed(java.awt.event.ActionEvent evt) {
        crearEmpleado();
    }
    
    private void boton_limpiarActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
    }
    
    private void boton_borrarActionPerformed(java.awt.event.ActionEvent evt) {
        borrarUsuario();
    }
    
    private void boton_editarActionPerformed(java.awt.event.ActionEvent evt) {
        editarUsuario();
    }
    
    private void boton_salirActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }
    
    private void boton_buscarActionPerformed(java.awt.event.ActionEvent evt) {
        cargarUsuarios();
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton boton_borrar;
    private javax.swing.JButton boton_buscar;
    private javax.swing.JButton boton_crear;
    private javax.swing.JButton boton_editar;
    private javax.swing.JButton boton_limpiar;
    private javax.swing.JButton boton_salir;
    private javax.swing.JComboBox<String> caja_tipo;
    private javax.swing.JLabel etiqueta_contrasena;
    private javax.swing.JLabel etiqueta_correo;
    private javax.swing.JLabel etiqueta_direccion;
    private javax.swing.JLabel etiqueta_dni;
    private javax.swing.JLabel etiqueta_fecha;
    private javax.swing.JLabel etiqueta_nombre;
    private javax.swing.JLabel etiqueta_sueldo;
    private javax.swing.JLabel etiqueta_telefono;
    private javax.swing.JLabel etiqueta_tipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField texto_apellido1;
    private javax.swing.JTextField texto_apellido2;
    private javax.swing.JTextField texto_constrasena;
    private javax.swing.JTextField texto_correo;
    private javax.swing.JTextField texto_direccion;
    private javax.swing.JTextField texto_dni;
    private javax.swing.JTextField texto_fecha;
    private javax.swing.JTextField texto_nombre;
    private javax.swing.JTextField texto_sueldo;
    private javax.swing.JTextField texto_telefono;
    // End of variables declaration//GEN-END:variables

}
