package entidades.personal;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entidad que representa un trabajador.
 * Contiene solo el estado (datos) del trabajador.
 * La lógica de trabajar está en TrabajadorService.
 * REFACTORIZADO: AptoMedico ahora es una clase independiente.
 */
public class Trabajador implements Serializable {
    public final Long dni;
    private String nombre;
    private AptoMedico aptoMedico;
    private List<Tarea> tareas = new ArrayList<>();

    /**
     * Constructor principal del trabajador.
     *
     * @param dni DNI único del trabajador
     * @param nomb Nombre completo del trabajador
     * @param tareas Lista de tareas asignadas
     */
    public Trabajador(Long dni, String nomb, List<Tarea> tareas) {
        this.dni = dni;
        this.nombre = nomb;
        this.tareas = tareas;
        // Inicializar con apto médico por defecto
        this.aptoMedico = new AptoMedico(true, LocalDate.now(), "Estado de salud: bueno");
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public AptoMedico getAptoMedico() {
        return aptoMedico;
    }

    public void setAptoMedico(AptoMedico aptoMedico) {
        this.aptoMedico = aptoMedico;
    }

    /**
     * Retorna una vista inmutable de la lista de tareas.
     * REFACTORIZADO: Protege el estado interno con Collections.unmodifiableList()
     *
     * @return Vista inmutable de las tareas
     */
    public List<Tarea> getTareas() {
        return Collections.unmodifiableList(tareas);
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);  // Copia defensiva
    }

    /**
     * Método de conveniencia para asignar un Apto Médico al trabajador.
     * REFACTORIZADO: Ahora crea instancia de AptoMedico como clase independiente.
     *
     * @param apto Estado de aptitud
     * @param fechaEmision Fecha de emisión del certificado
     * @param observaciones Observaciones médicas
     */
    public void asignarAptoMedico(boolean apto, LocalDate fechaEmision, String observaciones) {
        this.aptoMedico = new AptoMedico(apto, fechaEmision, observaciones);
    }
}
