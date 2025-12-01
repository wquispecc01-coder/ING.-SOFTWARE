// src/controlador/ControladorPrincipal.java
package controlador;

import javax.swing.JOptionPane;
import vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

public class ControladorPrincipal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("🚀 Iniciando Plataforma de Transporte UCV...");
            
            try {
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
                System.out.println("✅ Ventana principal mostrada correctamente");
            } catch (Exception e) {
                System.err.println("❌ Error al iniciar la aplicación: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Error al iniciar la aplicación:\n" + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}