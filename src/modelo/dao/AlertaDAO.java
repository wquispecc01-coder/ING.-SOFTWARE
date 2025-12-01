// src/modelo/dao/AlertaDAO.java
package modelo.dao;

import modelo.Alerta;
import java.util.List;
import java.util.Optional;

public interface AlertaDAO {
    List<Alerta> obtenerTodas();
    List<Alerta> obtenerActivas();
    List<Alerta> obtenerPorRuta(String ruta);
    Optional<Alerta> obtenerPorId(int id);
    void insertar(Alerta alerta);
    void actualizar(Alerta alerta);
    void eliminar(int id);
    void marcarComoInactiva(int id);
}
