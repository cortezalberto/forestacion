package entidades.cultivos;

/**
 * Entidad Zanahoria - solo contiene datos/estado.
 * La lógica de comportamiento está en ZanahoriaService.
 */
public final class Zanahoria extends Hortaliza {
    private boolean isBabyCarrot;

    public Zanahoria(boolean isBaby){
        super(0, 0.15, false);
        this.isBabyCarrot = isBaby;
    }

    public boolean isBabyCarrot() {
        return isBabyCarrot;
    }

    public void setBabyCarrot(boolean babyCarrot) {
        isBabyCarrot = babyCarrot;
    }
}
