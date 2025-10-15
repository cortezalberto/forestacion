package servicios.cultivos;

import entidades.cultivos.Olivo;

import java.time.LocalDate;

/**
 * Servicio para operaciones específicas del Olivo.
 * Implementa la lógica de negocio estacional del olivo.
 */
public class OlivoService extends ArbolService {

    /**
     * Cosecha el olivo si está en temporada (meses 5-7).
     * @param olivo El olivo a cosechar
     * @return true si se pudo cosechar, false si no es temporada
     */
    public boolean cosechar(Olivo olivo){
        int mes = LocalDate.now().getMonthValue();
        if (mes > 4 && mes < 8) {
            System.out.println("Se ha cosechado este olivo");
            return true;
        }
        return false;
    }

    /**
     * Determina si el olivo puede florecer según la estación.
     * @param olivo El olivo
     * @return true si puede florecer (meses 9-12), false en caso contrario
     */
    public boolean florecer(Olivo olivo) {
        int mes = LocalDate.now().getMonthValue();
        return mes >= 9 && mes <= 12;
    }

    /**
     * Absorbe agua según la estación del año.
     * @param olivo El olivo que absorbe agua
     * @return Cantidad de agua absorvida
     */
    public int absorverAgua(Olivo olivo) {
        int mes = LocalDate.now().getMonthValue();
        int agua_absorvida;

        switch (mes){
            case 1,2,3,4,9,10,11,12:
                agua_absorvida = 1;
                break;
            default:
                agua_absorvida = 0;
        }

        olivo.setAgua(olivo.getAgua() + agua_absorvida);
        return agua_absorvida;
    }

    /**
     * Consume agua y crece según la estación del año.
     * @param olivo El olivo que consume agua
     * @return Cantidad de agua consumida
     */
    public int consumirAgua(Olivo olivo) {
        int mes = LocalDate.now().getMonthValue();
        int agua_consumida;

        switch (mes){
            case 1,2,3,4,9,10,11,12:
                agua_consumida = 2;
                crecer(olivo, 0.01);
                break;
            case 5,6,7,8:
                agua_consumida = 1;
                break;
            default:
                agua_consumida = 0;
        }

        olivo.setAgua(olivo.getAgua() - agua_consumida);
        return agua_consumida;
    }

    /**
     * Muestra los datos específicos del olivo.
     * @param olivo El olivo a mostrar
     */
    public void mostrarDatos(Olivo olivo) {
        System.out.println("Cultivo " + olivo.getClass().getName());
        System.out.println("Fruto: " + olivo.getFruto().name());
        System.out.println("Altura: " + olivo.getAltura());
    }
}
