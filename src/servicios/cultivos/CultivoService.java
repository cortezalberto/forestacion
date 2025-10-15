package servicios.cultivos;

import entidades.cultivos.Cultivo;

/**
 * Servicio base para operaciones comunes de cultivos.
 * Contiene la lógica de negocio relacionada con cultivos.
 */
public class CultivoService {

    /**
     * Muestra los datos de un cultivo en consola.
     * @param cultivo El cultivo a mostrar
     */
    public void mostrarDatos(Cultivo cultivo) {
        System.out.println("Cultivo: " + cultivo.getClass().getName());
        System.out.println("Superficie: " + cultivo.getSuperficie() + " m²");
        System.out.println("Agua almacenada: " + cultivo.getAgua() + " L");
    }
}
