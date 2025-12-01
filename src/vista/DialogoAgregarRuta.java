// src/vista/DialogoAgregarRuta.java
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import servicio.ServicioTransporte;

public class DialogoAgregarRuta extends JDialog {

    private final ServicioTransporte servicio;
    private boolean rutaAgregada = false;

    private JTextField txtCodigo;
    private JTextArea txtDescripcion;
    private JSpinner spTiempo;
    private JSpinner spCapacidad;
    private JComboBox<String> cboDistrito;

    private static final String[] DISTRITOS = {
        "Los Olivos", "Comas", "Independencia",
        "San Martín de Porres", "Carabayllo", "Puente Piedra"
    };

    public DialogoAgregarRuta(Window parent, ServicioTransporte servicio) {
        super(parent, "Agregar Nueva Ruta", ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        initUI();
    }

    private void initUI() {
        setSize(420, 460);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblDistrito = new JLabel("Distrito:");
        JLabel lblDescripcion = new JLabel("Descripción:");
        JLabel lblTiempo = new JLabel("Tiempo Estimado (min):");
        JLabel lblCapacidad = new JLabel("Capacidad:");

        txtCodigo = new JTextField(12);
        cboDistrito = new JComboBox<>(DISTRITOS);
        cboDistrito.setSelectedIndex(0);

        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        spTiempo = new JSpinner(new SpinnerNumberModel(20, 5, 120, 1));
        spCapacidad = new JSpinner(new SpinnerNumberModel(40, 10, 80, 1));

        // fila 1
        gbc.gridx = 0; gbc.gridy = 0; form.add(lblCodigo, gbc);
        gbc.gridx = 1; form.add(txtCodigo, gbc);
        // fila 2
        gbc.gridx = 0; gbc.gridy = 1; form.add(lblDistrito, gbc);
        gbc.gridx = 1; form.add(cboDistrito, gbc);
        // fila 3 (descripción)
        gbc.gridx = 0; gbc.gridy = 2; form.add(lblDescripcion, gbc);
        gbc.gridx = 1; 
        gbc.fill = GridBagConstraints.BOTH; 
        form.add(new JScrollPane(txtDescripcion), gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // fila 4
        gbc.gridx = 0; gbc.gridy = 3; form.add(lblTiempo, gbc);
        gbc.gridx = 1; form.add(spTiempo, gbc);
        // fila 5
        gbc.gridx = 0; gbc.gridy = 4; form.add(lblCapacidad, gbc);
        gbc.gridx = 1; form.add(spCapacidad, gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.setBackground(new Color(66, 133, 244));
        btnGuardar.setForeground(Color.WHITE);
        btnCancelar.setBackground(Color.GRAY);
        btnCancelar.setForeground(Color.WHITE);

        botones.add(btnCancelar);
        botones.add(btnGuardar);

        add(form, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        // Acciones
        getRootPane().setDefaultButton(btnGuardar);

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarRuta();
            }
        });
    }

    private void guardarRuta() {
        try {
            String codigo = txtCodigo.getText().trim();
            String distrito = (String) cboDistrito.getSelectedItem();
            String nombre = distrito + " \u2192 UCV"; // “Distrito → UCV”
            String descripcion = txtDescripcion.getText().trim();
            int tiempo = (Integer) spTiempo.getValue();
            int capacidad = (Integer) spCapacidad.getValue();

            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El campo Código es obligatorio.",
                        "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 1) Crear ruta + 2) Generar predicción simulada (ETA 14–28, precisión 85–96, buses 1–3)
            int idNueva = servicio.crearRutaConPrediccionSimulada(
                    codigo, nombre, descripcion, tiempo, capacidad
            );

            // 3) Leer la última predicción para mostrarla en el mensaje
            var opt = servicio.obtenerUltimaPrediccion(idNueva);
            StringBuilder msg = new StringBuilder();
            msg.append("Ruta agregada correctamente.\n")
               .append("ID: ").append(idNueva).append("\n")
               .append("Nombre: ").append(nombre);

            opt.ifPresent(p -> {
                msg.append("\n\nPredicción simulada:")
                   .append("\n• ETA: ").append(p.getEtaMin()).append(" min")
                   .append("\n• Precisión: ").append(
                        p.getPrecisionPct() == null ? "s/d" : (p.getPrecisionPct() + "%"))
                   .append("\n• Buses en ruta: ").append(
                        p.getBusesEnRuta() == null ? "s/d" : p.getBusesEnRuta());
            });

            JOptionPane.showMessageDialog(this, msg.toString(),
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

            rutaAgregada = true;
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error guardando ruta:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isRutaAgregada() {
        return rutaAgregada;
    }
}
