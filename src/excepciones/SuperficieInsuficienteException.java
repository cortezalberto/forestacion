package excepciones;

/**
 * Excepción lanzada cuando no hay suficiente superficie disponible para plantar un cultivo.
 * Extiende de ForestacionException para mantener consistencia en el manejo de errores.
 */
public class SuperficieInsuficienteException extends ForestacionException {

    private final String tipoCultivo;
    private final double superficieRequerida;
    private final double superficieDisponible;

    /**
     * Constructor básico con tipo de cultivo.
     *
     * @param tipoCultivo Nombre del tipo de cultivo que no se pudo plantar
     */
    public SuperficieInsuficienteException(String tipoCultivo) {
        super(
            MensajesException.ERROR_CODE_02,
            MensajesException.getSuperficieInsuficienteMessage(tipoCultivo),
            MensajesException.getSuperficieInsuficienteUserMessage(tipoCultivo)
        );
        this.tipoCultivo = tipoCultivo;
        this.superficieRequerida = 0;
        this.superficieDisponible = 0;
    }

    /**
     * Constructor detallado con información de superficies.
     *
     * @param tipoCultivo Nombre del tipo de cultivo
     * @param superficieRequerida Superficie requerida para plantar (m²)
     * @param superficieDisponible Superficie disponible en la plantación (m²)
     */
    public SuperficieInsuficienteException(String tipoCultivo, double superficieRequerida, double superficieDisponible) {
        super(
            MensajesException.ERROR_CODE_02,
            MensajesException.getSuperficieInsuficienteMessage(tipoCultivo),
            MensajesException.getSuperficieInsuficienteDetalladoMessage(tipoCultivo, superficieRequerida, superficieDisponible)
        );
        this.tipoCultivo = tipoCultivo;
        this.superficieRequerida = superficieRequerida;
        this.superficieDisponible = superficieDisponible;
    }

    public String getTipoCultivo() {
        return tipoCultivo;
    }

    public double getSuperficieRequerida() {
        return superficieRequerida;
    }

    public double getSuperficieDisponible() {
        return superficieDisponible;
    }
}
