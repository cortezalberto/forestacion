package servicios.negocio;

import entidades.cultivos.Cultivo;

import java.util.ArrayList;
import java.util.List;

/**
 * Contenedor genérico tipo-seguro para cultivos cosechados.
 * Funciona como DTO (Data Transfer Object).
 */
public class Box<T extends Cultivo> {
    private Long id;
    private List<T> productos = new ArrayList<>();

    public void addItem(T producto) {
        productos.add(producto);
    }

    public List<T> getItems() {
        return productos;
    }

    public void mostrarContenidoCaja() {
        System.out.println("CONTENIDO DE LA CAJA");
        System.out.println("____________________");
        for (Cultivo c : this.getItems()) {
            System.out.println("Cultivo: " + c.getClass().getSimpleName());
        }
    }
}
