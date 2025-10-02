package co.edu.poli.examen1.model;

/**
 * Representa un utensilio de cocina utilizado en la preparación de recetas.
 * Contiene información sobre su nombre, cantidad disponible, peso,
 * función principal, material de fabricación y año de creación.
 * 
 * Ejemplo: Sartén de hierro, cuchillo de acero inoxidable, batidora eléctrica.
 * 
 * Nota: Se recomienda cambiar el nombre de la clase a {@code Utensilio},
 * ya que "Utencilio" es una palabra incorrecta.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Utencilio {
    /** Nombre del utensilio (ejemplo: sartén, cuchillo, batidora) */
    private String nombre;
    /** Cantidad disponible del utensilio */
    private int cantidad;
    /** Peso aproximado en kilogramos */
    private double peso;
    /** Función principal del utensilio (ejemplo: cortar, batir, freír) */
    private String funcion;
    /** Material del utensilio (ejemplo: acero inoxidable, hierro, plástico) */
    private String material;
    /** Año de creación del utensilio */
    private int fechaDeCreacion;

    /**
     * Constructor que inicializa un utensilio con todos sus atributos.
     * 
     * @param nombre Nombre del utensilio
     * @param cantidad Cantidad disponible
     * @param peso Peso aproximado en kilogramos
     * @param funcion Función principal del utensilio
     * @param material Material de fabricación
     * @param fechaDeCreacion Año de creación del utensilio
     */
    public Utencilio(String nombre, int cantidad, double peso, String funcion, String material, int fechaDeCreacion) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.peso = peso;
        this.funcion = funcion;
        this.material = material;
        this.fechaDeCreacion = fechaDeCreacion;
    }

    /** @return Nombre del utensilio */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre Nuevo nombre del utensilio */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return Cantidad disponible del utensilio */
    public int getCantidad() {
        return cantidad;
    }

    /** @param cantidad Nueva cantidad disponible */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /** @return Peso aproximado en kilogramos */
    public double getPeso() {
        return peso;
    }

    /** @param peso Nuevo peso del utensilio */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /** @return Función principal del utensilio */
    public String getFuncion() {
        return funcion;
    }

    /** @param funcion Nueva función principal */
    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    /** @return Material de fabricación del utensilio */
    public String getMaterial() {
        return material;
    }

    /** @param material Nuevo material del utensilio */
    public void setMaterial(String material) {
        this.material = material;
    }

    /** @return Año de creación del utensilio */
    public int getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    /** @param fechaDeCreacion Nuevo año de creación */
    public void setFechaDeCreacion(int fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    /**
     * Retorna una representación en texto del utensilio con todos sus atributos.
     * 
     * @return Cadena con nombre, cantidad, peso, función, material y fecha de creación
     */
    @Override
    public String toString() {
        return "Utencilio{" +
                "nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", peso=" + peso +
                ", funcion='" + funcion + '\'' +
                ", material='" + material + '\'' +
                ", fechaDeCreacion=" + fechaDeCreacion +
                '}';
    }
}