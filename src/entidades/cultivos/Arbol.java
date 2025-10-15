package entidades.cultivos;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Entidad que representa un árbol.
 * Contiene solo el estado (datos) del árbol.
 * La lógica de comportamiento está en ArbolService.
 */
public abstract class Arbol implements Cultivo {
    private Long id;
    private Integer agua;
    private Double altura;
    private Double superficie;
    protected static final AtomicLong cant_arboles = new AtomicLong(0L);

    public Arbol(int agua, double alt, double sup){
        this.id = cant_arboles.incrementAndGet();
        this.agua = agua;
        this.altura = alt;
        this.superficie = sup;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public Integer getAgua() {
        return agua;
    }

    public void setAgua(Integer agua) {
        this.agua = agua;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    @Override
    public double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public static Long getCantArboles() {
        return cant_arboles.get();
    }
}
