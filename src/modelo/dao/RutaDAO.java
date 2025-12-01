package modelo.dao;

import java.util.List;
import java.util.Optional;
import modelo.Ruta;

public interface RutaDAO {
    List<Ruta> listar();
    Optional<Ruta> buscarPorId(int id);

    // NUEVO: inserta y retorna el id autogenerado
    int insertar(String codigo, String nombre, String descripcion, Integer tiempoEstimadoMin, Integer capacidad);
    void eliminar(int idRuta);

}
