package entidades.cultivos;

/**
 * Entidad Pino - solo contiene datos/estado.
 * La lógica de comportamiento está en PinoService.
 */
public final class Pino extends Arbol {
    private final String variedad;

    public Pino(String variedad){
        super(2, 1, 2);
        this.variedad = variedad;
    }

    public String getVariedad() {
        return variedad;
    }
}
