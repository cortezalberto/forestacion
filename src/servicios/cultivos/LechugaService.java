package servicios.cultivos;

import entidades.cultivos.Lechuga;

/**
 * Servicio para operaciones específicas de la Lechuga.
 */
public class LechugaService {

    /**
     * Desarrolla la semilla de la lechuga.
     * @param lechuga La lechuga
     */
    public void desarrollarSemilla(Lechuga lechuga) {
        System.out.println("Desarrollando semilla de lechuga");
    }

    /**
     * Absorbe agua (constante durante todo el año).
     * @param lechuga La lechuga que absorbe agua
     * @return Cantidad de agua absorvida (siempre 1L)
     */
    public int absorverAgua(Lechuga lechuga) {
        lechuga.setAgua(lechuga.getAgua() + 1);
        return 1;
    }

    /**
     * Consume agua (constante durante todo el año).
     * @param lechuga La lechuga que consume agua
     * @return Cantidad de agua consumida (siempre 1L)
     */
    public int consumirAgua(Lechuga lechuga) {
        lechuga.setAgua(lechuga.getAgua() - 1);
        return 1;
    }

    /**
     * Muestra los datos específicos de la lechuga.
     * @param lechuga La lechuga a mostrar
     */
    public void mostrarDatos(Lechuga lechuga) {
        System.out.println("Cultivo: " + lechuga.getClass().getName());
        System.out.println("Variedad: " + lechuga.getVariedad());
    }
}
