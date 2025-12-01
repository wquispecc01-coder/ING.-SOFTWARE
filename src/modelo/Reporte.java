// src/modelo/Reporte.java
package modelo;

import java.time.LocalDate;

public class Reporte {
    private int id;
    private String tipo; // "USO_RUTAS", "DEMANDA", "PUNTUALIDAD", "FINANCIERO"
    private LocalDate fechaGeneracion;
    private String titulo;
    private String contenido;
    private String metricas;

    public Reporte(int id, String tipo, LocalDate fechaGeneracion, 
                   String titulo, String contenido, String metricas) {
        this.id = id;
        this.tipo = tipo;
        this.fechaGeneracion = fechaGeneracion;
        this.titulo = titulo;
        this.contenido = contenido;
        this.metricas = metricas;
    }

    // Getters
    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public LocalDate getFechaGeneracion() { return fechaGeneracion; }
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
    public String getMetricas() { return metricas; }

    @Override
    public String toString() {
        return String.format("%s - %s", titulo, fechaGeneracion);
    }
}