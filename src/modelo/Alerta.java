// src/modelo/Alerta.java
package modelo;

import java.time.LocalDateTime;

public class Alerta {
    private int id;
    private String tipo; // "TRAFICO", "DEMORA", "ACCIDENTE", "LLUVIA"
    private String mensaje;
    private String rutaAfectada;
    private LocalDateTime fechaHora;
    private boolean activa;
    private int prioridad; // 1-5, donde 5 es máxima prioridad

    public Alerta(int id, String tipo, String mensaje, String rutaAfectada, 
                 LocalDateTime fechaHora, boolean activa, int prioridad) {
        this.id = id;
        this.tipo = tipo;
        this.mensaje = mensaje;
        this.rutaAfectada = rutaAfectada;
        this.fechaHora = fechaHora;
        this.activa = activa;
        this.prioridad = prioridad;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getMensaje() { return mensaje; }
    public String getRutaAfectada() { return rutaAfectada; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public boolean isActiva() { return activa; }
    public int getPrioridad() { return prioridad; }

    public void setActiva(boolean activa) { this.activa = activa; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s", tipo, rutaAfectada, mensaje);
    }
}