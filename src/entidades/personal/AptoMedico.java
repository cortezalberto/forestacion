package entidades.personal;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Entidad que representa la certificación médica de un trabajador.
 * Contiene solo el estado (datos) del apto médico.
 * REFACTORIZADO: Extraída de clase interna de Trabajador a clase independiente.
 */
public class AptoMedico implements Serializable {
    private boolean apto;
    private LocalDate fechaEmision;
    private String observaciones;

    /**
     * Constructor completo para crear un apto médico.
     *
     * @param apto Estado de aptitud (true = apto, false = no apto)
     * @param fechaEmision Fecha de emisión del certificado médico
     * @param observaciones Observaciones médicas del certificado
     */
    public AptoMedico(boolean apto, LocalDate fechaEmision, String observaciones) {
        this.apto = apto;
        this.fechaEmision = fechaEmision;
        this.observaciones = observaciones;
    }

    // Getters y Setters

    /**
     * Verifica si el trabajador está apto médicamente.
     *
     * @return true si está apto, false si no está apto
     */
    public boolean estaApto() {
        return apto;
    }

    public void setApto(boolean apto) {
        this.apto = apto;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * Genera un resumen legible del apto médico.
     *
     * @return String con formato: "Apto: [estado] | Fecha: [fecha] | Obs: [observaciones]"
     */
    public String getResumen() {
        return "Apto: " + apto + " | Fecha: " + fechaEmision +
                " | Obs: " + observaciones;
    }
}
