package excepciones;

/**
 * Excepción base para todas las excepciones del sistema de forestación.
 * Proporciona una jerarquía común y códigos de error estandarizados.
 *
 * Todas las excepciones de negocio deben extender de esta clase para mantener
 * un manejo de errores consistente y profesional.
 */
public class ForestacionException extends Exception {

    private final String errorCode;
    private final String userMessage;

    /**
     * Constructor con código de error y mensaje técnico.
     *
     * @param errorCode Código único del error (ej: "ERROR 01")
     * @param message Mensaje técnico del error
     */
    public ForestacionException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = message;
    }

    /**
     * Constructor con código, mensaje técnico y causa raíz.
     *
     * @param errorCode Código único del error
     * @param message Mensaje técnico del error
     * @param cause Excepción que causó este error
     */
    public ForestacionException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.userMessage = message;
    }

    /**
     * Constructor con código, mensaje técnico y mensaje para usuario.
     *
     * @param errorCode Código único del error
     * @param message Mensaje técnico del error
     * @param userMessage Mensaje amigable para el usuario
     */
    public ForestacionException(String errorCode, String message, String userMessage) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
    }

    /**
     * Constructor completo con todos los parámetros.
     *
     * @param errorCode Código único del error
     * @param message Mensaje técnico del error
     * @param userMessage Mensaje amigable para el usuario
     * @param cause Excepción que causó este error
     */
    public ForestacionException(String errorCode, String message, String userMessage, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
    }

    /**
     * Obtiene el código de error.
     * @return Código de error (ej: "ERROR 01")
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Obtiene el mensaje amigable para el usuario.
     * @return Mensaje para mostrar al usuario
     */
    public String getUserMessage() {
        return userMessage;
    }

    /**
     * Genera un mensaje completo con código y mensaje.
     * @return Mensaje formateado
     */
    public String getFullMessage() {
        return errorCode + " - " + userMessage;
    }

    @Override
    public String toString() {
        return getFullMessage() + (getCause() != null ? " | Causa: " + getCause().getMessage() : "");
    }
}
