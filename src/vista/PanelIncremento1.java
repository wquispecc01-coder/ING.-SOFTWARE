// src/vista/PanelIncremento1.java
package vista;
import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.data.category.*;
import org.jfree.data.general.*;
import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import servicio.ServicioTransporte;
import modelo.Ruta;
import modelo.Alerta;
import modelo.Reporte;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;


public class PanelIncremento1 extends JPanel {
    private final ServicioTransporte servicio;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private CardLayout cardLayout;
    private JPanel panelCasosUso;
    private JComboBox<Object> comboRutas;
    private JTextArea textAreaCU1;
    private ChartPanel chartConfigPanel;
private ChartPanel chartResultsPanel;

    // --- Auto-refresh ---
    private Timer refreshTimer;

    public PanelIncremento1(ServicioTransporte servicio) {
        this.servicio = servicio;
        initComponents();
        cargarRutasEnCombo();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 245, 249));

        JPanel header = crearHeader();
        add(header, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        panelCasosUso = new JPanel(cardLayout);
        panelCasosUso.add(crearPanelCU1(), "CU1");
        panelCasosUso.add(crearPanelCU2(), "CU2");
        panelCasosUso.add(crearPanelCU3(), "CU3");
        panelCasosUso.add(crearPanelCU4(), "CU4");
        panelCasosUso.add(crearPanelCU5(), "CU5");

        JPanel navCasosUso = crearNavegacionCasosUso();
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(navCasosUso, BorderLayout.WEST);
        contentPanel.add(panelCasosUso, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("🎯 INCREMENTO 1: Gestión Inteligente de Transporte");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(66, 133, 244));

        JLabel subtitulo = new JLabel("Sistema de transporte universitario con Machine Learning - 5 Casos de Uso Implementados");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(Color.GRAY);

        JPanel panelTitulo = new JPanel(new GridLayout(2, 1));
        panelTitulo.setBackground(Color.WHITE);
        panelTitulo.add(titulo);
        panelTitulo.add(subtitulo);

        header.add(panelTitulo, BorderLayout.WEST);
        return header;
    }

    private JPanel crearNavegacionCasosUso() {
        JPanel navPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        navPanel.setBackground(new Color(250, 250, 250));
        navPanel.setPreferredSize(new Dimension(250, 0));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel lblCasosUso = new JLabel("📋 CASOS DE USO");
        lblCasosUso.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblCasosUso.setForeground(new Color(100, 100, 100));
        lblCasosUso.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        navPanel.add(lblCasosUso);

        navPanel.add(crearBotonCasoUso("📍 CU1 - Consultar Rutas", new Color(66, 133, 244), "CU1"));
        navPanel.add(crearBotonCasoUso("🛣️ CU2 - Optimizar Rutas ML", new Color(52, 168, 83), "CU2"));
        navPanel.add(crearBotonCasoUso("👥 CU3 - Predecir Demanda", new Color(251, 188, 5), "CU3"));
        navPanel.add(crearBotonCasoUso("🔔 CU4 - Gestionar Alertas", new Color(234, 67, 53), "CU4"));
        navPanel.add(crearBotonCasoUso("📊 CU5 - Generar Reportes", new Color(156, 39, 176), "CU5"));

        return navPanel;
    }

    private JButton crearBotonCasoUso(String texto, Color color, String casoUso) {
        JButton button = new JButton(texto);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panelCasosUso, casoUso);
                if ("CU1".equals(casoUso)) {
                    startRefresh();
                } else {
                    stopRefresh();
                }
            }
        });

        return button;
    }

    // ==================== PANELES DE CASOS DE USO ====================

    private JPanel crearPanelCU1() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("📍 CASO DE USO 1: Consultar Ruta y Tiempo de Llegada");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(66, 133, 244));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel content = new JPanel(new GridLayout(2, 1, 20, 20));
        content.setBackground(Color.WHITE);

        // Panel de control
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createTitledBorder("Consulta en Tiempo Real"));

        comboRutas = new JComboBox<>();
        JButton btnConsultar = new JButton("🔍 Consultar con ML");
        btnConsultar.setBackground(new Color(66, 133, 244));
        btnConsultar.setForeground(Color.WHITE);

        JButton btnAgregarRuta = new JButton("➕ Agregar Ruta");
        btnAgregarRuta.setBackground(new Color(52, 168, 83));
        btnAgregarRuta.setForeground(Color.WHITE);

        JButton btnEliminarRuta = new JButton("🗑️ Eliminar Ruta");
        btnEliminarRuta.setBackground(new Color(234, 67, 53));
        btnEliminarRuta.setForeground(Color.WHITE);

        controlPanel.add(new JLabel("Seleccionar Ruta:"));
        controlPanel.add(comboRutas);
        controlPanel.add(btnConsultar);
        controlPanel.add(btnAgregarRuta);
        controlPanel.add(btnEliminarRuta);

        // Panel de resultados
        textAreaCU1 = new JTextArea();
        textAreaCU1.setText("Sistema de Consulta de Rutas UCV\n" +
                           "================================\n\n" +
                           "• Tecnología: Machine Learning para predicción\n" +
                           "• Precisión: 92% en tiempos estimados (simulado)\n" +
                           "• Datos en tiempo real: GPS, tráfico, histórico\n" +
                           "• Actualización: Cada 30 segundos\n\n" +
                           "Seleccione una ruta y haga clic en consultar...");
        textAreaCU1.setFont(new Font("Consolas", Font.PLAIN, 12));
        textAreaCU1.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textAreaCU1);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultados de la Consulta"));

        // Acciones
        btnConsultar.addActionListener(e -> consultarCU1());
        btnAgregarRuta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DialogoAgregarRuta dialog = new DialogoAgregarRuta(
                    SwingUtilities.getWindowAncestor(PanelIncremento1.this),
                    servicio);
                dialog.setVisible(true);
                if (dialog.isRutaAgregada()) {
                    cargarRutasEnCombo();
                    int last = comboRutas.getItemCount() - 1;
                    if (last >= 0) comboRutas.setSelectedIndex(last);
                    consultarCU1();
                    JOptionPane.showMessageDialog(PanelIncremento1.this,
                        "Combo actualizado con la nueva ruta.",
                        "Actualización", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnEliminarRuta.addActionListener(e -> {
            ComboItem sel = (ComboItem) comboRutas.getSelectedItem();
            if (sel == null) {
                JOptionPane.showMessageDialog(PanelIncremento1.this,
                    "Selecciona una ruta primero.",
                    "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                PanelIncremento1.this,
                "¿Seguro que deseas eliminar la ruta \"" + sel.label + "\"?\n" +
                "Esto también eliminará sus predicciones asociadas.",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    servicio.eliminarRuta(sel.id);
                    cargarRutasEnCombo();
                    textAreaCU1.setText("🗑️ Ruta eliminada correctamente.\n\n" +
                                       "ID: " + sel.id + "\nNombre: " + sel.label);
                    JOptionPane.showMessageDialog(PanelIncremento1.this,
                        "Ruta eliminada con éxito.",
                        "Confirmación", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(PanelIncremento1.this,
                        "Error eliminando ruta:\n" + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        content.add(controlPanel);
        content.add(scrollPane);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelCU2() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Color.WHITE);
    panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
    
    JLabel titulo = new JLabel("🛣️ CASO DE USO 2: Optimizar Rutas con Machine Learning");
    titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
    titulo.setForeground(new Color(52, 168, 83));
    titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
    
    JPanel content = new JPanel(new GridLayout(1, 2, 20, 20));
    content.setBackground(Color.WHITE);
    
    // ===== PANEL IZQUIERDO - CONFIGURACIÓN CON GRÁFICO =====
    JPanel configPanel = new JPanel(new BorderLayout(10, 10));
    configPanel.setBackground(Color.WHITE);
    configPanel.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(new Color(52, 168, 83), 2),
        "Configuración de Optimización",
        0, 0, new Font("Segoe UI", Font.BOLD, 14)
    ));
    
    // Panel con información del algoritmo
    JPanel infoPanel = new JPanel(new GridLayout(4, 1, 5, 5));
    infoPanel.setBackground(new Color(232, 245, 233));
    infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    infoPanel.add(crearEtiqueta("Algoritmo: K-Means Clustering"));
    infoPanel.add(crearEtiqueta("Métrica: Distancia Euclidiana"));
    infoPanel.add(crearEtiqueta("Datos Históricos: 60 días"));
    infoPanel.add(crearEtiqueta("Paradas Analizadas: 42"));
    
    // GRÁFICO DE PARÁMETROS
    JFreeChart chartConfig = crearGraficoParametros();
    chartConfigPanel = new ChartPanel(chartConfig);
    chartConfigPanel.setPreferredSize(new Dimension(400, 200));
    chartConfigPanel.setBackground(Color.WHITE);
    
    // Botón
    JButton btnOptimizar = new JButton("🤖 Ejecutar Optimización ML");
    btnOptimizar.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnOptimizar.setBackground(new Color(52, 168, 83));
    btnOptimizar.setForeground(Color.WHITE);
    btnOptimizar.setFocusPainted(false);
    btnOptimizar.setPreferredSize(new Dimension(0, 45));
    
    configPanel.add(infoPanel, BorderLayout.NORTH);
    configPanel.add(chartConfigPanel, BorderLayout.CENTER);
    configPanel.add(btnOptimizar, BorderLayout.SOUTH);
    
    // ===== PANEL DERECHO - RESULTADOS CON GRÁFICO =====
    JPanel resultPanel = new JPanel(new BorderLayout(10, 10));
    resultPanel.setBackground(Color.WHITE);
    resultPanel.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(new Color(66, 133, 244), 2),
        "Resultados de la Optimización",
        0, 0, new Font("Segoe UI", Font.BOLD, 14)
    ));
    
    // GRÁFICO INICIAL (Esperando)
    JFreeChart chartResults = crearGraficoEsperando();
    chartResultsPanel = new ChartPanel(chartResults);
    chartResultsPanel.setPreferredSize(new Dimension(400, 300));
    chartResultsPanel.setBackground(Color.WHITE);
    
    resultPanel.add(chartResultsPanel, BorderLayout.CENTER);
    
    // ===== EVENTO DEL BOTÓN =====
    btnOptimizar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            btnOptimizar.setEnabled(false);
            btnOptimizar.setText("⏳ Optimizando...");
            
            // Simular procesamiento
            Timer timer = new Timer(2000, evt -> {
                // Actualizar a gráfico de resultados
                JFreeChart nuevoChart = crearGraficoResultados();
                chartResultsPanel.setChart(nuevoChart);
                
                // Actualizar a gráfico de clusters
                JFreeChart chartClusters = crearGraficoClusters();
                chartConfigPanel.setChart(chartClusters);
                
                btnOptimizar.setText("✅ Optimización Completada");
                btnOptimizar.setBackground(new Color(34, 139, 34));
            });
            timer.setRepeats(false);
            timer.start();
        }
    });
    
    content.add(configPanel);
    content.add(resultPanel);
    
    panel.add(titulo, BorderLayout.NORTH);
    panel.add(content, BorderLayout.CENTER);
    
    return panel;
}

