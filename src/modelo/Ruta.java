// src/modelo/Ruta.java
package modelo;

public class Ruta {

    private String id;
    private String nombre;
    private String descripcion;
    private int tiempoEstimado;
    private int capacidad;

    public Ruta(String id, String nombre, String descripcion, int tiempoEstimado, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tiempoEstimado = tiempoEstimado;
        this.capacidad = capacidad;
    }


    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getTiempoEstimado() {
        return tiempoEstimado;
    }

    public int getCapacidad() {
        return capacidad;
    }

 
    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTiempoEstimado(int tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }


    public int getTiempoEstimadoMin() {
        return this.tiempoEstimado;
    }

    @Override
    public String toString() {
        return nombre + " - " + tiempoEstimado + " min";
    }
}
