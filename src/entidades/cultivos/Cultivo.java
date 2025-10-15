package entidades.cultivos;

import java.io.Serializable;

/**
 * Entidad base para todos los cultivos.
 * Representa el estado común de cualquier cultivo plantado.
 * La lógica de negocio está en CultivoService.
 */
public interface Cultivo extends Serializable {
    Integer EDAD_MAXIMA = 20;

    // Getters de estado
    double getSuperficie();
    Integer getAgua();
    void setAgua(Integer agua);
}