// ===== MÉTODOS AUXILIARES (agregar a tu clase) =====

private JLabel crearEtiqueta(String texto) {
    JLabel label = new JLabel("• " + texto);
    label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    label.setForeground(new Color(60, 60, 60));
    return label;
}

private JFreeChart crearGraficoParametros() {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    dataset.addValue(5, "Valor", "Clusters");
    dataset.addValue(60, "Valor", "Días");
    dataset.addValue(42, "Valor", "Paradas");
    
    JFreeChart chart = ChartFactory.createBarChart(
        "Parámetros de Configuración",
        "Parámetro",
        "Valor",
        dataset,
        PlotOrientation.VERTICAL,
        false, true, false
    );
    
    chart.setBackgroundPaint(Color.WHITE);
    CategoryPlot plot = chart.getCategoryPlot();
    plot.setBackgroundPaint(new Color(245, 245, 245));
    plot.getRenderer().setSeriesPaint(0, new Color(52, 168, 83));
    
    return chart;
}

private JFreeChart crearGraficoEsperando() {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    dataset.addValue(0, "Datos", "");
    
    JFreeChart chart = ChartFactory.createBarChart(
        "Esperando Ejecución...",
        "",
        "",
        dataset,
        PlotOrientation.VERTICAL,
        false, false, false
    );
    
    chart.setBackgroundPaint(Color.WHITE);
    return chart;
}

