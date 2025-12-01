package modelo.impl;

import modelo.PrediccionView;
import modelo.dao.PrediccionDAO;
import modelo.util.Conexion;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.Optional;

public class PrediccionDAOImpl implements PrediccionDAO {

    private static final String SQL_ULTIMA = """
        SELECT eta_min, precision_pct, buses_en_ruta, fecha_hora
        FROM prediccion
        WHERE id_ruta = ?
        ORDER BY fecha_hora DESC
        LIMIT 1
    """;

    // NUEVO
    private static final String SQL_INSERT = """
        INSERT INTO prediccion (id_ruta, fecha_hora, eta_min, precision_pct, buses_en_ruta)
        VALUES (?, NOW(), ?, ?, ?)
    """;

    @Override
    public Optional<PrediccionView> ultimaPorRuta(int idRuta) {
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_ULTIMA)) {

            ps.setInt(1, idRuta);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int eta = rs.getInt("eta_min");
                    Integer prec = (Integer) rs.getObject("precision_pct");
                    Integer buses = (Integer) rs.getObject("buses_en_ruta");
                    Timestamp ts = rs.getTimestamp("fecha_hora");
                    LocalDateTime fh = (ts != null) ? ts.toLocalDateTime() : null;

                    return Optional.of(new PrediccionView(eta, prec, buses, fh));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error consultando última predicción para ruta " + idRuta, e);
        }
        return Optional.empty();
    }

    @Override
    public void insertar(int idRuta, int etaMin, Integer precisionPct, Integer busesEnRuta) {
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(SQL_INSERT)) {

            ps.setInt(1, idRuta);
            ps.setInt(2, etaMin);
            if (precisionPct == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, precisionPct);
            if (busesEnRuta == null) ps.setNull(4, Types.TINYINT); else ps.setInt(4, busesEnRuta);

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error insertando predicción", e);
        }
    }
}
