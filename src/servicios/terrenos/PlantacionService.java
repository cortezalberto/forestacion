package servicios.terrenos;

import entidades.cultivos.*;
import entidades.terrenos.Plantacion;

import excepciones.AguaAgotadaException;
import excepciones.SuperficieInsuficienteException;
import servicios.cultivos.*;

/**
 * Servicio para operaciones sobre Plantación.
 * Contiene toda la lógica de negocio de plantar, regar y cosechar.
 *
 * REFACTORIZADO: Usa inyección de dependencias y Registry Pattern.
 */
public class PlantacionService {

    // Registry para despacho polimórfico
    private final CultivoServiceRegistry cultivoServiceRegistry;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param cultivoServiceRegistry Registry para operaciones polimórficas sobre cultivos
     */
    public PlantacionService(CultivoServiceRegistry cultivoServiceRegistry) {
        this.cultivoServiceRegistry = cultivoServiceRegistry;
    }

    /**
     * Planta cultivos en la plantación validando superficie disponible.
     *
     * @param plantacion La plantación donde plantar
     * @param especie Tipo de cultivo ("Pino", "Olivo", "Lechuga", "Zanahoria")
     * @param cantidad Cantidad de cultivos a plantar
     * @return true si se plantó exitosamente
     * @throws SuperficieInsuficienteException Si no hay espacio suficiente
     * @throws IllegalArgumentException Si la especie no es reconocida
     */
    public boolean plantar(Plantacion plantacion, String especie, int cantidad)
            throws SuperficieInsuficienteException {

        // Calcular superficie ocupada
        double superficie_ocupada = 0;
        for (Cultivo cultivo_plantado : plantacion.getCultivosInterno()) {
            superficie_ocupada += cultivo_plantado.getSuperficie();
        }

        // Calcular superficie disponible
        double sup_disponible = plantacion.getSituada_en().getSuperficie() - superficie_ocupada;

        // Plantar los cultivos validando espacio
        for (int i = 0; i < cantidad; i++) {
            Cultivo cultivo = crearCultivo(especie);

            if (cultivo == null) {
                throw new IllegalArgumentException("Especie de cultivo no reconocida: " + especie);
            }

            double superficieRequerida = cultivo.getSuperficie();
            sup_disponible -= superficieRequerida;

            if (sup_disponible >= 0) {
                plantacion.getCultivosInterno().add(cultivo);  // Uso de método interno
                System.out.println("Se plantó un/a: " + cultivo.getClass().getSimpleName());
            } else {
                // Lanzar excepción con información detallada
                throw new SuperficieInsuficienteException(
                    cultivo.getClass().getSimpleName(),
                    superficieRequerida,
                    sup_disponible + superficieRequerida  // Superficie antes de restar
                );
            }
        }

        return true;
    }

    /**
     * Factory method para crear cultivos según el tipo.
     *
     * @param especie Nombre de la especie
     * @return Cultivo creado o null si no se reconoce
     */
    private Cultivo crearCultivo(String especie) {
        return switch (especie) {
            case "Pino" -> new Pino("cedro");
            case "Olivo" -> new Olivo(TipoAceituna.NEGRA);
            case "Lechuga" -> new Lechuga("Mantecosa");
            case "Zanahoria" -> new Zanahoria(true);
            default -> null;
        };
    }

    /**
     * Riega todos los cultivos de la plantación.
     *
     * @param plantacion La plantación a regar
     * @return true si se regó exitosamente
     * @throws AguaAgotadaException Si el agua disponible es insuficiente (< 10L)
     */
    public boolean regar(Plantacion plantacion) throws AguaAgotadaException {
        System.out.println("Regando finca: " + plantacion.getNombre());

        final int AGUA_MINIMA = 10;

        for (Cultivo cultivo : plantacion.getCultivosInterno()) {  // Uso de método interno
            int aguaActual = plantacion.getAgua_disponible();

            if (aguaActual > AGUA_MINIMA) {
                int aguaAbsorvida = absorverAguaCultivo(cultivo);
                plantacion.setAgua_disponible(aguaActual - aguaAbsorvida);
            } else {
                // Lanzar excepción con información detallada
                throw new AguaAgotadaException(aguaActual, AGUA_MINIMA);
            }
        }

        return true;
    }

    /**
     * Delega la absorción de agua al servicio específico del cultivo.
     *
     * @param cultivo El cultivo que absorbe agua
     * @return Cantidad de agua absorvida
     */
    private int absorverAguaCultivo(Cultivo cultivo) {
        return cultivoServiceRegistry.absorberAgua(cultivo);
    }

    /**
     * Consume (elimina) todos los cultivos de un tipo específico.
     * Usado durante la cosecha.
     *
     * @param plantacion La plantación
     * @param tipoCultivo Clase del tipo de cultivo a consumir
     * @return true si se consumieron cultivos
     */
    public <T extends Cultivo> boolean consumir(Plantacion plantacion, Class<T> tipoCultivo) {
        // Iterar en reversa para poder eliminar mientras iteramos
        for (int i = plantacion.getCultivosInterno().size() - 1; i >= 0; i--) {  // Uso de método interno
            Cultivo cult = plantacion.getCultivosInterno().get(i);
            if (tipoCultivo.isInstance(cult)) {
                plantacion.getCultivosInterno().remove(i);
            }
        }
        return true;
    }
}
