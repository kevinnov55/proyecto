package co.edu.poli.examen1.model;

/**
 * Representa un ingrediente utilizado en las recetas de cocina.
 * Contiene información sobre el nombre, cantidad y unidad de medida.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Ingrediente {
    /** Nombre del ingrediente */
    private String nombre;
    /** Cantidad necesaria del ingrediente */
    private double cantidad;
    /** Unidad de medida (gramos, litros, cucharadas, etc.) */
    private String unidad; 

    /**
     * Constructor para crear un ingrediente con sus características.
     * 
     * @param nombre Nombre del ingrediente
     * @param unidad Unidad de medida
     * @param cantidad Cantidad necesaria
     */
    public Ingrediente(String nombre, String unidad, double cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    /**
     * Obtiene el nombre del ingrediente.
     * 
     * @return Nombre del ingrediente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del ingrediente.
     * 
     * @param nombre Nuevo nombre del ingrediente
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la cantidad del ingrediente.
     * 
     * @return Cantidad necesaria
     */
    public double getCantidad() {
        return cantidad;
    }

    /**
     * Establece la cantidad del ingrediente.
     * 
     * @param cantidad Nueva cantidad
     */
    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene la unidad de medida del ingrediente.
     * 
     * @return Unidad de medida
     */
    public String getUnidad() {
        return unidad;
    }

    /**
     * Establece la unidad de medida del ingrediente.
     * 
     * @param unidad Nueva unidad de medida
     */
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    /**
     * Retorna una representación en cadena del ingrediente.
     * 
     * @return String con nombre, cantidad y unidad del ingrediente
     */
    @Override
    public String toString() {
        return "Ingrediente{" +
                "nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", unidad='" + unidad + '\'' +
                '}';
    }
}
