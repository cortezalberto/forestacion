package servicios.terrenos;

import entidades.terrenos.Plantacion;
import entidades.terrenos.Tierra;

/**
 * Servicio para operaciones sobre Tierra.
 * Incluye lógica de creación e inicialización.
 */
public class TierraService {

    /**
     * Crea una nueva Tierra e inicializa automáticamente su plantación.
     * Factory method que encapsula la creación completa.
     *
     * @param id_padronCatastral ID del padrón catastral
     * @param superficie Superficie en m²
     * @param domicilio Ubicación de la tierra
     * @param nombrePlantacion Nombre de la finca/plantación
     * @return Tierra completamente inicializada con su plantación
     */
    public Tierra crearTierraConPlantacion(Long id_padronCatastral, Double superficie,
                                          String domicilio, String nombrePlantacion) {
        Tierra tierra = new Tierra(id_padronCatastral, superficie, domicilio);

        // Crear plantación asociada automáticamente
        Plantacion plantacion = new Plantacion(1L, nombrePlantacion, 100000, tierra);
        tierra.setFinca(plantacion);

        System.out.println("Tierra creada: " + domicilio + " con plantación: " + nombrePlantacion);
        return tierra;
    }
}
