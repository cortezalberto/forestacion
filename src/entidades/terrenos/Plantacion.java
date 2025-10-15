package entidades.terrenos;

import entidades.cultivos.*;
import entidades.personal.Trabajador;
import entidades.cultivos.Cultivo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entidad que representa una plantación o finca.
 * Contiene solo el estado (datos) de la plantación.
 * La lógica de plantar, regar, etc. está en PlantacionService.
 */
public class Plantacion implements Serializable {
    private Long id;
    private String nombre;
    private Integer agua_disponible;
    private Tierra situada_en;
    private List<Cultivo> cultivos;
    private List<Trabajador> trabajadores;

    public Plantacion(Long id, String nombre, int agua, Tierra tierra) {
        this.id = id;
        this.nombre = nombre;
        this.agua_disponible = agua;
        this.situada_en = tierra;
        this.cultivos = new ArrayList<>();
        this.trabajadores = new ArrayList<>();  // REFACTORIZADO: Inicializar para evitar null
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getAgua_disponible() {
        return agua_disponible;
    }

    public void setAgua_disponible(Integer agua_disponible) {
        this.agua_disponible = agua_disponible;
    }

    public Tierra getSituada_en() {
        return situada_en;
    }

    public void setSituada_en(Tierra situada_en) {
        this.situada_en = situada_en;
    }

    /**
     * Retorna una vista inmutable de la lista de cultivos.
     * REFACTORIZADO: Protege el estado interno con Collections.unmodifiableList()
     *
     * @return Vista inmutable de los cultivos
     */
    public List<Cultivo> getCultivos() {
        return Collections.unmodifiableList(this.cultivos);
    }

    public void setCultivos(List<Cultivo> cultivos) {
        this.cultivos = new ArrayList<>(cultivos);  // Copia defensiva
    }

    /**
     * Retorna una vista inmutable de la lista de trabajadores.
     * REFACTORIZADO: Protege el estado interno con Collections.unmodifiableList()
     *
     * @return Vista inmutable de los trabajadores
     */
    public List<Trabajador> getTrabajadores() {
        return Collections.unmodifiableList(this.trabajadores);
    }

    public void setTrabajadores(List<Trabajador> trabajadores) {
        this.trabajadores = new ArrayList<>(trabajadores);  // Copia defensiva
    }

    /**
     * Acceso interno para servicios que necesitan modificar cultivos directamente.
     * Público para uso de servicios, pero documentado como uso interno.
     *
     * @return Lista mutable de cultivos (para uso interno de servicios)
     */
    public List<Cultivo> getCultivosInterno() {
        return this.cultivos;
    }

    /**
     * Acceso interno para servicios que necesitan modificar trabajadores directamente.
     * Público para uso de servicios, pero documentado como uso interno.
     *
     * @return Lista mutable de trabajadores (para uso interno de servicios)
     */
    public List<Trabajador> getTrabajadoresInterno() {
        return this.trabajadores;
    }
}
