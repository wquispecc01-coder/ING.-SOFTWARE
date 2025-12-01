package modelo.impl;

import modelo.dao.RutaDAO;
import modelo.Ruta;
import modelo.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RutaDAOImpl implements RutaDAO {

    private static final String SQL_LISTAR = """
        SELECT id, codigo, nombre, descripcion, tiempo_estimado_min, capacidad
        FROM ruta
        ORDER BY nombre
    """;

    private static final String SQL_BUSCAR_POR_ID = """
        SELECT id, codigo, nombre, descripcion, tiempo_estimado_min, capacidad
        FROM ruta
        WHERE id = ?
    """;

    // NUEVO
    private static final String SQL_INSERTAR = """
        INSERT INTO ruta (codigo, nombre, descripcion, tiempo_estimado_min, capacidad)
        VALUES (?, ?, ?, ?, ?)
    """;

    @Override
    public List<Ruta> listar() {
        List<Ruta> rutas = new ArrayList<>();
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(SQL_LISTAR); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Ruta r = new Ruta(
                        String.valueOf(rs.getInt("id")),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("tiempo_estimado_min"),
                        rs.getInt("capacidad")
                );
                rutas.add(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listando rutas", e);
        }
        return rutas;
    }

    @Override
    public Optional<Ruta> buscarPorId(int id) {
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(SQL_BUSCAR_POR_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Ruta r = new Ruta(
                            String.valueOf(rs.getInt("id")),
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getInt("tiempo_estimado_min"),
                            rs.getInt("capacidad")
                    );
                    return Optional.of(r);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error buscando ruta por id: " + id, e);
        }
        return Optional.empty();
    }

    @Override
    public int insertar(String codigo, String nombre, String descripcion, Integer tiempoEstimadoMin, Integer capacidad) {
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, descripcion);
            if (tiempoEstimadoMin == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, tiempoEstimadoMin);
            }
            if (capacidad == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, capacidad);
            }

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se insertó la ruta");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
            throw new SQLException("No se obtuvo el ID generado");
        } catch (SQLException e) {
            throw new RuntimeException("Error insertando ruta", e);
        }
    }

    @Override
    public void eliminar(int idRuta) {
        String sql = "DELETE FROM ruta WHERE id = ?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idRuta);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error eliminando ruta con ID " + idRuta, e);
        }
    }
}
