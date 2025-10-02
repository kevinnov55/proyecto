package co.edu.poli.examen1.model;

/**
 * Clase que representa una receta especializada en postres.
 * Extiende de Receta agregando características específicas de los postres
 * como el nivel de dulzura.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class RecetaPostre extends Receta {
    /** Nivel de dulzura del postre en una escala del 1-10 */
    private int nivelDulzura;

    /**
     * Constructor completo para crear una receta de postre.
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
     * @param nivelDulzura Nivel de dulzura del postre (1-10)
     */
    public RecetaPostre(String dificultad, Ingrediente[] ingredientes, Autor autor, Instruccion[] instrucciones,
            int tiempoPreparacion, int tiempoCoccion, String tipoCoccion, String tipoReceta, int porciones,
            String categoria, String descripcion, ValorNutricional valorNutricional, int idReceta, Pais pais,
            int anioCreacion, boolean esSaludable, Comentario comentario, double calificacion, int nivelDulzura) {
        super(dificultad, ingredientes, autor, instrucciones, tiempoPreparacion, tiempoCoccion, tipoCoccion, tipoReceta,
                porciones, categoria, descripcion, valorNutricional, idReceta, pais, anioCreacion, esSaludable,
                comentario, calificacion);
        this.nivelDulzura = nivelDulzura;
    }

    /**
     * Obtiene el nivel de dulzura del postre.
     * 
     * @return Nivel de dulzura en escala 1-10
     */
    public int getNivelDulzura() {
        return nivelDulzura;
    }

    /**
     * Establece el nivel de dulzura del postre.
     * 
     * @param nivelDulzura Nuevo nivel de dulzura (1-10)
     */
    public void setNivelDulzura(int nivelDulzura) {
        this.nivelDulzura = nivelDulzura;
    }

    /**
     * Representación en cadena especializada para recetas de postre.
     * Incluye información específica como el nivel de dulzura.
     * 
     * @return String con los datos de la receta de postre
     */

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Receta: ").append(getDificultad()).append(", ").append(getCategoria()).append(", ").append(getTipoReceta()).append("\n");
        sb.append("Nivel de dulzura: ").append(nivelDulzura);
        return sb.toString();
    }
}