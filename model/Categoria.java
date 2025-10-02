package co.edu.poli.examen1.model;

/**
 * Representa una categoría de recetas de cocina.
 * Se utiliza para clasificar las recetas según su tipo.
 * 
 * Ejemplos de categorías: "Postres", "Carnes", "Ensaladas".
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Categoria {
    /** Nombre de la categoría (ejemplo: "Postres", "Carnes") */
    private String nombre;

    /**
     * Constructor que crea una categoría con un nombre específico.
     * 
     * @param nombre Nombre de la categoría
     */
    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de la categoría.
     * 
     * @return Nombre de la categoría
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece un nuevo nombre para la categoría.
     * 
     * @param nombre Nuevo nombre de la categoría
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna la representación en texto de la categoría.
     * 
     * @return Nombre de la categoría como cadena de texto
     */
    @Override
    public String toString() {
        return nombre;
    }
}