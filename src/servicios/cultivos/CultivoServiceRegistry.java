package servicios.cultivos;

import entidades.cultivos.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Registry Pattern para eliminar cadenas de instanceof.
 * Centraliza el despacho polimórfico a servicios específicos de cultivos.
 *
 * Beneficios:
 * - Cumple con el principio Open/Closed
 * - Agregar nuevos cultivos no requiere modificar código existente
 * - Elimina código repetitivo
 */
public class CultivoServiceRegistry {

    private final Map<Class<? extends Cultivo>, Function<Cultivo, Integer>> absorberAguaHandlers;
    private final Map<Class<? extends Cultivo>, java.util.function.Consumer<Cultivo>> mostrarDatosHandlers;

    // Referencias a los servicios
    private final PinoService pinoService;
    private final OlivoService olivoService;
    private final LechugaService lechugaService;
    private final ZanahoriaService zanahoriaService;

    /**
     * Constructor que registra todos los servicios de cultivos disponibles.
     */
    public CultivoServiceRegistry(PinoService pinoService,
                                   OlivoService olivoService,
                                   LechugaService lechugaService,
                                   ZanahoriaService zanahoriaService) {
        this.pinoService = pinoService;
        this.olivoService = olivoService;
        this.lechugaService = lechugaService;
        this.zanahoriaService = zanahoriaService;

        this.absorberAguaHandlers = new HashMap<>();
        this.mostrarDatosHandlers = new HashMap<>();

        // Registrar handlers para absorber agua
        absorberAguaHandlers.put(Pino.class, c -> pinoService.absorverAgua((Pino) c));
        absorberAguaHandlers.put(Olivo.class, c -> olivoService.absorverAgua((Olivo) c));
        absorberAguaHandlers.put(Lechuga.class, c -> lechugaService.absorverAgua((Lechuga) c));
        absorberAguaHandlers.put(Zanahoria.class, c -> zanahoriaService.absorverAgua((Zanahoria) c));

        // Registrar handlers para mostrar datos
        mostrarDatosHandlers.put(Pino.class, c -> pinoService.mostrarDatos((Pino) c));
        mostrarDatosHandlers.put(Olivo.class, c -> olivoService.mostrarDatos((Olivo) c));
        mostrarDatosHandlers.put(Lechuga.class, c -> lechugaService.mostrarDatos((Lechuga) c));
        mostrarDatosHandlers.put(Zanahoria.class, c -> zanahoriaService.mostrarDatos((Zanahoria) c));
    }

    /**
     * Absorbe agua para cualquier cultivo usando su servicio específico.
     *
     * @param cultivo El cultivo que absorbe agua
     * @return Cantidad de agua absorvida
     */
    public int absorberAgua(Cultivo cultivo) {
        Function<Cultivo, Integer> handler = absorberAguaHandlers.get(cultivo.getClass());
        if (handler == null) {
            throw new IllegalArgumentException("No hay servicio registrado para: " + cultivo.getClass().getName());
        }
        return handler.apply(cultivo);
    }

    /**
     * Muestra los datos de cualquier cultivo usando su servicio específico.
     *
     * @param cultivo El cultivo a mostrar
     */
    public void mostrarDatos(Cultivo cultivo) {
        java.util.function.Consumer<Cultivo> handler = mostrarDatosHandlers.get(cultivo.getClass());
        if (handler == null) {
            throw new IllegalArgumentException("No hay servicio registrado para: " + cultivo.getClass().getName());
        }
        handler.accept(cultivo);
    }
}
