package servicios.personal;

import entidades.personal.Herramienta;
import entidades.personal.Tarea;
import entidades.personal.Trabajador;

import java.time.LocalDate;
import java.util.Comparator;

/**
 * Servicio para operaciones sobre Trabajador.
 * Contiene lógica de ejecución de tareas.
 * REFACTORIZADO: Actualizado para usar AptoMedico como clase independiente.
 */
public class TrabajadorService {

    /**
     * Ejecuta las tareas asignadas al trabajador para una fecha específica.
     * Solo ejecuta si el trabajador tiene apto médico válido.
     *
     * @param trabajador El trabajador que ejecuta las tareas
     * @param fecha Fecha de las tareas a ejecutar
     * @param util Herramienta a utilizar
     * @return true si se ejecutaron tareas, false si no está apto
     */
    public boolean trabajar(Trabajador trabajador, LocalDate fecha, Herramienta util) {
        if (!trabajador.getAptoMedico().estaApto()) {
            System.out.println("El trabajador " + trabajador.getNombre() +
                    " no puede trabajar - apto médico inválido");
            return false;
        }

        // Crear copia mutable de la lista inmutable antes de ordenar
        java.util.List<Tarea> tareasOrdenadas = new java.util.ArrayList<>(trabajador.getTareas());

        // Ordenar tareas por ID descendente usando clase anónima
        tareasOrdenadas.sort(new Comparator<Tarea>() {
            @Override
            public int compare(Tarea t1, Tarea t2) {
                // Invertimos el orden: t2 comparado con t1
                return t2.getId().compareTo(t1.getId());
            }
        });

        // Ejecutar tareas programadas para hoy
        boolean tareaEjecutada = false;
        for (Tarea t : tareasOrdenadas) {
            if (t.getFecha().isEqual(fecha)) {
                System.out.println("El trabajador " + trabajador.getNombre() +
                        " realizó la tarea " + t.getId() + " " + t.getDescripcion() +
                        " con herramienta: " + util.getNombre());
                t.setEstado(true);
                tareaEjecutada = true;
            }
        }

        return tareaEjecutada;
    }

    /**
     * Asigna o actualiza el apto médico de un trabajador.
     *
     * @param trabajador El trabajador
     * @param apto Estado de aptitud
     * @param fechaEmision Fecha de emisión del certificado
     * @param observaciones Observaciones médicas
     */
    public void asignarAptoMedico(Trabajador trabajador, boolean apto,
                                  LocalDate fechaEmision, String observaciones) {
        trabajador.asignarAptoMedico(apto, fechaEmision, observaciones);
        System.out.println("Apto médico actualizado para: " + trabajador.getNombre());
    }
}
