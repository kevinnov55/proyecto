package co.edu.poli.examen1.model;

/**
 * Representa a un autor de recetas de cocina.
 * Contiene información personal y profesional del creador de recetas.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class Autor {
    /** Nombre completo del autor */
    private String nombre;
    /** País de origen del autor */
    private Pais pais;
    /** Número de cédula o identificación del autor */
    private String cedula;
    /** Edad del autor en años */
    private int edad;
    /** Años de experiencia en cocina del autor */
    private int experiencia;
    /** Dirección de correo electrónico del autor */
    private String email;

    /**
     * Constructor completo para crear un autor con todos sus atributos.
     * 
     * @param nombre Nombre completo del autor
     * @param pais País de origen
     * @param cedula Número de identificación
     * @param edad Edad en años
     * @param experiencia Años de experiencia en cocina
     * @param email Correo electrónico
     */
    public Autor(String nombre, Pais pais, String cedula, int edad, int experiencia, String email) {
        this.nombre = nombre;
        this.pais = pais;
        this.cedula = cedula;
        this.edad = edad;
        this.experiencia = experiencia;
        this.email = email;
    }

    /**
     * Obtiene el nombre del autor.
     * 
     * @return Nombre completo del autor
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del autor.
     * 
     * @param nombre Nuevo nombre del autor
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el país de origen del autor.
     * 
     * @return País del autor
     */
    public Pais getPais() {
        return pais;
    }

    /**
     * Establece el país de origen del autor.
     * 
     * @param pais Nuevo país del autor
     */
    public void setPais(Pais pais) {
        this.pais = pais;
    }

    /**
     * Obtiene el número de identificación del autor.
     * 
     * @return Cédula del autor
     */
    public String getCedula() {
        return cedula;
    }

    /**
     * Establece el número de identificación del autor.
     * 
     * @param cedula Nueva cédula del autor
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /**
     * Obtiene la edad del autor.
     * 
     * @return Edad en años
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad del autor.
     * 
     * @param edad Nueva edad del autor
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene los años de experiencia del autor.
     * 
     * @return Años de experiencia en cocina
     */
    public int getExperiencia() {
        return experiencia;
    }

    /**
     * Establece los años de experiencia del autor.
     * 
     * @param experiencia Nuevos años de experiencia
     */
    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    /**
     * Obtiene el correo electrónico del autor.
     * 
     * @return Dirección de email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electrónico del autor.
     * 
     * @param email Nueva dirección de email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retorna una representación en cadena del autor.
     * 
     * @return String con la información del autor
     */
    @Override
    public String toString() {
        return "Autor{" +
                "nombre='" + nombre + '\'' +
                ", pais=" + (pais != null ? pais.toString() : "N/A") +
                ", cedula='" + cedula + '\'' +
                ", edad=" + edad +
                ", experiencia=" + experiencia +
                ", email='" + email + '\'' +
                '}';
    }
}