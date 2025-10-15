package excepciones;

/**
 * Clase centralizadora de todos los mensajes de excepciones del sistema.
 * Proporciona constantes y métodos para mantener consistencia en los mensajes de error.
 *
 * Esta clase sigue el patrón de utilidades con constructor privado para evitar instanciación.
 */
public class MensajesException {

    // ============================================
    // CÓDIGOS DE ERROR
    // ============================================

    public static final String ERROR_CODE_00 = "ERROR 00";
    public static final String ERROR_CODE_01 = "ERROR 01";
    public static final String ERROR_CODE_02 = "ERROR 02";
    public static final String ERROR_CODE_03 = "ERROR 03";
    public static final String ERROR_CODE_04 = "ERROR 04";
    public static final String ERROR_CODE_05 = "ERROR 05";
    public static final String ERROR_CODE_06 = "ERROR 06";
    public static final String ERROR_CODE_07 = "ERROR 07";

    // ============================================
    // ERRORES GENERALES
    // ============================================

    /** ERROR 00: Error genérico no identificado */
    public static final String ERROR_00_NO_IDENTIFICADO =
            "Se produjo un error no identificado en el sistema";

    // ============================================
    // ERRORES DE RIEGO Y AGUA
    // ============================================

    /** ERROR 01: Agua agotada en la plantación */
    public static final String ERROR_01_AGUA_AGOTADA =
            "Se agotó el agua disponible en la finca";

    public static final String ERROR_01_AGUA_AGOTADA_USER_MESSAGE =
            "No hay suficiente agua disponible para continuar el riego. Nivel de agua crítico.";

    /**
     * Genera mensaje detallado de agua agotada.
     * @param aguaDisponible Agua disponible en litros
     * @param aguaMinima Agua mínima requerida en litros
     * @return Mensaje formateado
     */
    public static String getAguaAgotadaDetalladoMessage(double aguaDisponible, double aguaMinima) {
        return String.format("Agua insuficiente para riego. Disponible: %.2f L, Mínimo requerido: %.2f L",
                           aguaDisponible, aguaMinima);
    }

    // ============================================
    // ERRORES DE SUPERFICIE Y PLANTACIÓN
    // ============================================

    /** ERROR 02: Superficie insuficiente para plantar */
    public static final String ERROR_02_SUPERFICIE_INSUFICIENTE_PREFIX =
            "No se pudo plantar: ";

    public static final String ERROR_02_SUPERFICIE_INSUFICIENTE_SUFFIX =
            " porque no queda superficie disponible en la finca";

    /**
     * Genera el mensaje técnico de superficie insuficiente.
     * @param cultivo Nombre del cultivo
     * @return Mensaje formateado
     */
    public static String getSuperficieInsuficienteMessage(String cultivo) {
        return ERROR_02_SUPERFICIE_INSUFICIENTE_PREFIX + cultivo +
               ERROR_02_SUPERFICIE_INSUFICIENTE_SUFFIX;
    }

    /**
     * Genera el mensaje para usuario de superficie insuficiente.
     * @param cultivo Nombre del cultivo
     * @return Mensaje formateado
     */
    public static String getSuperficieInsuficienteUserMessage(String cultivo) {
        return "No hay suficiente espacio en la plantación para cultivar " + cultivo;
    }

    /**
     * Genera mensaje detallado de superficie insuficiente.
     * @param cultivo Nombre del cultivo
     * @param superficieRequerida Superficie requerida en m²
     * @param superficieDisponible Superficie disponible en m²
     * @return Mensaje formateado
     */
    public static String getSuperficieInsuficienteDetalladoMessage(String cultivo, double superficieRequerida, double superficieDisponible) {
        return String.format("No se puede plantar %s. Requiere: %.2f m², Disponible: %.2f m²",
                           cultivo, superficieRequerida, superficieDisponible);
    }

    // ============================================
    // ERRORES DE PERSISTENCIA - ESCRITURA
    // ============================================

    /** ERROR 03: Archivo no encontrado al persistir */
    public static final String ERROR_03_ARCHIVO_NO_ENCONTRADO_ESCRITURA =
            "No se encontró la ruta del archivo para escritura";

    /** ERROR 04: Error de E/S al persistir */
    public static final String ERROR_04_IO_ESCRITURA =
            "Se produjo un error de entrada/salida durante la escritura";

    // ============================================
    // ERRORES DE PERSISTENCIA - LECTURA
    // ============================================

    /** ERROR 05: Archivo no encontrado al leer */
    public static final String ERROR_05_ARCHIVO_NO_ENCONTRADO_LECTURA =
            "No se encontró el archivo para lectura";

    /** ERROR 06: Error de E/S al leer */
    public static final String ERROR_06_IO_LECTURA =
            "Se produjo un error de entrada/salida durante la lectura";

    /** ERROR 07: Error de conversión de clase al deserializar */
    public static final String ERROR_07_CLASS_NOT_FOUND =
            "Error de conversión de clase durante la deserialización";

    /**
     * Genera mensaje de archivo no encontrado.
     * @param nombreArchivo Nombre del archivo
     * @return Mensaje formateado
     */
    public static String getArchivoNoEncontradoMessage(String nombreArchivo) {
        return "No se encontró el archivo: " + nombreArchivo;
    }

    /**
     * Genera mensaje de error de I/O.
     * @param nombreArchivo Nombre del archivo
     * @return Mensaje formateado
     */
    public static String getIOErrorMessage(String nombreArchivo) {
        return "Error de entrada/salida al procesar el archivo: " + nombreArchivo;
    }

    /**
     * Genera mensaje de error de clase no encontrada.
     * @param nombreArchivo Nombre del archivo
     * @return Mensaje formateado
     */
    public static String getClassNotFoundMessage(String nombreArchivo) {
        return "Error de deserialización. Verifique la versión de las clases en: " + nombreArchivo;
    }

    // ============================================
    // MENSAJES DE OPERACIONES EXITOSAS
    // ============================================

    /**
     * Genera mensaje de persistencia exitosa.
     * @param propietario Nombre del propietario
     * @return Mensaje formateado
     */
    public static String getPersistenciaExitosaMessage(String propietario) {
        return "Registro persistido exitosamente: " + propietario;
    }

    /**
     * Genera mensaje de lectura exitosa.
     * @param propietario Nombre del propietario
     * @return Mensaje formateado
     */
    public static String getLecturaExitosaMessage(String propietario) {
        return "Registro leído exitosamente: " + propietario;
    }

    // Constructor privado para prevenir instanciación
    private MensajesException() {
        throw new AssertionError("Esta clase no debe ser instanciada");
    }
}
