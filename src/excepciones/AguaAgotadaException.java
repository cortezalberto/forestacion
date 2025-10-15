package excepciones;

/**
 * Excepción lanzada cuando el agua disponible en la plantación es insuficiente para riego.
 * Extiende de ForestacionException para mantener consistencia en el manejo de errores.
 */
public class AguaAgotadaException extends ForestacionException {

    private final double aguaDisponible;
    private final double aguaMinima;

    /**
     * Constructor básico.
     */
    public AguaAgotadaException() {
        super(
            MensajesException.ERROR_CODE_01,
            MensajesException.ERROR_01_AGUA_AGOTADA,
            MensajesException.ERROR_01_AGUA_AGOTADA_USER_MESSAGE
        );
        this.aguaDisponible = 0;
        this.aguaMinima = 10;
    }

    /**
     * Constructor con información detallada de agua.
     *
     * @param aguaDisponible Cantidad de agua disponible actualmente (litros)
     * @param aguaMinima Cantidad mínima de agua requerida (litros)
     */
    public AguaAgotadaException(double aguaDisponible, double aguaMinima) {
        super(
            MensajesException.ERROR_CODE_01,
            MensajesException.ERROR_01_AGUA_AGOTADA,
            MensajesException.getAguaAgotadaDetalladoMessage(aguaDisponible, aguaMinima)
        );
        this.aguaDisponible = aguaDisponible;
        this.aguaMinima = aguaMinima;
    }

    public double getAguaDisponible() {
        return aguaDisponible;
    }

    public double getAguaMinima() {
        return aguaMinima;
    }
}
