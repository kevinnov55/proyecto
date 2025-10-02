package co.edu.poli.examen1.model;

/**
 * Representa un paso dentro de una receta de cocina.
 * Cada paso contiene un número, una descripción,
 * un tipo de acción a realizar y la duración estimada.
 * 
 * Ejemplo: Paso 1 - "Cortar las verduras" (5 min).
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Paso {
    /** Número del paso dentro de la receta */
    private final int numero;
    /** Descripción de la acción a realizar */
    private final String descripcion;
    /** Tipo de acción (ejemplo: cortar, mezclar, hornear) */
    private final String tipoDeAccion;
    /** Duración estimada en minutos */
    private int duracion; 

    /**
     * Constructor completo que inicializa todos los atributos de un paso.
     * 
     * @param numero Número del paso en la receta
     * @param descripcion Descripción detallada de la acción
     * @param tipoDeAccion Tipo de acción a realizar
     * @param duracion Duración estimada en minutos
     */
    public Paso(int numero, String descripcion, String tipoDeAccion, int duracion) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipoDeAccion = tipoDeAccion;
        this.duracion = duracion;
    }

    /**
     * Constructor alternativo que permite crear un paso sin indicar la duración.
     * 
     * @param descripcion Descripción detallada de la acción
     * @param numero Número del paso en la receta
     * @param tipoDeAccion Tipo de acción a realizar
     */
    public Paso(String descripcion, int numero, String tipoDeAccion) {
        this.descripcion = descripcion;
        this.numero = numero;
        this.tipoDeAccion = tipoDeAccion;
    }

    /**
     * Retorna una representación en texto del paso.
     * 
     * @return Cadena con el número, tipo de acción, descripción y duración
     */
    @Override
    public String toString() {
        return "Paso " + numero + ": " + tipoDeAccion + " - " + descripcion + " (" + duracion + " min)";
    }
}