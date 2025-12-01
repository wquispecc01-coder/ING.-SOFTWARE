   // src/vista/PanelIncremento2.java
    package vista;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.util.ArrayList;
    import java.util.List;

    public class PanelIncremento2 extends JPanel {
        public PanelIncremento2() {
            initComponents();
        }

        private void initComponents() {
            setLayout(new BorderLayout());
            setBackground(new Color(240, 245, 249));

            // Header del Incremento 2
            JPanel header = crearHeader();
            add(header, BorderLayout.NORTH);

            // Content del Incremento 2
            JPanel content = crearContent();
            add(content, BorderLayout.CENTER);
        }

        private JPanel crearHeader() {
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(Color.WHITE);
            header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

            JLabel titulo = new JLabel("💰 INCREMENTO 2: Metodología de Pagos y Facturación");
            titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
            titulo.setForeground(new Color(52, 168, 83));

            JLabel subtitulo = new JLabel("Sistema integrado de pagos, facturación electrónica y gestión financiera del transporte universitario");
            subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            subtitulo.setForeground(Color.GRAY);

            JPanel panelTitulo = new JPanel(new GridLayout(2, 1));
            panelTitulo.setBackground(Color.WHITE);
            panelTitulo.add(titulo);
            panelTitulo.add(subtitulo);

            header.add(panelTitulo, BorderLayout.WEST);

            return header;
        }

        private JPanel crearContent() {
            JPanel content = new JPanel(new GridLayout(2, 2, 20, 10));
            content.setBackground(new Color(240, 245, 249));
            content.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));

            // Card 1: Sistema de Pagos
            String[] metodosPago = {
                "Tarjeta crédito/débito",
                "Yape/Plin",
                "Pago en línea",
                "Billetera digital"
            };
            content.add(crearCardPagosConCheckbox(
                "💳 Sistema de Pagos Digitales",
                "Múltiples métodos de pago integrados",
                new Color(66, 103, 244),
                metodosPago,
                "Gestionar Pagos"
            ));

            // Card 2: Facturación Electrónica
            String[] metodosFacturacion = {
                "Facturas electrónicas",
                "Boletas de venta",
                "Reportes SUNAT",
                "Historial digital"
            };
            content.add(crearCardPagosConCheckbox(
                "🧾 Facturación Electrónica",
                "Sistema SUNAT integrado",
                new Color(52, 168, 83),
                metodosFacturacion,
                "Generar Facturas"
            ));

            // Card 3: Gestión de Suscripciones
            String[] tiposSuscripcion = {
                "Planes ilimitados",
                "Pago recurrente",
                "Renovación automática",
                "Descuentos por volumen"
            };
            content.add(crearCardPagosConCheckbox(
                "📅 Gestión de Suscripciones",
                "Planes mensuales y semestrales",
                new Color(251, 188, 5),
                tiposSuscripcion,
                "Ver Suscripciones"
            ));

            // Card 4: Reportes Financieros
            String[] tiposReporte = {
                "Estado de cuentas",
                "Flujo de caja",
                "Métricas de ingresos",
                "Proyecciones"
            };
            content.add(crearCardPagosConCheckbox(
                "📊 Reportes Financieros",
                "Análisis y business intelligence",
                new Color(156, 39, 176),
                tiposReporte,
                "Generar Reportes"
            ));

            return content;
        }

        private JPanel crearCardPagosConCheckbox(String titulo, String descripcion, Color color, String[] opciones, String textoBoton) {
            JPanel card = new JPanel(new BorderLayout(0, 0));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));

            // Panel superior (título y descripción)
            JPanel topPanel = new JPanel();
            topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
            topPanel.setBackground(Color.WHITE);

            JLabel lblTitulo = new JLabel(titulo);
            lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
            lblTitulo.setForeground(color);
            lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
            topPanel.add(lblTitulo);

            topPanel.add(Box.createRigidArea(new Dimension(0, 5)));

            JLabel lblDesc = new JLabel(descripcion);
            lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lblDesc.setForeground(Color.GRAY);
            lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);
            topPanel.add(lblDesc);

            // Panel central con checkboxes
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
            centerPanel.setBackground(Color.WHITE);
            centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

            List<JCheckBox> checkboxes = new ArrayList<>();

            for (String opcion : opciones) {
                JPanel opcionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
                opcionRow.setBackground(Color.WHITE);
                opcionRow.setAlignmentX(Component.LEFT_ALIGNMENT);

                JCheckBox checkbox = new JCheckBox();
                checkbox.setBackground(Color.WHITE);
                checkbox.setFocusPainted(false);
                checkboxes.add(checkbox);

                JLabel label = new JLabel("• " + opcion);
                label.setFont(new Font("Segoe UI", Font.PLAIN, 12));

                opcionRow.add(checkbox);
                opcionRow.add(label);

                // Alinear a la izquierda
                JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
                wrapper.setBackground(Color.WHITE);
                wrapper.add(opcionRow);
                centerPanel.add(wrapper);
            }

            // Panel inferior con botón centrado
            JPanel bottomPanel = new JPanel(new GridBagLayout());
            bottomPanel.setBackground(Color.WHITE);

            JButton btnAccion = new JButton(textoBoton);
            btnAccion.setBackground(color);
            btnAccion.setForeground(Color.WHITE);
            btnAccion.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btnAccion.setFocusPainted(false);
            btnAccion.setBorderPainted(false);
            btnAccion.setPreferredSize(new Dimension(250, 40));
            btnAccion.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Efecto hover
            btnAccion.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btnAccion.setBackground(color.darker());
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btnAccion.setBackground(color);
                }
            });

            btnAccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Recopilar opciones seleccionadas
                    List<String> opcionesSeleccionadas = new ArrayList<>();
                    for (int i = 0; i < checkboxes.size(); i++) {
                        if (checkboxes.get(i).isSelected()) {
                            opcionesSeleccionadas.add(opciones[i]);
                        }
                    }

                    if (opcionesSeleccionadas.isEmpty()) {
                        JOptionPane.showMessageDialog(PanelIncremento2.this,
                            "Por favor, seleccione al menos una opción.",
                            "Atención",
                            JOptionPane.WARNING_MESSAGE);
                    } else {
                        mostrarModalPersonalizado(titulo, opcionesSeleccionadas, color);
                    }
                }
            });

            bottomPanel.add(btnAccion);

            // Agregar paneles al card
            card.add(topPanel, BorderLayout.NORTH);
            card.add(centerPanel, BorderLayout.CENTER);
            card.add(bottomPanel, BorderLayout.SOUTH);

            return card;
        }

        private void mostrarModalPersonalizado(String titulo, List<String> opcionesSeleccionadas, Color color) {
            JDialog modal = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Módulo de Pagos", true);
            modal.setSize(500, 350);
            modal.setLocationRelativeTo(this);
            modal.setLayout(new BorderLayout(10, 10));
            modal.getContentPane().setBackground(Color.WHITE);

            // Panel superior con icono y título
            JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
            headerPanel.setBackground(Color.WHITE);

            JLabel iconoInfo = new JLabel("ℹ️");
            iconoInfo.setFont(new Font("Segoe UI", Font.PLAIN, 28));
            iconoInfo.setForeground(color);
            iconoInfo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));

            JLabel tituloModal = new JLabel("<html><b>🔧 Módulo en Desarrollo - 📱 " + titulo + "</b></html>");
            tituloModal.setFont(new Font("Segoe UI", Font.PLAIN, 13));

            headerPanel.add(iconoInfo);
            headerPanel.add(tituloModal);

            // Panel central con contenido
            JPanel contentPanel = new JPanel();
            contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
            contentPanel.setBackground(Color.WHITE);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

            JLabel incluye = new JLabel("Este módulo incluye:");
            incluye.setFont(new Font("Segoe UI", Font.BOLD, 14));
            incluye.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(incluye);
            contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));

            // Mostrar solo las opciones seleccionadas
            for (String opcion : opcionesSeleccionadas) {
                JLabel opcionLabel = new JLabel("✓ " + opcion);
                opcionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                opcionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                contentPanel.add(opcionLabel);
                contentPanel.add(Box.createRigidArea(new Dimension(0, 8)));
            }

            contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

            JLabel integracion = new JLabel("Integración completa con el sistema de transporte UCV");
            integracion.setFont(new Font("Segoe UI", Font.BOLD, 12));
            integracion.setForeground(color);
            integracion.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(integracion);

            // Botón Aceptar
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
            buttonPanel.setBackground(Color.WHITE);

            JButton btnAceptar = new JButton("Aceptar");
            btnAceptar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            btnAceptar.setPreferredSize(new Dimension(120, 35));
            btnAceptar.setFocusPainted(false);
            btnAceptar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnAceptar.setBackground(color);
            btnAceptar.setForeground(Color.WHITE);
            btnAceptar.setBorderPainted(false);
            btnAceptar.addActionListener(e -> modal.dispose());

            buttonPanel.add(btnAceptar);

            modal.add(headerPanel, BorderLayout.NORTH);
            modal.add(contentPanel, BorderLayout.CENTER);
            modal.add(buttonPanel, BorderLayout.SOUTH);

            modal.setVisible(true);
        }
    }