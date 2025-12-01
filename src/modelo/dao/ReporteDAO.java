// src/modelo/dao/ReporteDAO.java
package modelo.dao;

import modelo.Reporte;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public interface ReporteDAO {
    List<Reporte> obtenerTodos();
    List<Reporte> obtenerPorTipo(String tipo);
    List<Reporte> obtenerPorFecha(LocalDate fecha);
    Optional<Reporte> obtenerPorId(int id);
    void insertar(Reporte reporte);
    void eliminar(int id);
}