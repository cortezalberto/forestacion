package entidades.cultivos;

/**
 * Entidad Olivo - solo contiene datos/estado.
 * La lógica de comportamiento está en OlivoService.
 */
public final class Olivo extends Arbol {
    private final TipoAceituna fruto;

    public Olivo(TipoAceituna tipo){
        super(5, 0.5, 3);
        this.fruto = tipo;
    }

    public TipoAceituna getFruto() {
        return fruto;
    }
}
