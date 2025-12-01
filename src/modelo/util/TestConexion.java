package modelo.util;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConexion {
    public static void main(String[] args) {
        System.out.println("Probando conexión a MySQL...");

        try (Connection conn = Conexion.getConnection()) {
            if (conn != null) {
                System.out.println("✅ Conexión exitosa a la base de datos ucv_transport.");
            } else {
                System.out.println("⚠️ No se pudo establecer la conexión.");
            }
        } catch (SQLException ex) {
            System.err.println("❌ Error al conectar: " + ex.getMessage());
        }
    }
}
