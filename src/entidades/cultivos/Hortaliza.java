package entidades.cultivos;

/**
 * Entidad que representa una hortaliza.
 * Contiene solo el estado (datos) de la hortaliza.
 * La lógica de comportamiento está en HortalizaService.
 */
public abstract class Hortaliza implements Cultivo {
    private Integer agua;
    private Double superficie;
    protected Boolean requiereInvernadero;

    public Hortaliza(int agua, double sup, boolean invernadero){
        this.agua = agua;
        this.superficie = sup;
        this.requiereInvernadero = invernadero;
    }

    // Getters y Setters
    public Integer getAgua() {
        return agua;
    }

    public void setAgua(Integer agua) {
        this.agua = agua;
    }

    @Override
    public double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public Boolean getRequiereInvernadero() {
        return requiereInvernadero;
    }
}
