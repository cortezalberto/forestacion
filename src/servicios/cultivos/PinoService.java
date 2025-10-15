package servicios.cultivos;

import entidades.cultivos.Pino;

import java.time.LocalDate;

/**
 * Servicio para operaciones específicas del Pino.
 * Implementa la lógica de negocio estacional del pino.
 */
public class PinoService extends ArbolService {

    /**
     * Secreta resina (comportamiento específico del pino).
     */
    public void secretarResina(Pino pino){
        System.out.println("Estoy secretando resina");
    }

    /**
     * Determina si el pino puede florecer según la estación.
     * @return true si puede florecer (meses 9-12), false en caso contrario
     */
    public boolean florecer(Pino pino) {
        int mes = LocalDate.now().getMonthValue();
        return mes >= 9 && mes <= 12;
    }

    /**
     * Absorbe agua según la estación del año.
     * @param pino El pino que absorbe agua
     * @return Cantidad de agua absorvida
     */
    public int absorverAgua(Pino pino) {
        int mes = LocalDate.now().getMonthValue();
        int agua_absorvida;

        switch (mes){
            case 1,2,3,4,9,10,11,12:
                agua_absorvida = 2;
                break;
            default:
                agua_absorvida = 0;
        }

        pino.setAgua(pino.getAgua() + agua_absorvida);
        return agua_absorvida;
    }

    /**
     * Consume agua y crece según la estación del año.
     * @param pino El pino que consume agua
     * @return Cantidad de agua consumida
     */
    public int consumirAgua(Pino pino) {
        int mes = LocalDate.now().getMonthValue();
        int agua_consumida;

        switch (mes){
            case 1,2,3,4,9,10,11,12:
                agua_consumida = 2;
                crecer(pino, 0.10);
                break;
            case 5,6,7,8:
                agua_consumida = 1;
                break;
            default:
                agua_consumida = 0;
        }

        return agua_consumida;
    }

    /**
     * Muestra los datos específicos del pino.
     * @param pino El pino a mostrar
     */
    public void mostrarDatos(Pino pino) {
        System.out.println("Cultivo " + pino.getClass().getName());
        System.out.println("Variedad: " + pino.getVariedad());
        System.out.println("Altura: " + pino.getAltura());
    }
}
