package co.edu.poli.examen1.model;

/**
 * Representa una receta de cocina con todos sus componentes y propiedades.
 * Esta clase encapsula información completa sobre una receta incluyendo
 * ingredientes, instrucciones, autor, y características nutricionales.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Receta {
    /** Nivel de dificultad de la receta (Fácil, Media, Alta) */
    private String dificultad;
    /** Array de ingredientes necesarios para la receta */
    private Ingrediente[] ingredientes;
    /** Autor que creó la receta */
    private Autor autor;
    /** Array de instrucciones paso a paso */
    private Instruccion[] instrucciones;
    /** Tiempo de preparación en minutos */
    private int tiempoPreparacion;
    /** Tiempo de cocción en minutos */
    private int tiempoCoccion;
    /** Tipo de cocción utilizado (Horno, Sartén, etc.) */
    private String tipoCoccion;
    /** Tipo de receta (Postre, Entrada, Plato Principal, etc.) */
    private String tipoReceta;
    /** Número de porciones que rinde la receta */
    private int porciones;
    /** Categoría gastronómica de la receta */
    private String categoria;
    /** Descripción detallada de la receta */
    private String descripcion;
    /** Información nutricional de la receta */
    private ValorNutricional valorNutricional;
    /** Identificador único de la receta */
    private int idReceta;
    /** País de origen de la receta */
    private Pais pais;
    /** Año en que fue creada la receta */
    private int anioCreacion;
    /** Indica si la receta es considerada saludable */
    private boolean esSaludable;
    /** Comentario asociado a la receta */
    private Comentario comentario;
    /** Calificación promedio de la receta (0-5) */
    private double calificacion;

    /**
     * Constructor completo para crear una receta con todos sus atributos.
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
     */
    public Receta(String dificultad, Ingrediente[] ingredientes, Autor autor, Instruccion[] instrucciones, int tiempoPreparacion, int tiempoCoccion, String tipoCoccion, String tipoReceta, int porciones,  String categoria, String descripcion, ValorNutricional valorNutricional, int idReceta, Pais pais, int anioCreacion, boolean esSaludable, Comentario comentario, double calificacion) {
        this.dificultad = dificultad;
        this.ingredientes = ingredientes;
        this.autor = autor;
        this.instrucciones = instrucciones;
        this.tiempoPreparacion = tiempoPreparacion;
        this.tiempoCoccion = tiempoCoccion;
        this.tipoCoccion = tipoCoccion;
        this.tipoReceta = tipoReceta;
        this.porciones = porciones;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.valorNutricional = valorNutricional;
        this.idReceta = idReceta;
        this.pais = pais;
        this.anioCreacion = anioCreacion;
        this.esSaludable = esSaludable;
        this.comentario = comentario;
        this.calificacion = calificacion;
    }

    /**
     * Obtiene el nivel de dificultad de la receta.
     * 
     * @return Nivel de dificultad
     */
    public String getDificultad() { return dificultad; }
    
    /**
     * Establece el nivel de dificultad de la receta.
     * 
     * @param dificultad Nuevo nivel de dificultad
     */
    public void setDificultad(String dificultad) { this.dificultad = dificultad; }

    /**
     * Obtiene los ingredientes de la receta.
     * 
     * @return Array de ingredientes
     */
    public Ingrediente[] getIngredientes() { return ingredientes; }
    
    /**
     * Establece los ingredientes de la receta.
     * 
     * @param ingredientes Nuevo array de ingredientes
     */
    public void setIngredientes(Ingrediente[] ingredientes) { this.ingredientes = ingredientes; }

    /**
     * Obtiene el autor de la receta.
     * 
     * @return Autor de la receta
     */
    public Autor getAutor() { return autor; }
    
    /**
     * Establece el autor de la receta.
     * 
     * @param autor Nuevo autor
     */
    public void setAutor(Autor autor) { this.autor = autor; }

    public Instruccion[] getInstrucciones() { return instrucciones; }
    public void setInstrucciones(Instruccion[] instrucciones) { this.instrucciones = instrucciones; }

    public int getTiempoPreparacion() { return tiempoPreparacion; }
    public void setTiempoPreparacion(int tiempoPreparacion) { this.tiempoPreparacion = tiempoPreparacion; }

    public int getTiempoCoccion() { return tiempoCoccion; }
    public void setTiempoCoccion(int tiempoCoccion) { this.tiempoCoccion = tiempoCoccion; }

    public String getTipoCoccion() { return tipoCoccion; }
    public void setTipoCoccion(String tipoCoccion) { this.tipoCoccion = tipoCoccion; }

    public String getTipoReceta() { return tipoReceta; }
    public void setTipoReceta(String tipoReceta) { this.tipoReceta = tipoReceta; }

    public int getPorciones() { return porciones; }
    public void setPorciones(int porciones) { this.porciones = porciones; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ValorNutricional getValorNutricional() { return valorNutricional; }
    public void setValorNutricional(ValorNutricional valorNutricional) { this.valorNutricional = valorNutricional; }

    public int getIdReceta() { return idReceta; }
    public void setIdReceta(int idReceta) { this.idReceta = idReceta; }

    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }

    public int getAnioCreacion() { return anioCreacion; }
    public void setAnioCreacion(int anioCreacion) { this.anioCreacion = anioCreacion; }

    public boolean isEsSaludable() { return esSaludable; }
    public void setEsSaludable(boolean esSaludable) { this.esSaludable = esSaludable; }

    public Comentario getComentario() { return comentario; }
    public void setComentario(Comentario comentario) { this.comentario = comentario; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }

    /**
     * Calcula la edad actual de la receta desde su año de creación.
     * 
     * @return Edad de la receta en años
     */
    public int calcularEdadActual() {
        int anioActual = java.time.Year.now().getValue();
        return anioActual - this.anioCreacion;
    }

    /**
     * Representación en cadena de la receta con información básica.
     * 
     * @return String con los datos principales de la receta
     */

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Receta: ").append(dificultad).append(", ").append(categoria).append(", ").append(tipoReceta).append("\n");
        sb.append("Autor: ").append(autor != null ? autor.getNombre() : "N/A").append("\n");
        sb.append("Ingredientes: ");
        if (ingredientes != null && ingredientes.length > 0) {
            for (int i = 0; i < ingredientes.length; i++) {
                sb.append(ingredientes[i].getNombre())
                  .append(" (")
                  .append(ingredientes[i].getCantidad())
                  .append(ingredientes[i].getUnidad())
                  .append(")");
                if (i < ingredientes.length - 1) sb.append(", ");
            }
        } else {
            sb.append("N/A");
        }
        return sb.toString();
    }
}