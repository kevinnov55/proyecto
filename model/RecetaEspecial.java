package co.edu.poli.examen1.model;

/**
 * Clase que representa una receta especializada con características únicas.
 * Esta clase final no puede ser heredada y añade especialidades específicas.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
// Clase que no se puede heredar (final)
public final class RecetaEspecial extends Receta {
    /** Especialidad única que caracteriza esta receta */
    private String especialidad;

    /**
     * Constructor completo para crear una receta especial.
     * 
     * @param dificultad Nivel de dificultad de la receta
     * @param ingredientes Array de ingredientes necesarios
     * @param autor Autor que creó la receta
     * @param instrucciones Array de instrucciones paso a paso
     * @param tiempoPreparacion Tiempo de preparación en minutos
     * @param tiempoCoccion Tiempo de cocción en minutos
     * @param tipoCoccion Tipo de cocción utilizado
     * @param tipoReceta Tipo de receta
     * @param porciones Número de porciones que rinde
     * @param categoria Categoría gastronómica
     * @param descripcion Descripción detallada
     * @param valorNutricional Información nutricional
     * @param idReceta Identificador único
     * @param pais País de origen
     * @param anioCreacion Año de creación
     * @param esSaludable Si es considerada saludable
     * @param comentario Comentario asociado
     * @param calificacion Calificación promedio (0-5)
     * @param especialidad Especialidad única de la receta
     */
    public RecetaEspecial(String dificultad, Ingrediente[] ingredientes, Autor autor, Instruccion[] instrucciones, int tiempoPreparacion, int tiempoCoccion, String tipoCoccion, String tipoReceta, int porciones, String categoria, String descripcion, ValorNutricional valorNutricional, int idReceta, Pais pais, int anioCreacion, boolean esSaludable, Comentario comentario, double calificacion, String especialidad) {
        super(dificultad, ingredientes, autor, instrucciones, tiempoPreparacion, tiempoCoccion, tipoCoccion, tipoReceta, porciones, categoria, descripcion, valorNutricional, idReceta, pais, anioCreacion, esSaludable, comentario, calificacion);
        this.especialidad = especialidad;
    }

    /**
     * Obtiene la especialidad de la receta.
     * 
     * @return Especialidad única de la receta
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Establece la especialidad de la receta.
     * 
     * @param especialidad Nueva especialidad
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * Representación en cadena especializada para recetas especiales.
     * Incluye información específica como la especialidad.
     * 
     * @return String con los datos de la receta especial
     */

    @Override
    public String toString() {
        return super.toString() + "\nEspecialidad: " + especialidad;
    }
}