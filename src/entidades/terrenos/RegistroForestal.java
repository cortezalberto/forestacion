package entidades.terrenos;

import java.io.Serializable;

/**
 * Entidad que representa un registro forestal catastral.
 * Contiene solo el estado (datos) del registro.
 * La lógica de persistencia está en RegistroForestalService.
 */
public class RegistroForestal implements Serializable {
    private Long id_padron;
    private final Tierra tierra;
    private final Plantacion plantacion;
    private String propietario;
    private Double avaluo;

    public RegistroForestal(Long id_padron, Tierra tierra, Plantacion plantacion,
                           String propietario, Double avaluo) {
        this.id_padron = id_padron;
        this.tierra = tierra;
        this.plantacion = plantacion;
        this.propietario = propietario;
        this.avaluo = avaluo;
    }

    // Getters y Setters
    public Plantacion getPlantacion() {
        return plantacion;
    }

    public Long getId_padron() {
        return id_padron;
    }

    public void setId_padron(Long id_padron) {
        this.id_padron = id_padron;
    }

    public Tierra getTierra() {
        return tierra;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public Double getAvaluo() {
        return avaluo;
    }

    public void setAvaluo(Double avaluo) {
        this.avaluo = avaluo;
    }
}
