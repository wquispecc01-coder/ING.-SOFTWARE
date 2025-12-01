// src/modelo/util/Conexion.java
package modelo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/ucv_transport?useSSL=false&serverTimezone=America/Lima";
    private static final String USER = "root";
    private static final String PASS = "root1234";
    
    private Conexion() {}

    public static Connection getConnection() throws SQLException {
        try {
            // Cargar el driver explícitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL no encontrado: " + e.getMessage());
            throw new SQLException("Driver MySQL no encontrado", e);
        } catch (SQLException e) {
            System.err.println("❌ Error de conexión a la BD: " + e.getMessage());
            System.err.println("⚠️  Asegúrate de que:");
            System.err.println("   - MySQL esté ejecutándose");
            System.err.println("   - La base de datos 'ucv_transport' exista");
            System.err.println("   - El usuario y contraseña sean correctos");
            throw e;
        }
    }

    public static void closeQuietly(AutoCloseable ac) {
        if (ac != null) {
            try {
                ac.close();
            } catch (Exception ignored) {
                // Ignorar errores al cerrar
            }
        }
    }
}