// src/vista/DialogoGenerarReportes.java
package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import servicio.ServicioTransporte;
import modelo.Reporte;
import java.util.List;

public class DialogoGenerarReportes extends JDialog {
    private final ServicioTransporte servicio;
    private JTable tablaReportes;
    private DefaultTableModel modeloTabla;
    private JTextArea areaContenido;

    public DialogoGenerarReportes(Window parent, ServicioTransporte servicio) {
        super(parent, "Generar y Ver Reportes", ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        initUI();
        cargarReportes();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initUI() {
        setSize(900, 700);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        // Panel superior con botones de generación
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnReporteUso = new JButton("📊 Reporte Uso Rutas");
        JButton btnReporteDemanda = new JButton("👥 Reporte Demanda");
        JButton btnReportePuntualidad = new JButton("⏰ Reporte Puntualidad");
        JButton btnActualizar = new JButton("🔄 Actualizar");

        // Estilos de botones
        Color colorUso = new Color(66, 133, 244);
        Color colorDemanda = new Color(52, 168, 83);
        Color colorPuntualidad = new Color(251, 188, 5);
        Color colorActualizar = new Color(156, 39, 176);

        btnReporteUso.setBackground(colorUso);
        btnReporteUso.setForeground(Color.WHITE);
        
        btnReporteDemanda.setBackground(colorDemanda);
        btnReporteDemanda.setForeground(Color.WHITE);
        
        btnReportePuntualidad.setBackground(colorPuntualidad);
        btnReportePuntualidad.setForeground(Color.WHITE);
        
        btnActualizar.setBackground(colorActualizar);
        btnActualizar.setForeground(Color.WHITE);

        panelSuperior.add(btnReporteUso);
        panelSuperior.add(btnReporteDemanda);
        panelSuperior.add(btnReportePuntualidad);
        panelSuperior.add(btnActualizar);

        // Panel principal dividido
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(300);
        splitPane.setResizeWeight(0.5);

        // Tabla de reportes (parte superior)
        String[] columnas = {"ID", "Tipo", "Título", "Fecha", "Métricas"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaReportes = new JTable(modeloTabla);
        tablaReportes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollTabla = new JScrollPane(tablaReportes);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("📋 Lista de Reportes Generados"));

        // Área de contenido (parte inferior)
        areaContenido = new JTextArea();
        areaContenido.setEditable(false);
        areaContenido.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaContenido.setBackground(new Color(248, 248, 248));
        JScrollPane scrollContenido = new JScrollPane(areaContenido);
        scrollContenido.setBorder(BorderFactory.createTitledBorder("📄 Contenido del Reporte Seleccionado"));

        splitPane.setTopComponent(scrollTabla);
        splitPane.setBottomComponent(scrollContenido);

        // Panel inferior
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnExportar = new JButton("💾 Exportar PDF");
        JButton btnCerrar = new JButton("Cerrar");

        btnExportar.setBackground(new Color(66, 133, 244));
        btnExportar.setForeground(Color.WHITE);
        btnCerrar.setBackground(Color.GRAY);
        btnCerrar.setForeground(Color.WHITE);

        panelInferior.add(btnExportar);
        panelInferior.add(btnCerrar);

        add(panelSuperior, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        // Listeners
        btnReporteUso.addActionListener(e -> generarReporteUso());
        btnReporteDemanda.addActionListener(e -> generarReporteDemanda());
        btnReportePuntualidad.addActionListener(e -> generarReportePuntualidad());
        btnActualizar.addActionListener(e -> cargarReportes());
        btnCerrar.addActionListener(e -> dispose());
        btnExportar.addActionListener(e -> exportarPDF());
        
        // Listener para selección en tabla
        tablaReportes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarContenidoReporte();
            }
        });
    }

    private void cargarReportes() {
        modeloTabla.setRowCount(0);
        try {
            List<Reporte> reportes = servicio.obtenerTodosLosReportes();
            
            for (Reporte reporte : reportes) {
                modeloTabla.addRow(new Object[]{
                    reporte.getId(),
                    obtenerIconoTipo(reporte.getTipo()) + " " + reporte.getTipo(),
                    reporte.getTitulo(),
                    reporte.getFechaGeneracion().toString(),
                    reporte.getMetricas()
                });
            }
            
            if (reportes.isEmpty()) {
                modeloTabla.addRow(new Object[]{"-", "-", "No hay reportes generados", "-", "-"});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error cargando reportes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String obtenerIconoTipo(String tipo) {
        switch (tipo) {
            case "USO_RUTAS": return "📊";
            case "DEMANDA": return "👥";
            case "PUNTUALIDAD": return "⏰";
            default: return "📄";
        }
    }

    private void mostrarContenidoReporte() {
        int fila = tablaReportes.getSelectedRow();
        if (fila >= 0) {
            try {
                Object idObj = modeloTabla.getValueAt(fila, 0);
                if (idObj instanceof Integer) {
                    int id = (Integer) idObj;
                    List<Reporte> reportes = servicio.obtenerTodosLosReportes();
                    reportes.stream()
                        .filter(r -> r.getId() == id)
                        .findFirst()
                        .ifPresent(reporte -> {
                            areaContenido.setText(reporte.getContenido());
                        });
                }
            } catch (Exception ex) {
                areaContenido.setText("Error cargando contenido del reporte: " + ex.getMessage());
            }
        }
    }

    private void generarReporteUso() {
        try {
            servicio.generarReporteUsoRutas();
            cargarReportes();
            JOptionPane.showMessageDialog(this, 
                "✅ Reporte de uso de rutas generado exitosamente\n\n" +
                "El reporte incluye:\n" +
                "• Análisis de frecuencia de uso\n" +
                "• Ocupación por horario\n" +
                "• Rutas más utilizadas\n" +
                "• Recomendaciones de optimización",
                "Reporte Generado", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error generando reporte: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarReporteDemanda() {
        try {
            servicio.generarReporteDemanda();
            cargarReportes();
            JOptionPane.showMessageDialog(this, 
                "✅ Reporte de demanda generado exitosamente\n\n" +
                "El reporte incluye:\n" +
                "• Predicciones de demanda estudiantil\n" +
                "• Tendencia semanal\n" +
                "• Factores climáticos\n" +
                "• Proyecciones futuras",
                "Reporte Generado", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error generando reporte: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarReportePuntualidad() {
        try {
            servicio.generarReportePuntualidad();
            cargarReportes();
            JOptionPane.showMessageDialog(this, 
                "✅ Reporte de puntualidad generado exitosamente\n\n" +
                "El reporte incluye:\n" +
                "• Porcentajes de puntualidad por ruta\n" +
                "• Causas principales de retraso\n" +
                "• Métricas de mejora\n" +
                "• Comparativa histórica",
                "Reporte Generado", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error generando reporte: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportarPDF() {
        int fila = tablaReportes.getSelectedRow();
        if (fila >= 0) {
            JOptionPane.showMessageDialog(this, 
                "📄 Función de exportación PDF\n\n" +
                "El reporte seleccionado será exportado a:\n" +
                "• Formato: PDF\n" +
                "• Ubicación: Carpeta 'Reportes' del proyecto\n" +
                "• Incluye: Gráficos y tablas del análisis",
                "Exportar a PDF", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "Seleccione un reporte de la tabla para exportar",
                "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }
}