package entidades.terrenos;

import java.io.Serializable;

/**
 * Entidad que representa una tierra o parcela.
 * Contiene solo el estado (datos) de la tierra.
 * La lógica de negocio está en servicios relacionados.
 */
public class Tierra implements Serializable {
    private Long id;
    private Double superficie;
    private String domicilio;
    private Plantacion finca;

    public Tierra(Long id_padronCatastral, Double superficie, String domicilio) {
        this.id = id_padronCatastral;
        this.superficie = superficie;
        this.domicilio = domicilio;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id_padronCatastral) {
        this.id = id_padronCatastral;
    }

    public Double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public Plantacion getFinca() {
        return finca;
    }

    public void setFinca(Plantacion finca) {
        this.finca = finca;
    }
}
