// src/modelo/Estudiante.java
package modelo;

public class Estudiante {
    private String codigo;
    private String nombre;
    private String email;
    private String telefono;
    private String facultad;
    
    public Estudiante(String codigo, String nombre, String email, String telefono, String facultad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.facultad = facultad;
    }
    
    // Getters y Setters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
    public String getFacultad() { return facultad; }
    
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setFacultad(String facultad) { this.facultad = facultad; }
    
    @Override
    public String toString() {
        return nombre + " (" + codigo + ") - " + facultad;
    }
}