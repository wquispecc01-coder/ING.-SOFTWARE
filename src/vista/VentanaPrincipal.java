// src/vista/VentanaPrincipal.java
package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import servicio.ServicioTransporte;
import modelo.impl.RutaDAOImpl;
import modelo.impl.PrediccionDAOImpl;
import modelo.impl.AlertaDAOImpl;
import modelo.impl.ReporteDAOImpl;

public class VentanaPrincipal extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public VentanaPrincipal() {
        System.out.println("🏗️ Creando VentanaPrincipal...");
        initComponents();
        setupFrame();
        System.out.println("✅ VentanaPrincipal inicializada correctamente");
    }

    private void initComponents() {
        setTitle("Plataforma de Transporte UCV - Sistema Inteligente");
        
        // Configurar el layout principal
        setLayout(new BorderLayout());
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(Color.WHITE);

        System.out.println("🔧 Inicializando servicios...");
        
        try {
            // INYECTAMOS EL SERVICIO CON TODOS LOS DAOs
            ServicioTransporte servicio = new ServicioTransporte(
                new RutaDAOImpl(), 
                new PrediccionDAOImpl(),
                new AlertaDAOImpl(),
                new ReporteDAOImpl()
            );

            System.out.println("📋 Creando paneles...");
            
            PanelIncremento1 panelIncremento1 = new PanelIncremento1(servicio);
            PanelIncremento2 panelIncremento2 = new PanelIncremento2();

            mainPanel.add(panelIncremento1, "Incremento1");
            mainPanel.add(panelIncremento2, "Incremento2");

            // Crear barra de navegación
            JPanel navPanel = crearPanelNavegacion();

            add(navPanel, BorderLayout.WEST);
            add(mainPanel, BorderLayout.CENTER);

            // Mostrar Incremento 1 por defecto
            cardLayout.show(mainPanel, "Incremento1");
            System.out.println("🎨 Interfaz gráfica construida exitosamente");
            
        } catch (Exception e) {
            System.err.println("❌ Error en initComponents: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error inicializando componentes:\n" + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel crearPanelNavegacion() {
        JPanel navPanel = new JPanel(new BorderLayout());
        navPanel.setBackground(new Color(40, 44, 52));
        navPanel.setPreferredSize(new Dimension(280, 0));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        // Logo y título
        JLabel logo = new JLabel("🚍 UCV Transport AI");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        // Sección INCREMENTOS
        JLabel lblIncrementos = new JLabel("📁 INCREMENTOS");
        lblIncrementos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblIncrementos.setForeground(new Color(200, 200, 200));
        lblIncrementos.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        JButton btnIncremento1 = crearBotonNavegacion("🎯 INCREMENTO 1", "Gestión de Transporte", new Color(66, 133, 244));
        JButton btnIncremento2 = crearBotonNavegacion("💰 INCREMENTO 2", "Sistema de Pagos", new Color(52, 168, 83));

        btnIncremento1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Incremento1");
                setTitle("Plataforma UCV - Incremento 1: Gestión Inteligente de Transporte");
            }
        });

        btnIncremento2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Incremento2");
                setTitle("Plataforma UCV - Incremento 2: Sistema de Pagos");
            }
        });

        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(new Color(40, 44, 52));
        panelBotones.add(btnIncremento1);
        panelBotones.add(btnIncremento2);

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(40, 44, 52));
        footer.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JLabel lblVersion = new JLabel("v2.0 - Sistema Integral UCV");
        lblVersion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblVersion.setForeground(new Color(150, 150, 150));
        footer.add(lblVersion, BorderLayout.SOUTH);

        // Panel de contenido principal de navegación
        JPanel navContent = new JPanel(new BorderLayout());
        navContent.setBackground(new Color(40, 44, 52));
        navContent.add(logo, BorderLayout.NORTH);
        navContent.add(lblIncrementos, BorderLayout.CENTER);
        navContent.add(panelBotones, BorderLayout.CENTER);
        navContent.add(footer, BorderLayout.SOUTH);

        navPanel.add(navContent, BorderLayout.CENTER);
        
        return navPanel;
    }

    private JButton crearBotonNavegacion(String titulo, String subtitulo, Color color) {
        JButton button = new JButton("<html><div style='text-align: left; padding: 5px;'><b>" + 
                                   titulo + "</b><br><small>" + subtitulo + "</small></div></html>");
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        return button;
    }

    private void setupFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null); // Centrar en la pantalla
        
        System.out.println("📐 Frame configurado - Tamaño: " + getSize());
    }
}