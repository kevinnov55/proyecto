package co.edu.poli.examen1.model;

/**
 * Representa el valor nutricional de un ingrediente o receta.
 * Contiene información sobre calorías, grasas, proteínas y carbohidratos.
 * 
 * Ejemplo: 200 calorías, 10 g de grasas, 5 g de proteínas, 30 g de carbohidratos.
 * 
 * Esta clase puede ser usada para calcular el aporte nutricional total de una receta.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class ValorNutricional {
    /** Cantidad de calorías */
    private double calorias;
    /** Cantidad de grasas en gramos */
    private double grasas;
    /** Cantidad de proteínas en gramos */
    private double proteinas;
    /** Cantidad de carbohidratos en gramos */
    private double carbohidratos;

    /**
     * Constructor que inicializa todos los valores nutricionales.
     * 
     * @param calorias Cantidad de calorías
     * @param grasas Cantidad de grasas en gramos
     * @param proteinas Cantidad de proteínas en gramos
     * @param carbohidratos Cantidad de carbohidratos en gramos
     */
    public ValorNutricional(double calorias, double grasas, double proteinas, double carbohidratos) {
        this.calorias = calorias;
        this.grasas = grasas;
        this.proteinas = proteinas;
        this.carbohidratos = carbohidratos;
    }

    /** @return Cantidad de calorías */
    public double getCalorias() {
        return calorias;
    }

    /** @param calorias Nueva cantidad de calorías */
    public void setCalorias(double calorias) {
        this.calorias = calorias;
    }

    /** @return Cantidad de grasas en gramos */
    public double getGrasas() {
        return grasas;
    }

    /** @param grasas Nueva cantidad de grasas */
    public void setGrasas(double grasas) {
        this.grasas = grasas;
    }

    /** @return Cantidad de proteínas en gramos */
    public double getProteinas() {
        return proteinas;
    }

    /** @param proteinas Nueva cantidad de proteínas */
    public void setProteinas(double proteinas) {
        this.proteinas = proteinas;
    }

    /** @return Cantidad de carbohidratos en gramos */
    public double getCarbohidratos() {
        return carbohidratos;
    }

    /** @param carbohidratos Nueva cantidad de carbohidratos */
    public void setCarbohidratos(double carbohidratos) {
        this.carbohidratos = carbohidratos;
    }

    /**
     * Retorna una representación en cadena del valor nutricional.
     * 
     * @return String con la información nutricional completa
     */
    @Override
    public String toString() {
        return "ValorNutricional{" +
                "calorias=" + calorias +
                ", grasas=" + grasas +
                "g, proteinas=" + proteinas +
                "g, carbohidratos=" + carbohidratos +
                "g}";
    }
}