// src/modelo/impl/AlertaDAOImpl.java
package modelo.impl;

import modelo.Alerta;
import modelo.dao.AlertaDAO;
import modelo.util.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlertaDAOImpl implements AlertaDAO {
    
    @Override
    public List<Alerta> obtenerTodas() {
        List<Alerta> alertas = new ArrayList<>();
        String sql = "SELECT id, tipo, mensaje, ruta_afectada, fecha_hora, activa, prioridad FROM alerta ORDER BY fecha_hora DESC";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                alertas.add(mapearAlerta(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenerTodas: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
        } catch (Exception e) {
            System.err.println("❌ Error general en obtenerTodas: " + e.getMessage());
        }
        return alertas;
    }

    @Override
    public List<Alerta> obtenerActivas() {
        List<Alerta> alertas = new ArrayList<>();
        String sql = "SELECT id, tipo, mensaje, ruta_afectada, fecha_hora, activa, prioridad FROM alerta WHERE activa = true ORDER BY prioridad DESC, fecha_hora DESC";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                alertas.add(mapearAlerta(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenerActivas: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
        } catch (Exception e) {
            System.err.println("❌ Error general en obtenerActivas: " + e.getMessage());
        }
        return alertas;
    }

    @Override
    public List<Alerta> obtenerPorRuta(String ruta) {
        List<Alerta> alertas = new ArrayList<>();
        String sql = "SELECT id, tipo, mensaje, ruta_afectada, fecha_hora, activa, prioridad FROM alerta WHERE ruta_afectada = ? AND activa = true ORDER BY fecha_hora DESC";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, ruta);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    alertas.add(mapearAlerta(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenerPorRuta: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en obtenerPorRuta: " + e.getMessage());
        }
        return alertas;
    }

    @Override
    public Optional<Alerta> obtenerPorId(int id) {
        String sql = "SELECT id, tipo, mensaje, ruta_afectada, fecha_hora, activa, prioridad FROM alerta WHERE id = ?";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearAlerta(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error en obtenerPorId: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en obtenerPorId: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public void insertar(Alerta alerta) {
        String sql = "INSERT INTO alerta (tipo, mensaje, ruta_afectada, fecha_hora, activa, prioridad) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, alerta.getTipo());
            ps.setString(2, alerta.getMensaje());
            ps.setString(3, alerta.getRutaAfectada());
            ps.setTimestamp(4, Timestamp.valueOf(alerta.getFechaHora()));
            ps.setBoolean(5, alerta.isActiva());
            ps.setInt(6, alerta.getPrioridad());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error en insertar: " + e.getMessage());
            throw new RuntimeException("No se pudo insertar la alerta: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en insertar: " + e.getMessage());
            throw new RuntimeException("Error general insertando alerta: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Alerta alerta) {
        String sql = "UPDATE alerta SET tipo=?, mensaje=?, ruta_afectada=?, fecha_hora=?, activa=?, prioridad=? WHERE id = ?";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, alerta.getTipo());
            ps.setString(2, alerta.getMensaje());
            ps.setString(3, alerta.getRutaAfectada());
            ps.setTimestamp(4, Timestamp.valueOf(alerta.getFechaHora()));
            ps.setBoolean(5, alerta.isActiva());
            ps.setInt(6, alerta.getPrioridad());
            ps.setInt(7, alerta.getId());
            
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error en actualizar: " + e.getMessage());
            throw new RuntimeException("No se pudo actualizar la alerta: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en actualizar: " + e.getMessage());
            throw new RuntimeException("Error general actualizando alerta: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM alerta WHERE id = ?";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error en eliminar: " + e.getMessage());
            throw new RuntimeException("No se pudo eliminar la alerta: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en eliminar: " + e.getMessage());
            throw new RuntimeException("Error general eliminando alerta: " + e.getMessage());
        }
    }

    @Override
    public void marcarComoInactiva(int id) {
        String sql = "UPDATE alerta SET activa = false WHERE id = ?";
        
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error en marcarComoInactiva: " + e.getMessage());
            throw new RuntimeException("No se pudo marcar la alerta como inactiva: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error general en marcarComoInactiva: " + e.getMessage());
            throw new RuntimeException("Error general marcando alerta como inactiva: " + e.getMessage());
        }
    }

    private Alerta mapearAlerta(ResultSet rs) throws SQLException {
        return new Alerta(
            rs.getInt("id"),
            rs.getString("tipo"),
            rs.getString("mensaje"),
            rs.getString("ruta_afectada"),
            rs.getTimestamp("fecha_hora").toLocalDateTime(),
            rs.getBoolean("activa"),
            rs.getInt("prioridad")
        );
    }
}