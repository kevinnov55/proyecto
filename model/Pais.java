package co.edu.poli.examen1.model;

/**
 * Representa un país asociado a un autor o a una receta.
 * Contiene un identificador único y el nombre del país.
 * 
 * Ejemplo: "Colombia (ID: CO)".
 * 
 * Esta clase es inmutable, ya que sus atributos son finales.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Pais {
    /** Identificador único del país (ejemplo: código ISO) */
    private final String idPais;
    /** Nombre completo del país */
    private final String nombrePais;

    /**
     * Constructor que inicializa un país con su identificador y nombre.
     * 
     * @param idPais Identificador único del país
     * @param nombrePais Nombre del país
     */
    public Pais(String idPais, String nombrePais) {
        this.idPais = idPais;
        this.nombrePais = nombrePais;
    }

    /**
     * Obtiene el identificador del país.
     * 
     * @return Identificador único del país
     */
    public String getIdPais() {
        return idPais;
    }

    /**
     * Obtiene el nombre del país.
     * 
     * @return Nombre completo del país
     */
    public String getNombrePais() {
        return nombrePais;
    }

    /**
     * Retorna una representación en texto del país,
     * incluyendo su nombre y su identificador.
     * 
     * @return Cadena con el nombre y el ID del país
     */
    @Override
    public String toString() {
        return nombrePais + " (ID: " + idPais + ")";
    }
}