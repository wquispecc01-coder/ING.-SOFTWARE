// src/modelo/impl/ReporteDAOImpl.java
package modelo.impl;

import modelo.Reporte;
import modelo.dao.ReporteDAO;
import modelo.util.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReporteDAOImpl implements ReporteDAO {
    
    private static final String SQL_OBTENER_TODOS = """
        SELECT id, tipo, fecha_generacion, titulo, contenido, metricas 
        FROM reporte ORDER BY fecha_generacion DESC
        """;
    
    private static final String SQL_OBTENER_POR_TIPO = """
        SELECT id, tipo, fecha_generacion, titulo, contenido, metricas 
        FROM reporte WHERE tipo = ? ORDER BY fecha_generacion DESC
        """;
    
    private static final String SQL_OBTENER_POR_FECHA = """
        SELECT id, tipo, fecha_generacion, titulo, contenido, metricas 
        FROM reporte WHERE fecha_generacion = ? ORDER BY tipo
        """;
    
    private static final String SQL_OBTENER_POR_ID = """
        SELECT id, tipo, fecha_generacion, titulo, contenido, metricas 
        FROM reporte WHERE id = ?
        """;
    
    private static final String SQL_INSERTAR = """
        INSERT INTO reporte (tipo, fecha_generacion, titulo, contenido, metricas)
        VALUES (?, ?, ?, ?, ?)
        """;
    
    private static final String SQL_ELIMINAR = "DELETE FROM reporte WHERE id = ?";

    @Override
    public List<Reporte> obtenerTodos() {
        List<Reporte> reportes = new ArrayList<>();
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_OBTENER_TODOS);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                reportes.add(mapearReporte(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error obteniendo reportes", e);
        }
        return reportes;
    }

    @Override
    public List<Reporte> obtenerPorTipo(String tipo) {
        List<Reporte> reportes = new ArrayList<>();
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_OBTENER_POR_TIPO)) {
            
            ps.setString(1, tipo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    reportes.add(mapearReporte(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error obteniendo reportes por tipo", e);
        }
        return reportes;
    }

    @Override
    public List<Reporte> obtenerPorFecha(LocalDate fecha) {
        List<Reporte> reportes = new ArrayList<>();
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_OBTENER_POR_FECHA)) {
            
            ps.setDate(1, Date.valueOf(fecha));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    reportes.add(mapearReporte(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error obteniendo reportes por fecha", e);
        }
        return reportes;
    }

    @Override
    public Optional<Reporte> obtenerPorId(int id) {
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_OBTENER_POR_ID)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearReporte(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error obteniendo reporte por id: " + id, e);
        }
        return Optional.empty();
    }

    @Override
    public void insertar(Reporte reporte) {
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR)) {
            
            ps.setString(1, reporte.getTipo());
            ps.setDate(2, Date.valueOf(reporte.getFechaGeneracion()));
            ps.setString(3, reporte.getTitulo());
            ps.setString(4, reporte.getContenido());
            ps.setString(5, reporte.getMetricas());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error insertando reporte", e);
        }
    }

    @Override
    public void eliminar(int id) {
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_ELIMINAR)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error eliminando reporte", e);
        }
    }

    private Reporte mapearReporte(ResultSet rs) throws SQLException {
        return new Reporte(
            rs.getInt("id"),
            rs.getString("tipo"),
            rs.getDate("fecha_generacion").toLocalDate(),
            rs.getString("titulo"),
            rs.getString("contenido"),
            rs.getString("metricas")
        );
    }
}
