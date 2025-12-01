package modelo.dao;

import java.util.Optional;
import modelo.PrediccionView;

public interface PrediccionDAO {
    Optional<PrediccionView> ultimaPorRuta(int idRuta);

    // NUEVO: inserta una predicción
    void insertar(int idRuta, int etaMin, Integer precisionPct, Integer busesEnRuta);
}
