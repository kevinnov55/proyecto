package co.edu.poli.examen1.model;

/**
 * Representa una instrucción dentro de una receta de cocina.
 * Cada instrucción contiene un número de paso, una descripción,
 * la duración estimada y el nivel de dificultad.
 * 
 * Ejemplo: 
 * Paso 1 - "Picar la cebolla finamente" - Duración: 5 minutos - Dificultad: Fácil.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Instruccion {
    /** Identificador único de la instrucción */
    private String id;
    /** Número del paso dentro de la receta */
    private int numero;
    /** Descripción detallada de la instrucción */
    private String descripcion;
    /** Duración estimada en minutos para completar la instrucción */
    private int duracion;
    /** Nivel de dificultad de la instrucción (ejemplo: Fácil, Media, Difícil) */
    private String dificultad;

    /**
     * Constructor completo que inicializa todos los atributos de una instrucción.
     * 
     * @param id Identificador único de la instrucción
     * @param numero Número del paso dentro de la receta
     * @param descripcion Descripción de la instrucción
     * @param duracion Duración estimada en minutos
     * @param dificultad Nivel de dificultad de la instrucción
     */
    public Instruccion(String id, int numero, String descripcion, int duracion, String dificultad) {
        this.id = id;
        this.numero = numero;
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.dificultad = dificultad;
    }

    /** @return Identificador único de la instrucción */
    public String getId() { return id; }

    /** @param id Nuevo identificador de la instrucción */
    public void setId(String id) { this.id = id; }

    /** @return Número del paso dentro de la receta */
    public int getNumero() { return numero; }

    /** @param numero Nuevo número de paso */
    public void setNumero(int numero) { this.numero = numero; }

    /** @return Descripción de la instrucción */
    public String getDescripcion() { return descripcion; }

    /** @param descripcion Nueva descripción de la instrucción */
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    /** @return Duración estimada en minutos */
    public int getDuracion() { return duracion; }

    /** @param duracion Nueva duración estimada en minutos */
    public void setDuracion(int duracion) { this.duracion = duracion; }

    /** @return Nivel de dificultad de la instrucción */
    public String getDificultad() { return dificultad; }

    /** @param dificultad Nuevo nivel de dificultad */
    public void setDificultad(String dificultad) { this.dificultad = dificultad; }

    /**
     * Retorna una representación en texto de la instrucción,
     * incluyendo id, número, descripción, duración y dificultad.
     * 
     * @return Cadena con los atributos de la instrucción
     */
    @Override
    public String toString() {
        return "Instruccion{" +
                "id='" + id + '\'' +
                ", numero=" + numero +
                ", descripcion='" + descripcion + '\'' +
                ", duracion=" + duracion +
                ", dificultad='" + dificultad + '\'' +
                '}';
    }
}