package entidades.personal;

import java.io.Serializable;

/**
 * Entidad que representa una herramienta de trabajo.
 * Contiene solo el estado (datos) de la herramienta.
 */
public class Herramienta implements Serializable {
    public final Long id;
    private String nombre;
    private Boolean certificado_hys;

    public Herramienta(Long id, String nombre, Boolean certificado_hys) {
        this.id = id;
        this.nombre = nombre;
        this.certificado_hys = certificado_hys;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getCertificado() {
        return certificado_hys;
    }

    public void setCertificado(Boolean certificado_hys) {
        this.certificado_hys = certificado_hys;
    }
}
