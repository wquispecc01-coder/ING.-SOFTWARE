package modelo;

import java.time.LocalDateTime;

public class PrediccionView {
    private final int etaMin;
    private final Integer precisionPct;    // puede venir null
    private final Integer busesEnRuta;     // puede venir null
    private final LocalDateTime fechaHora;

    public PrediccionView(int etaMin, Integer precisionPct, Integer busesEnRuta, LocalDateTime fechaHora) {
        this.etaMin = etaMin;
        this.precisionPct = precisionPct;
        this.busesEnRuta = busesEnRuta;
        this.fechaHora = fechaHora;
    }

    public int getEtaMin() { return etaMin; }
    public Integer getPrecisionPct() { return precisionPct; }
    public Integer getBusesEnRuta() { return busesEnRuta; }
    public LocalDateTime getFechaHora() { return fechaHora; }
}
