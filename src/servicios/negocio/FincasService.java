package servicios.negocio;

import entidades.cultivos.*;
import entidades.terrenos.RegistroForestal;
import riego.control.ControlRiegoTask;
import riego.sensores.HumedadReaderTask;
import riego.sensores.TemperaturaReaderTask;
import servicios.cultivos.*;
import servicios.terrenos.PlantacionService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Servicio de orquestación para gestión de múltiples fincas.
 * Coordina operaciones entre diferentes dominios (cultivos, riego, plantaciones).
 *
 * REFACTORIZADO: Usa inyección de dependencias y Registry Pattern.
 */
public class FincasService {

    private List<RegistroForestal> fincas = new ArrayList<>();

    // Servicios colaboradores (inyectados)
    private final PlantacionService plantacionService;
    private final CultivoServiceRegistry cultivoServiceRegistry;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param plantacionService Servicio para operaciones de plantación
     * @param cultivoServiceRegistry Registry para operaciones polimórficas sobre cultivos
     */
    public FincasService(PlantacionService plantacionService,
                         CultivoServiceRegistry cultivoServiceRegistry) {
        this.plantacionService = plantacionService;
        this.cultivoServiceRegistry = cultivoServiceRegistry;
    }

    public void addFinca(RegistroForestal finca) {
        fincas.add(finca);
    }

    public void removerFinca(RegistroForestal finca) {
        fincas.remove(finca);
    }

    /**
     * Fumiga todos los cultivos de una finca específica.
     *
     * @param id_finca ID de la finca a fumigar
     * @param insecticida Tipo de insecticida a aplicar
     */
    public void fumigar(Long id_finca, String insecticida) {
        for (RegistroForestal finca : fincas) {
            if (finca.getPlantacion().getId().equals(id_finca)) {
                for (Cultivo c : finca.getPlantacion().getCultivos()) {
                    System.out.println("Se esta fumigando el cultivo:");
                    mostrarDatosCultivo(c);
                    System.out.println("Con el insecticida: " + insecticida);
                }
            }
        }
    }

    /**
     * Activa el sistema de riego automatizado para todas las fincas.
     *
     * @throws InterruptedException Si el hilo es interrumpido
     */
    public void regar() throws InterruptedException {
        for (RegistroForestal finca : fincas) {
            TemperaturaReaderTask tareaTemp = new TemperaturaReaderTask();
            HumedadReaderTask tareaHum = new HumedadReaderTask();
            ControlRiegoTask tareaControl = new ControlRiegoTask(
                    tareaTemp, tareaHum, finca.getPlantacion(), plantacionService);  // Inyectar servicio

            ExecutorService executor = Executors.newFixedThreadPool(3);
            executor.submit(tareaTemp);
            executor.submit(tareaHum);
            executor.submit(tareaControl);

            // Lo dejamos correr un tiempo
            Thread.sleep(20000);

            // Al terminar, detenemos todos los hilos
            tareaTemp.detener();
            tareaHum.detener();
            tareaControl.detener();
            executor.shutdownNow();
        }
    }

    /**
     * Cosecha todos los cultivos de un tipo específico y los empaqueta.
     * Usa generics con bounded wildcards para tipo-seguridad.
     *
     * @param tipoCultivo Clase del tipo de cultivo a cosechar
     * @return Box con los cultivos cosechados
     */
    public <T extends Cultivo> Box<T> cosecharYempaquetar(Class<T> tipoCultivo) {
        Box<T> caja = new Box<>();

        for (RegistroForestal finca : fincas) {
            for (Cultivo cult : finca.getPlantacion().getCultivos()) {
                if (tipoCultivo.isInstance(cult)) {
                    caja.addItem((T) cult);
                }
            }
            plantacionService.consumir(finca.getPlantacion(), tipoCultivo);
            System.out.println("Se cosecharon los/las " + tipoCultivo.getSimpleName() +
                    "s de la finca " + finca.getPlantacion().getNombre());
        }
        return caja;
    }

    /**
     * Delega mostrar datos al servicio específico del cultivo.
     * REFACTORIZADO: Usa Registry Pattern eliminando instanceof cascades.
     */
    private void mostrarDatosCultivo(Cultivo cultivo) {
        cultivoServiceRegistry.mostrarDatos(cultivo);
    }
}
