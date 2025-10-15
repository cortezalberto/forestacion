package excepciones;

import java.io.IOException;

/**
 * Excepción lanzada cuando ocurre un error durante operaciones de persistencia (lectura/escritura).
 * Extiende de ForestacionException para mantener consistencia en el manejo de errores.
 */
public class PersistenciaException extends ForestacionException {

    /**
     * Tipos de operaciones de persistencia.
     */
    public enum TipoOperacion {
        ESCRITURA, LECTURA
    }

    private final TipoOperacion tipoOperacion;

    /**
     * Constructor para archivo no encontrado.
     *
     * @param tipoOperacion Tipo de operación (lectura o escritura)
     * @param nombreArchivo Nombre del archivo que causó el error
     * @param cause Excepción original
     */
    public PersistenciaException(TipoOperacion tipoOperacion, String nombreArchivo, Throwable cause) {
        super(
            tipoOperacion == TipoOperacion.ESCRITURA ? MensajesException.ERROR_CODE_03 : MensajesException.ERROR_CODE_05,
            tipoOperacion == TipoOperacion.ESCRITURA ? MensajesException.ERROR_03_ARCHIVO_NO_ENCONTRADO_ESCRITURA : MensajesException.ERROR_05_ARCHIVO_NO_ENCONTRADO_LECTURA,
            MensajesException.getArchivoNoEncontradoMessage(nombreArchivo),
            cause
        );
        this.tipoOperacion = tipoOperacion;
    }

    /**
     * Constructor para errores de I/O.
     *
     * @param tipoOperacion Tipo de operación (lectura o escritura)
     * @param nombreArchivo Nombre del archivo que causó el error
     * @param ioException Excepción de I/O original
     */
    public static PersistenciaException fromIOException(TipoOperacion tipoOperacion, String nombreArchivo, IOException ioException) {
        return new PersistenciaException(
            tipoOperacion == TipoOperacion.ESCRITURA ? MensajesException.ERROR_CODE_04 : MensajesException.ERROR_CODE_06,
            tipoOperacion == TipoOperacion.ESCRITURA ? MensajesException.ERROR_04_IO_ESCRITURA : MensajesException.ERROR_06_IO_LECTURA,
            MensajesException.getIOErrorMessage(nombreArchivo),
            ioException,
            tipoOperacion
        );
    }

    /**
     * Constructor para error de clase no encontrada durante deserialización.
     *
     * @param nombreArchivo Nombre del archivo que causó el error
     * @param cause Excepción original
     */
    public static PersistenciaException fromClassNotFoundException(String nombreArchivo, ClassNotFoundException cause) {
        return new PersistenciaException(
            MensajesException.ERROR_CODE_07,
            MensajesException.ERROR_07_CLASS_NOT_FOUND,
            MensajesException.getClassNotFoundMessage(nombreArchivo),
            cause,
            TipoOperacion.LECTURA
        );
    }

    /**
     * Constructor privado completo.
     */
    private PersistenciaException(String errorCode, String message, String userMessage, Throwable cause, TipoOperacion tipoOperacion) {
        super(errorCode, message, userMessage, cause);
        this.tipoOperacion = tipoOperacion;
    }

    public TipoOperacion getTipoOperacion() {
        return tipoOperacion;
    }
}