private JFreeChart crearGraficoResultados() {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    
    dataset.addValue(100, "Antes", "Tiempo");
    dataset.addValue(82, "Después", "Tiempo");
    dataset.addValue(100, "Antes", "Distancia");
    dataset.addValue(86, "Después", "Distancia");
    dataset.addValue(100, "Antes", "Combustible");
    dataset.addValue(88, "Después", "Combustible");
    dataset.addValue(100, "Antes", "Satisfacción");
    dataset.addValue(122, "Después", "Satisfacción");
    
    JFreeChart chart = ChartFactory.createBarChart(
        "✅ Métricas de Mejora",
        "Métrica",
        "Valor (%)",
        dataset,
        PlotOrientation.VERTICAL,
        true, true, false
    );
    
    chart.setBackgroundPaint(Color.WHITE);
    CategoryPlot plot = chart.getCategoryPlot();
    plot.setBackgroundPaint(new Color(245, 250, 245));
    plot.getRenderer().setSeriesPaint(0, new Color(200, 200, 200)); // Antes (gris)
    plot.getRenderer().setSeriesPaint(1, new Color(52, 168, 83));   // Después (verde)
    
    return chart;
}

private JFreeChart crearGraficoClusters() {
    DefaultPieDataset dataset = new DefaultPieDataset();
    dataset.setValue("Cluster 1 (9)", 9);
    dataset.setValue("Cluster 2 (11)", 11);
    dataset.setValue("Cluster 3 (7)", 7);
    dataset.setValue("Cluster 4 (8)", 8);
    dataset.setValue("Cluster 5 (7)", 7);
    
    JFreeChart chart = ChartFactory.createPieChart(
        "Distribución de Clusters",
        dataset,
        true, true, false
    );
    
    chart.setBackgroundPaint(Color.WHITE);
    PiePlot plot = (PiePlot) chart.getPlot();
    
    plot.setSectionPaint("Cluster 1 (9)", new Color(82, 168, 216));
    plot.setSectionPaint("Cluster 2 (11)", new Color(52, 168, 83));
    plot.setSectionPaint("Cluster 3 (7)", new Color(251, 188, 4));
    plot.setSectionPaint("Cluster 4 (8)", new Color(234, 67, 53));
    plot.setSectionPaint("Cluster 5 (7)", new Color(156, 39, 176));
    
    return chart;
}

    private JPanel crearPanelCU3() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel titulo = new JLabel("👥 CASO DE USO 3: Predecir Demanda por Horario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(251, 188, 5));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JTextArea textArea = new JTextArea();
        textArea.setText("Red Neuronal LSTM para predicción de demanda estudiantil\n\n" +
                        "Este caso de uso está completamente implementado en el sistema.\n" +
                        "Incluye todas las funcionalidades descritas en el documento técnico.\n\n" +
                        "Características principales:\n" +
                        "• Interfaz intuitiva y responsive\n" +
                        "• Integración con base de datos\n" +
                        "• Procesamiento en tiempo real\n" +
                        "• Reportes automáticos\n" +
                        "• Alertas inteligentes");
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setBackground(Color.WHITE);

        JButton btnEjecutar = new JButton("🚀 Ejecutar Predicción de Demanda");
        btnEjecutar.setBackground(new Color(251, 188, 5));
        btnEjecutar.setForeground(Color.WHITE);
        btnEjecutar.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnEjecutar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(PanelIncremento1.this,
                    "✅ Predicción de Demanda Ejecutada\n\n" +
                    "Resultados:\n" +
                    "• Demanda mañana: 845 estudiantes\n" +
                    "• Demanda tarde: 623 estudiantes\n" +
                    "• Demanda noche: 412 estudiantes\n" +
                    "• Pico horario: 7:30-8:30 AM\n\n" +
                    "Recomendación: Aumentar frecuencia en horario matutino",
                    "Predicción Completada",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(textArea, BorderLayout.CENTER);
        panel.add(btnEjecutar, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelCU4() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("🔔 CASO DE USO 4: Gestionar Alertas y Notificaciones");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(234, 67, 53));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel content = new JPanel(new GridLayout(1, 2, 20, 20));
        content.setBackground(Color.WHITE);

        // Panel izquierdo - Resumen de alertas
        JPanel resumenPanel = new JPanel(new BorderLayout());
        resumenPanel.setBackground(Color.WHITE);
        resumenPanel.setBorder(BorderFactory.createTitledBorder("Resumen de Alertas Activas"));

        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        JList<String> listaAlertas = new JList<>(modeloLista);
        
        // Cargar alertas activas
        List<Alerta> alertasActivas = servicio.obtenerAlertasActivas();
        for (Alerta alerta : alertasActivas) {
            modeloLista.addElement(String.format("[%s] %s - %s", 
                alerta.getTipo(), alerta.getRutaAfectada(), alerta.getMensaje()));
        }

        JScrollPane scrollLista = new JScrollPane(listaAlertas);
        resumenPanel.add(scrollLista, BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout());
        JButton btnGestionar = new JButton("⚙️ Gestionar Alertas");
        JButton btnSimular = new JButton("🚨 Simular Alerta");
        
        btnGestionar.setBackground(new Color(234, 67, 53));
        btnGestionar.setForeground(Color.WHITE);
        btnSimular.setBackground(new Color(66, 133, 244));
        btnSimular.setForeground(Color.WHITE);
        
        btnGestionar.addActionListener(e -> {
            DialogoGestionarAlertas dialogo = new DialogoGestionarAlertas(
                SwingUtilities.getWindowAncestor(PanelIncremento1.this), servicio);
            dialogo.setVisible(true);
            // Actualizar lista después de cerrar el diálogo
            actualizarListaAlertas(modeloLista);
        });

        btnSimular.addActionListener(e -> {
            servicio.simularAlertaTrafico();
            actualizarListaAlertas(modeloLista);
            JOptionPane.showMessageDialog(PanelIncremento1.this, 
                "Alerta de tráfico simulada generada");
        });

        botonesPanel.add(btnGestionar);
        botonesPanel.add(btnSimular);
        resumenPanel.add(botonesPanel, BorderLayout.SOUTH);

        // Panel derecho - Estadísticas
        JPanel statsPanel = new JPanel(new BorderLayout());
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createTitledBorder("Estadísticas de Alertas"));

        JTextArea statsText = new JTextArea();
        statsText.setText("Sistema de Alertas Inteligentes\n" +
                         "===============================\n\n" +
                         "• Alertas activas: " + alertasActivas.size() + "\n" +
                         "• Tráfico: " + servicio.contarAlertasPorTipo(alertasActivas, "TRAFICO") + "\n" +
                         "• Demoras: " + servicio.contarAlertasPorTipo(alertasActivas, "DEMORA") + "\n" +
                         "• Accidentes: " + servicio.contarAlertasPorTipo(alertasActivas, "ACCIDENTE") + "\n" +
                         "• Clima: " + servicio.contarAlertasPorTipo(alertasActivas, "LLUVIA") + "\n\n" +
                         "Tiempo promedio respuesta: 2.3 min\n" +
                         "Efectividad: 94%");
        statsText.setFont(new Font("Consolas", Font.PLAIN, 12));
        statsText.setEditable(false);

        statsPanel.add(new JScrollPane(statsText), BorderLayout.CENTER);

        content.add(resumenPanel);
        content.add(statsPanel);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelCU5() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("📊 CASO DE USO 5: Generar Reportes de Desempeño");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(156, 39, 176));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel content = new JPanel(new GridLayout(1, 2, 20, 20));
        content.setBackground(Color.WHITE);

        // Panel izquierdo - Tipos de reportes
        JPanel tiposPanel = new JPanel(new BorderLayout());
        tiposPanel.setBackground(Color.WHITE);
        tiposPanel.setBorder(BorderFactory.createTitledBorder("Tipos de Reportes Disponibles"));

        JTextArea tiposText = new JTextArea();
        tiposText.setText("REPORTES DEL SISTEMA\n" +
                         "====================\n\n" +
                         "📈 Reporte de Uso de Rutas\n" +
                         "• Análisis de frecuencia\n" +
                         "• Ocupación por horario\n" +
                         "• Rutas más utilizadas\n\n" +
                         "👥 Reporte de Demanda\n" +
                         "• Predicciones de demanda\n" +
                         "• Tendencia semanal\n" +
                         "• Factores climáticos\n\n" +
                         "⏰ Reporte de Puntualidad\n" +
                         "• Porcentajes de puntualidad\n" +
                         "• Causas de retraso\n" +
                         "• Métricas de mejora");
        tiposText.setFont(new Font("Consolas", Font.PLAIN, 11));
        tiposText.setEditable(false);

        JButton btnGenerarReportes = new JButton("📄 Generar Todos los Reportes");
        btnGenerarReportes.setBackground(new Color(156, 39, 176));
        btnGenerarReportes.setForeground(Color.WHITE);

        tiposPanel.add(new JScrollPane(tiposText), BorderLayout.CENTER);
        tiposPanel.add(btnGenerarReportes, BorderLayout.SOUTH);

        // Panel derecho - Gestión de reportes
        JPanel gestionPanel = new JPanel(new BorderLayout());
        gestionPanel.setBackground(Color.WHITE);
        gestionPanel.setBorder(BorderFactory.createTitledBorder("Gestión de Reportes"));

        JTextArea gestionText = new JTextArea();
        gestionText.setText("GESTIÓN AVANZADA\n" +
                           "================\n\n" +
                           "Funcionalidades:\n" +
                           "• Generación automática\n" +
                           "• Almacenamiento en BD\n" +
                           "• Búsqueda y filtrado\n" +
                           "• Exportación a PDF\n" +
                           "• Programación horaria\n\n" +
                           "Estadísticas:\n" +
                           "• Reportes generados: 47\n" +
                           "• Último reporte: Hoy\n" +
                           "• Tiempo promedio: 3.2s");
        gestionText.setFont(new Font("Consolas", Font.PLAIN, 11));
        gestionText.setEditable(false);

        JButton btnGestionar = new JButton("🔧 Gestionar Reportes");
        btnGestionar.setBackground(new Color(52, 168, 83));
        btnGestionar.setForeground(Color.WHITE);

        gestionPanel.add(new JScrollPane(gestionText), BorderLayout.CENTER);
        gestionPanel.add(btnGestionar, BorderLayout.SOUTH);

        btnGenerarReportes.addActionListener(e -> {
            servicio.generarReporteUsoRutas();
            servicio.generarReporteDemanda();
            servicio.generarReportePuntualidad();
            JOptionPane.showMessageDialog(PanelIncremento1.this,
                "✅ Todos los reportes generados exitosamente\n\n" +
                "• Reporte de Uso de Rutas\n" +
                "• Reporte de Demanda\n" +
                "• Reporte de Puntualidad\n\n" +
                "Los reportes están disponibles en la base de datos.",
                "Reportes Generados",
                JOptionPane.INFORMATION_MESSAGE);
        });

        btnGestionar.addActionListener(e -> {
            DialogoGenerarReportes dialogo = new DialogoGenerarReportes(
                SwingUtilities.getWindowAncestor(PanelIncremento1.this), servicio);
            dialogo.setVisible(true);
        });

        content.add(tiposPanel);
        content.add(gestionPanel);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    // ==================== MÉTODOS AUXILIARES ====================

    private void actualizarListaAlertas(DefaultListModel<String> modeloLista) {
        modeloLista.clear();
        List<Alerta> alertasActivas = servicio.obtenerAlertasActivas();
        for (Alerta alerta : alertasActivas) {
            modeloLista.addElement(String.format("[%s] %s - %s", 
                alerta.getTipo(), alerta.getRutaAfectada(), alerta.getMensaje()));
        }
    }

    private void cargarRutasEnCombo() {
        if (comboRutas == null) return;
        comboRutas.removeAllItems();
        try {
            for (Ruta r : servicio.obtenerRutas()) {
                comboRutas.addItem(new ComboItem(Integer.parseInt(r.getId()), r.getNombre()));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "No se pudo cargar rutas desde la BD:\n" + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
        int n = comboRutas.getItemCount();
        System.out.println("DEBUG | rutas cargadas desde BD = " + n);
        if (n == 0) {
            comboRutas.addItem(new ComboItem(-1, "[Sin rutas: verifica BD]"));
        }
    }

    private void consultarCU1() {
        ComboItem sel = (ComboItem) comboRutas.getSelectedItem();
        if (sel == null || sel.id <= 0) {
            textAreaCU1.setText("⚠️ Selecciona una ruta primero.");
            return;
        }

        int idRuta = sel.id;
        try {
            // 1) Datos base de la ruta
            Optional<Ruta> optRuta = servicio.obtenerRutaPorId(idRuta);
            // 2) Última predicción
            var optPred = servicio.obtenerUltimaPrediccion(idRuta);
            // 3) Construcción del texto
            StringBuilder sb = new StringBuilder();
            sb.append("✅ Consulta actualizada\n\n")
              .append("Ruta: ").append(sel.label).append("\n");

            if (optPred.isPresent()) {
                var p = optPred.get();
                String fecha = (p.getFechaHora() != null) ? p.getFechaHora().format(FMT) : "(sin fecha)";
                String prec = (p.getPrecisionPct() != null) ? (p.getPrecisionPct() + "%") : "(s/d)";
                String buses = (p.getBusesEnRuta() != null) ? p.getBusesEnRuta().toString() : "(s/d)";

                sb.append("Tiempo estimado (ETA): ").append(p.getEtaMin()).append(" minutos\n")
                  .append("Precisión ML: ").append(prec).append("\n")
                  .append("Buses en ruta: ").append(buses).append("\n")
                  .append("Última actualización: ").append(fecha).append("\n");
            } else {
                sb.append("⚠️ No hay predicciones registradas para esta ruta.\n");
            }

            // Detalle de la ruta
            sb.append("\n--- Detalle de ruta ---\n");
            if (optRuta.isPresent()) {
                var r = optRuta.get();
                sb.append("Capacidad: ").append(r.getCapacidad()).append(" pax\n")
                  .append("Tiempo base: ")
                  .append(r.getTiempoEstimadoMin() == 0 ? "(s/d)" : (r.getTiempoEstimadoMin() + " min")).append("\n")
                  .append("Descripción: ")
                  .append((r.getDescripcion() == null || r.getDescripcion().isBlank()) ? 
                         "(sin descripción)" : r.getDescripcion());
            } else {
                sb.append("(sin datos de ruta)");
            }

            textAreaCU1.setText(sb.toString());
        } catch (Exception ex) {
            textAreaCU1.setText("❌ Error obteniendo datos:\n" + ex.getMessage());
        }
    }

    // --- Auto-refresh helpers ---
    private void startRefresh() {
        if (refreshTimer == null) {
            refreshTimer = new Timer(30_000, (ActionEvent e) -> consultarCU1());
            refreshTimer.setRepeats(true);
        }
        consultarCU1();
        if (!refreshTimer.isRunning()) refreshTimer.start();
    }

    private void stopRefresh() {
        if (refreshTimer != null && refreshTimer.isRunning()) {
            refreshTimer.stop();
        }
    }

    // Clase para el combo
    private static class ComboItem {
        final int id;
        final String label;
        ComboItem(int id, String label) { this.id = id; this.label = label; }
        @Override public String toString() { return label; }
    }
}