// src/vista/DialogoGestionarAlertas.java
package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import servicio.ServicioTransporte;
import modelo.Alerta;
import java.util.List;

public class DialogoGestionarAlertas extends JDialog {
    private final ServicioTransporte servicio;
    private JTable tablaAlertas;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevaAlerta;
    private JButton btnDesactivar;
    private JButton btnEliminar;
    private JButton btnActualizar;

    public DialogoGestionarAlertas(Window parent, ServicioTransporte servicio) {
        super(parent, "Gestión de Alertas", ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        initUI();
        cargarAlertas();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setSize(800, 600);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        // Panel superior con botones
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnNuevaAlerta = new JButton("🚨 Nueva Alerta");
        btnDesactivar = new JButton("✅ Desactivar");
        btnEliminar = new JButton("🗑️ Eliminar");
        btnActualizar = new JButton("🔄 Actualizar");

        // Estilos de botones
        Color colorPrincipal = new Color(234, 67, 53);
        btnNuevaAlerta.setBackground(colorPrincipal);
        btnNuevaAlerta.setForeground(Color.WHITE);
        
        btnDesactivar.setBackground(new Color(52, 168, 83));
        btnDesactivar.setForeground(Color.WHITE);
        
        btnEliminar.setBackground(new Color(66, 133, 244));
        btnEliminar.setForeground(Color.WHITE);
        
        btnActualizar.setBackground(new Color(251, 188, 5));
        btnActualizar.setForeground(Color.WHITE);

        panelSuperior.add(btnNuevaAlerta);
        panelSuperior.add(btnDesactivar);
        panelSuperior.add(btnEliminar);
        panelSuperior.add(btnActualizar);

        // Tabla de alertas
        String[] columnas = {"ID", "Tipo", "Mensaje", "Ruta", "Fecha/Hora", "Prioridad", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaAlertas = new JTable(modeloTabla);
        tablaAlertas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tablaAlertas);

        // Panel inferior
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSimular = new JButton("🎲 Simular Alerta");
        JButton btnCerrar = new JButton("Cerrar");

        btnSimular.setBackground(new Color(156, 39, 176));
        btnSimular.setForeground(Color.WHITE);
        btnCerrar.setBackground(Color.GRAY);
        btnCerrar.setForeground(Color.WHITE);

        panelInferior.add(btnSimular);
        panelInferior.add(btnCerrar);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Listeners
        btnNuevaAlerta.addActionListener(e -> crearNuevaAlerta());
        btnDesactivar.addActionListener(e -> desactivarAlertaSeleccionada());
        btnEliminar.addActionListener(e -> eliminarAlertaSeleccionada());
        btnActualizar.addActionListener(e -> cargarAlertas());
        btnSimular.addActionListener(e -> simularAlerta());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargarAlertas() {
        modeloTabla.setRowCount(0);
        try {
            List<Alerta> alertas = servicio.obtenerTodasLasAlertas();
            
            for (Alerta alerta : alertas) {
                modeloTabla.addRow(new Object[]{
                    alerta.getId(),
                    alerta.getTipo(),
                    alerta.getMensaje(),
                    alerta.getRutaAfectada(),
                    alerta.getFechaHora().toString().replace("T", " "),
                    alerta.getPrioridad(),
                    alerta.isActiva() ? "🟢 ACTIVA" : "🔴 INACTIVA"
                });
            }
            
            if (alertas.isEmpty()) {
                modeloTabla.addRow(new Object[]{"-", "-", "No hay alertas registradas", "-", "-", "-", "-"});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error cargando alertas: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void crearNuevaAlerta() {
        JDialog dialogoCrear = new JDialog(this, "Crear Nueva Alerta", true);
        dialogoCrear.setLayout(new GridBagLayout());
        dialogoCrear.setSize(400, 300);
        dialogoCrear.setLocationRelativeTo(this);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Componentes del formulario
        gbc.gridx = 0; gbc.gridy = 0;
        dialogoCrear.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"TRAFICO", "DEMORA", "ACCIDENTE", "LLUVIA", "MANTENIMIENTO"});
        dialogoCrear.add(comboTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        dialogoCrear.add(new JLabel("Mensaje:"), gbc);
        gbc.gridx = 1;
        JTextField txtMensaje = new JTextField(20);
        dialogoCrear.add(txtMensaje, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        dialogoCrear.add(new JLabel("Ruta Afectada:"), gbc);
        gbc.gridx = 1;
        JTextField txtRuta = new JTextField(20);
        dialogoCrear.add(txtRuta, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        dialogoCrear.add(new JLabel("Prioridad (1-5):"), gbc);
        gbc.gridx = 1;
        JSpinner spinnerPrioridad = new JSpinner(new SpinnerNumberModel(3, 1, 5, 1));
        dialogoCrear.add(spinnerPrioridad, gbc);

        // Panel de botones
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        
        btnGuardar.setBackground(new Color(52, 168, 83));
        btnGuardar.setForeground(Color.WHITE);
        btnCancelar.setBackground(Color.GRAY);
        btnCancelar.setForeground(Color.WHITE);

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        dialogoCrear.add(panelBotones, gbc);

        // Listeners
        btnGuardar.addActionListener(e -> {
            String tipo = (String) comboTipo.getSelectedItem();
            String mensaje = txtMensaje.getText().trim();
            String ruta = txtRuta.getText().trim();
            int prioridad = (Integer) spinnerPrioridad.getValue();

            if (mensaje.isEmpty() || ruta.isEmpty()) {
                JOptionPane.showMessageDialog(dialogoCrear, 
                    "Complete todos los campos", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                servicio.crearAlerta(tipo, mensaje, ruta, prioridad);
                cargarAlertas();
                dialogoCrear.dispose();
                JOptionPane.showMessageDialog(this, 
                    "✅ Alerta creada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialogoCrear,
                    "Error creando alerta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCancelar.addActionListener(e -> dialogoCrear.dispose());
        dialogoCrear.setVisible(true);
    }

    private void desactivarAlertaSeleccionada() {
        int fila = tablaAlertas.getSelectedRow();
        if (fila >= 0) {
            try {
                Object idObj = modeloTabla.getValueAt(fila, 0);
                if (idObj instanceof Integer) {
                    int id = (Integer) idObj;
                    servicio.desactivarAlerta(id);
                    cargarAlertas();
                    JOptionPane.showMessageDialog(this, 
                        "✅ Alerta desactivada", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error desactivando alerta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Seleccione una alerta de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarAlertaSeleccionada() {
        int fila = tablaAlertas.getSelectedRow();
        if (fila >= 0) {
            try {
                Object idObj = modeloTabla.getValueAt(fila, 0);
                if (idObj instanceof Integer) {
                    int id = (Integer) idObj;
                    int confirm = JOptionPane.showConfirmDialog(this, 
                        "¿Está seguro de eliminar esta alerta?\nEsta acción no se puede deshacer.", 
                        "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        servicio.eliminarAlerta(id);
                        cargarAlertas();
                        JOptionPane.showMessageDialog(this, 
                            "✅ Alerta eliminada", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error eliminando alerta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Seleccione una alerta de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void simularAlerta() {
        try {
            servicio.simularAlertaTrafico();
            cargarAlertas();
            JOptionPane.showMessageDialog(this, 
                "🎲 Alerta de tráfico simulada generada", "Simulación", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error simulando alerta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}