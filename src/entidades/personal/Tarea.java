package entidades.personal;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Entidad que representa una tarea asignada a un trabajador.
 * Contiene solo el estado (datos) de la tarea.
 */
public class Tarea implements Serializable {
    private Long id;
    private LocalDate fecha;
    private String descripcion;
    private boolean estado;

    public Tarea(long id, LocalDate fecha, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = false;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
