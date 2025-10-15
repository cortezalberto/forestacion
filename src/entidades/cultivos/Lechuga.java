package entidades.cultivos;

/**
 * Entidad Lechuga - solo contiene datos/estado.
 * La lógica de comportamiento está en LechugaService.
 */
public final class Lechuga extends Hortaliza {
    private final String variedad;

    public Lechuga(String variedad){
        super(1, 0.10, true);
        this.variedad = variedad;
    }

    public String getVariedad() {
        return variedad;
    }
}
