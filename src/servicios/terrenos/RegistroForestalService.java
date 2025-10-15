package servicios.terrenos;

import entidades.cultivos.*;
import entidades.terrenos.RegistroForestal;
import excepciones.MensajesException;
import excepciones.PersistenciaException;
import servicios.cultivos.*;

import java.io.*;

/**
 * Servicio para operaciones sobre RegistroForestal.
 * Contiene lógica de persistencia y visualización de datos.
 *
 * REFACTORIZADO: Usa inyección de dependencias y Registry Pattern.
 */
public class RegistroForestalService {

    // Registry para despacho polimórfico (inyectado)
    private final CultivoServiceRegistry cultivoServiceRegistry;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param cultivoServiceRegistry Registry para operaciones polimórficas sobre cultivos
     */
    public RegistroForestalService(CultivoServiceRegistry cultivoServiceRegistry) {
        this.cultivoServiceRegistry = cultivoServiceRegistry;
    }

    /**
     * Muestra todos los datos del registro forestal en consola.
     *
     * @param registro El registro a mostrar
     */
    public void mostrarDatos(RegistroForestal registro) {
        System.out.println("REGISTRO FORESTAL");
        System.out.println("=================");
        System.out.println("Padrón:      " + registro.getId_padron());
        System.out.println("Propietario: " + registro.getPropietario());
        System.out.println("Avalúo:      " + registro.getAvaluo());
        System.out.println("Domicilio:   " + registro.getTierra().getDomicilio());
        System.out.println("Superficie: " + registro.getTierra().getSuperficie());
        System.out.println("Cantidad de cultivos plantados: " +
                registro.getPlantacion().getCultivos().size());
        System.out.println("Listado de Cultivos plantados");
        System.out.println("____________________________");

        for (Cultivo cultivo : registro.getPlantacion().getCultivos()) {
            mostrarDatosCultivo(cultivo);
        }
    }

    /**
     * Delega mostrar datos al servicio específico del cultivo.
     * REFACTORIZADO: Usa Registry Pattern eliminando instanceof cascades.
     *
     * @param cultivo El cultivo a mostrar
     */
    private void mostrarDatosCultivo(Cultivo cultivo) {
        cultivoServiceRegistry.mostrarDatos(cultivo);
    }

    /**
     * Persiste el registro forestal en disco mediante serialización.
     * Los archivos se guardan en el directorio 'data' del proyecto.
     *
     * @param registro El registro a persistir
     * @throws PersistenciaException Si ocurre un error durante la escritura
     */
    public void persistir(RegistroForestal registro) throws PersistenciaException {
        String nombreArchivo = "data/" + registro.getPropietario() + ".dat";
        ObjectOutputStream oos = null;
        FileOutputStream fos = null;

        try {
            // Crear directorio data si no existe
            File dataDir = new File("data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }

            fos = new FileOutputStream(nombreArchivo);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(registro);

            System.out.println(MensajesException.getPersistenciaExitosaMessage(registro.getPropietario()));

        } catch (FileNotFoundException ex) {
            throw new PersistenciaException(
                PersistenciaException.TipoOperacion.ESCRITURA,
                nombreArchivo,
                ex
            );
        } catch (IOException ex) {
            throw PersistenciaException.fromIOException(
                PersistenciaException.TipoOperacion.ESCRITURA,
                nombreArchivo,
                ex
            );
        } finally {
            // Asegurar cierre de recursos
            try {
                if (oos != null) oos.close();
                if (fos != null) fos.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar recursos de escritura: " + e.getMessage());
            }
        }
    }

    /**
     * Lee un registro forestal desde disco mediante deserialización.
     * Lee archivos del directorio 'data' del proyecto.
     *
     * @param propietario Nombre del propietario (nombre del archivo)
     * @return RegistroForestal recuperado
     * @throws PersistenciaException Si ocurre un error durante la lectura
     * @throws IllegalArgumentException Si el propietario es nulo o vacío
     */
    public static RegistroForestal leerRegistro(String propietario) throws PersistenciaException {
        if (propietario == null || propietario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del propietario no puede ser nulo o vacío");
        }

        String nombreArchivo = "data/" + propietario + ".dat";
        ObjectInputStream ois = null;
        FileInputStream fis = null;
        RegistroForestal registro;

        try {
            fis = new FileInputStream(nombreArchivo);
            ois = new ObjectInputStream(fis);
            registro = (RegistroForestal) ois.readObject();

            System.out.println(MensajesException.getLecturaExitosaMessage(propietario));

        } catch (FileNotFoundException ex) {
            throw new PersistenciaException(
                PersistenciaException.TipoOperacion.LECTURA,
                nombreArchivo,
                ex
            );
        } catch (IOException ex) {
            throw PersistenciaException.fromIOException(
                PersistenciaException.TipoOperacion.LECTURA,
                nombreArchivo,
                ex
            );
        } catch (ClassNotFoundException ex) {
            throw PersistenciaException.fromClassNotFoundException(nombreArchivo, ex);
        } finally {
            // Asegurar cierre de recursos
            try {
                if (ois != null) ois.close();
                if (fis != null) fis.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar recursos de lectura: " + e.getMessage());
            }
        }

        return registro;
    }
}
