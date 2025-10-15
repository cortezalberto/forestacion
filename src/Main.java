import entidades.cultivos.*;
import servicios.cultivos.*;
import entidades.personal.Herramienta;
import entidades.personal.Tarea;
import entidades.personal.Trabajador;
import entidades.terrenos.Plantacion;
import entidades.terrenos.RegistroForestal;
import entidades.terrenos.Tierra;
import excepciones.AguaAgotadaException;
import excepciones.ForestacionException;
import excepciones.PersistenciaException;
import excepciones.SuperficieInsuficienteException;
import riego.control.ControlRiegoTask;
import riego.sensores.HumedadReaderTask;
import riego.sensores.TemperaturaReaderTask;
import servicios.negocio.Box;
import servicios.negocio.FincasService;
import servicios.personal.TrabajadorService;
import servicios.terrenos.PlantacionService;
import servicios.terrenos.RegistroForestalService;
import servicios.terrenos.TierraService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("==============================================");
            System.out.println("EJEMPLO: PATRÓN ENTITY-SERVICE");
            System.out.println("==============================================\n");

            // ============================================
            // INICIALIZAR SERVICIOS (REFACTORIZADO: Dependency Injection)
            // ============================================

            // Crear servicios de cultivos individuales
            PinoService pinoService = new PinoService();
            OlivoService olivoService = new OlivoService();
            LechugaService lechugaService = new LechugaService();
            ZanahoriaService zanahoriaService = new ZanahoriaService();

            // Crear el Registry Pattern
            CultivoServiceRegistry cultivoServiceRegistry = new CultivoServiceRegistry(
                    pinoService, olivoService, lechugaService, zanahoriaService);

            // Inyectar dependencias en servicios
            TierraService tierraService = new TierraService();
            PlantacionService plantacionService = new PlantacionService(cultivoServiceRegistry);
            RegistroForestalService registroService = new RegistroForestalService(cultivoServiceRegistry);
            TrabajadorService trabajadorService = new TrabajadorService();
            FincasService fincasService = new FincasService(plantacionService, cultivoServiceRegistry);

            // ============================================
            // 1. CREAR TIERRA Y PLANTACIÓN (usando servicio)
            // ============================================
            System.out.println("1. Creando tierra con plantación...");

            Tierra terreno = tierraService.crearTierraConPlantacion(
                    1L, 10000.0, "Agrelo, Mendoza", "Finca del Madero");
            Plantacion plantacion = terreno.getFinca();

            // ============================================
            // 2. CREAR REGISTRO FORESTAL
            // ============================================
            System.out.println("\n2. Creando registro forestal...");
            RegistroForestal registro = new RegistroForestal(
                    1L, terreno, plantacion, "Juan Perez", 50309233.55);

            // ============================================
            // 3. PLANTAR CULTIVOS (usando servicio)
            // ============================================
            System.out.println("\n3. Plantando cultivos...");
            plantacionService.plantar(plantacion, "Pino", 5);
            plantacionService.plantar(plantacion, "Olivo", 5);
            plantacionService.plantar(plantacion, "Lechuga", 5);
            plantacionService.plantar(plantacion, "Zanahoria", 5);

            // ============================================
            // 4. SISTEMA DE RIEGO AUTOMATIZADO
            // ============================================
            System.out.println("\n4. Iniciando sistema de riego automatizado...");
            TemperaturaReaderTask tareaTemp = new TemperaturaReaderTask();
            HumedadReaderTask tareaHum = new HumedadReaderTask();
            ControlRiegoTask tareaControl = new ControlRiegoTask(tareaTemp, tareaHum, plantacion, plantacionService);

            ExecutorService executor = Executors.newFixedThreadPool(3);
            try {
                executor.submit(tareaTemp);
                executor.submit(tareaHum);
                executor.submit(tareaControl);

                // ============================================
                // 5. GESTIÓN DE TRABAJADORES (usando servicio)
                // ============================================
                System.out.println("\n5. Gestionando trabajadores...");
                List<Tarea> tareas = new ArrayList<>();
                tareas.add(new Tarea(1, LocalDate.now(), "Desmalezar"));
                tareas.add(new Tarea(2, LocalDate.now(), "Abonar"));
                tareas.add(new Tarea(3, LocalDate.now(), "Marcar surcos"));

                List<Trabajador> trabajadores = new ArrayList<>();
                trabajadores.add(new Trabajador(43888734L, "Juan Perez", tareas));
                trabajadores.add(new Trabajador(40222333L, "María López", tareas));

                plantacion.setTrabajadores(trabajadores);

                // Asignar apto médico explícitamente (usando servicio)
                System.out.println("\n5.1. Asignando apto médico a trabajadores...");
                trabajadorService.asignarAptoMedico(
                        trabajadores.get(0),
                        true,
                        LocalDate.now(),
                        "Estado de salud: excelente"
                );

                // Trabajador ejecuta tareas (usando servicio)
                System.out.println("\n5.2. Ejecutando tareas del trabajador...");
                trabajadorService.trabajar(
                        trabajadores.get(0),
                        LocalDate.now(),
                        new Herramienta(1L, "Pala", true)
                );

                // ============================================
                // 6. SERVICIOS DE FINCAS (usando servicio)
                // ============================================
                System.out.println("\n6. Usando servicios de fincas...");
                fincasService.addFinca(registro);

                // Fumigar
                fincasService.fumigar(1L, "insecto organico");

                // Cosechar y empaquetar (tipo-seguro)
                System.out.println("\n7. Cosechando cultivos...");
                Box<? extends Cultivo> caja1 = fincasService.cosecharYempaquetar(Lechuga.class);
                caja1.mostrarContenidoCaja();

                Box<? extends Cultivo> caja2 = fincasService.cosecharYempaquetar(Pino.class);
                caja2.mostrarContenidoCaja();

                // ============================================
                // 8. PERSISTENCIA (usando servicio)
                // ============================================
                System.out.println("\n8. Persistiendo registro...");
                registroService.persistir(registro);

                // Leer registro
                System.out.println("\n9. Leyendo registro persistido...");
                RegistroForestal registro_leido = RegistroForestalService.leerRegistro("Juan Perez");
                registroService.mostrarDatos(registro_leido);

                // ============================================
                // 10. DETENER SISTEMA DE RIEGO
                // ============================================
                System.out.println("\n10. Deteniendo sistema de riego...");
                Thread.sleep(20000);
                tareaTemp.detener();
                tareaHum.detener();
                tareaControl.detener();
            } finally {
                // Asegurar que el executor siempre se cierre
                executor.shutdownNow();
            }

            System.out.println("\n==============================================");
            System.out.println("EJEMPLO COMPLETADO EXITOSAMENTE");
            System.out.println("==============================================");

        } catch (SuperficieInsuficienteException e) {
            // Excepción de negocio: superficie insuficiente
            System.err.println("\n" + e.getFullMessage());
            System.err.println("Detalles: " + e.getUserMessage());
            if (e.getSuperficieRequerida() > 0) {
                System.err.println(String.format("  - Superficie requerida: %.2f m²", e.getSuperficieRequerida()));
                System.err.println(String.format("  - Superficie disponible: %.2f m²", e.getSuperficieDisponible()));
            }
        } catch (PersistenciaException e) {
            // Excepción de negocio: error de persistencia
            System.err.println("\n" + e.getFullMessage());
            System.err.println("Detalles: " + e.getUserMessage());
            System.err.println("Tipo de operación: " + e.getTipoOperacion());
            if (e.getCause() != null) {
                System.err.println("Causa: " + e.getCause().getMessage());
            }
        } catch (InterruptedException e) {
            System.err.println("\nOperación interrumpida: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restaurar el estado de interrupción
        } catch (IllegalArgumentException e) {
            // Validación de argumentos
            System.err.println("\nError de validación: " + e.getMessage());
        } catch (Exception e) {
            // Error no esperado
            System.err.println("\nError inesperado del sistema");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
