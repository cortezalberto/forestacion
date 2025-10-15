package servicios.cultivos;

import entidades.cultivos.Arbol;

/**
 * Servicio para operaciones específicas de árboles.
 * Contiene la lógica de negocio de crecimiento y floración.
 */
public class ArbolService {

    /**
     * Hace crecer un árbol incrementando su altura.
     * @param arbol El árbol a crecer
     * @param incremento El incremento de altura (debe ser >0 y <1)
     * @return true si creció exitosamente, false si no
     */
    public boolean crecer(Arbol arbol, double incremento){
        if (incremento > 0 && incremento < 1){
            arbol.setAltura(arbol.getAltura() + incremento);
            // Consumir agua al crecer
            consumirAguaPorCrecimiento(arbol);
            return true;
        }
        return false;
    }

    /**
     * Consume agua del árbol por el proceso de crecimiento.
     * @param arbol El árbol que consume agua
     */
    protected void consumirAguaPorCrecimiento(Arbol arbol) {
        // Este método puede ser sobrescrito por servicios específicos
        if (arbol.getAgua() > 0) {
            arbol.setAgua(arbol.getAgua() - 1);
        }
    }
}
