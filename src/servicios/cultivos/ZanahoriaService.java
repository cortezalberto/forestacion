package servicios.cultivos;

import entidades.cultivos.Zanahoria;

/**
 * Servicio para operaciones específicas de la Zanahoria.
 */
public class ZanahoriaService {

    /**
     * Desarrolla la semilla de la zanahoria.
     * @param zanahoria La zanahoria
     */
    public void desarrollarSemilla(Zanahoria zanahoria) {
        System.out.println("Desarrollando semilla de zanahoria");
    }

    /**
     * Absorbe agua (constante durante todo el año).
     * @param zanahoria La zanahoria que absorbe agua
     * @return Cantidad de agua absorvida (siempre 2L)
     */
    public int absorverAgua(Zanahoria zanahoria) {
        zanahoria.setAgua(zanahoria.getAgua() + 2);
        return 2;
    }

    /**
     * Consume agua (constante durante todo el año).
     * @param zanahoria La zanahoria que consume agua
     * @return Cantidad de agua consumida (siempre 1L)
     */
    public int consumirAgua(Zanahoria zanahoria) {
        zanahoria.setAgua(zanahoria.getAgua() - 1);
        return 1;
    }

    /**
     * Muestra los datos específicos de la zanahoria.
     * @param zanahoria La zanahoria a mostrar
     */
    public void mostrarDatos(Zanahoria zanahoria) {
        System.out.println("Cultivo: " + zanahoria.getClass().getName());
        if (zanahoria.isBabyCarrot())
            System.out.println("Es baby carrot");
    }
}
