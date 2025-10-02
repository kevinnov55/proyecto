package co.edu.poli.examen1.servicios;

import co.edu.poli.examen1.model.Autor;
import co.edu.poli.examen1.model.Ingrediente;
import co.edu.poli.examen1.model.Instruccion;
import co.edu.poli.examen1.model.Receta;
import co.edu.poli.examen1.model.RecetaEspecial;
import co.edu.poli.examen1.model.RecetaPostre;
import co.edu.poli.examen1.model.ValorNutricional;
import java.time.Year;

/**
 * Implementación de la clase abstracta OperacionCrud que proporciona todas las
 * operaciones CRUD para el manejo de recetas en el sistema.
 * 
 * Esta clase incluye:
 * - Inserción en la primera posición null (de izquierda a derecha)
 * - Expansión automática del array para agregación infinita
 * - Validaciones completas para todas las operaciones
 * - Búsquedas por ID, categoría y autor
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public class ImplOperacionCrud {
    
    /** Array principal para almacenar las recetas */
    private Receta[] recetas;
    
    /** Tamaño inicial del array */
    private static final int TAMANO_INICIAL = 10;
    
    /** Factor de crecimiento del array (2x) */
    private static final int FACTOR_CRECIMIENTO = 2;
    
    private static final double CALIFICACION_MIN = 0.0;
    private static final double CALIFICACION_MAX = 5.0;
    private static final int ANIO_MIN = 1900;
    private static final int DULZURA_MIN = 1;
    private static final int DULZURA_MAX = 10;
    
    /**
     * Constructor que inicializa el array de recetas con tamaño inicial.
     */
    public ImplOperacionCrud() {
        this.recetas = new Receta[TAMANO_INICIAL];
    }
    
    /**
     * Constructor que permite especificar el tamaño inicial del array.
     * 
     * @param tamañoInicial Tamaño inicial del array de recetas
     */
    public ImplOperacionCrud(int tamañoInicial) {
        if (tamañoInicial <= 0) {
            tamañoInicial = TAMANO_INICIAL;
        }
        this.recetas = new Receta[tamañoInicial];
    }
    
    public boolean create(Receta receta) {
        try {
            validarRecetaCompleta(receta);
            
            if (exists(receta.getIdReceta())) {
                throw new RuntimeException("Ya existe una receta con ID: " + receta.getIdReceta());
            }
            
            int posicion = encontrarPrimerNull();
            
            if (posicion == -1) {
                expandirArray();
                posicion = encontrarPrimerNull();
            }
            
            recetas[posicion] = receta;
            
            return true;
            
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al crear receta: " + e.getMessage(), e);
        }
    }
    
    public Receta read(int id) {
        validarId(id);
        
        for (Receta receta : recetas) {
            if (receta != null && receta.getIdReceta() == id) {
                return receta;
            }
        }
        return null;
    }
    
    public boolean update(Receta receta) {
        try {
            validarRecetaCompleta(receta);
            
            for (int i = 0; i < recetas.length; i++) {
                if (recetas[i] != null && recetas[i].getIdReceta() == receta.getIdReceta()) {
                    recetas[i] = receta;
                    return true;
                }
            }
            
            throw new RuntimeException("No se encontró receta con ID: " + receta.getIdReceta());
            
        } catch (RuntimeException e) {
            throw new RuntimeException("Error al actualizar receta: " + e.getMessage(), e);
        }
    }
    
    public boolean delete(int id) {
        validarId(id);
        
        for (int i = 0; i < recetas.length; i++) {
            if (recetas[i] != null && recetas[i].getIdReceta() == id) {
                recetas[i] = null;
                return true;
            }
        }
        
        throw new RuntimeException("No se encontró receta con ID: " + id);
    }
    
    public Receta[] readAll() {
        int contador = count();
        Receta[] resultado = new Receta[contador];
        int indice = 0;
        
        for (Receta receta : recetas) {
            if (receta != null) {
                resultado[indice++] = receta;
            }
        }
        
        return resultado;
    }
    
    public Receta[] findByCategoria(String categoria) {
        validarCriterioBusqueda(categoria);
        
        int contador = 0;
        for (Receta receta : recetas) {
            if (receta != null && categoria.equalsIgnoreCase(receta.getCategoria())) {
                contador++;
            }
        }
        
        Receta[] resultado = new Receta[contador];
        int indice = 0;
        
        for (Receta receta : recetas) {
            if (receta != null && categoria.equalsIgnoreCase(receta.getCategoria())) {
                resultado[indice++] = receta;
            }
        }
        
        return resultado;
    }
    
    public Receta[] findByAutor(String nombreAutor) {
        validarCriterioBusqueda(nombreAutor);
        
        int contador = 0;
        for (Receta receta : recetas) {
            if (receta != null && receta.getAutor() != null && 
                nombreAutor.equalsIgnoreCase(receta.getAutor().getNombre())) {
                contador++;
            }
        }
        
        Receta[] resultado = new Receta[contador];
        int indice = 0;
        
        for (Receta receta : recetas) {
            if (receta != null && receta.getAutor() != null && 
                nombreAutor.equalsIgnoreCase(receta.getAutor().getNombre())) {
                resultado[indice++] = receta;
            }
        }
        
        return resultado;
    }
    
    public int count() {
        int contador = 0;
        for (Receta receta : recetas) {
            if (receta != null) {
                contador++;
            }
        }
        return contador;
    }
    
    public boolean exists(int id) {
        for (Receta receta : recetas) {
            if (receta != null && receta.getIdReceta() == id) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Encuentra la primera posición null en el array (de izquierda a derecha).
     * 
     * @return Índice de la primera posición null, -1 si no hay ninguna
     */
    private int encontrarPrimerNull() {
        for (int i = 0; i < recetas.length; i++) {
            if (recetas[i] == null) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Expande el array de recetas cuando está completamente lleno.
     * Permite agregación infinita de objetos.
     */
    private void expandirArray() {
        int nuevoTamaño = recetas.length * FACTOR_CRECIMIENTO;
        Receta[] nuevoArray = new Receta[nuevoTamaño];
        
        System.arraycopy(recetas, 0, nuevoArray, 0, recetas.length);
        
        this.recetas = nuevoArray;
    }
    
    /**
     * Valida completamente una receta con todas sus dependencias.
     * 
     * @param receta Receta a validar
     * @throws RuntimeException si la receta no es válida
     */
    private void validarRecetaCompleta(Receta receta) {
        if (receta == null) {
            throw new RuntimeException("La receta no puede ser null");
        }
        
        validarId(receta.getIdReceta());
        validarCamposObligatorios(receta);
        validarRangosNumericos(receta);
        validarIngredientes(receta.getIngredientes());
        validarInstrucciones(receta.getInstrucciones());
        validarAutor(receta.getAutor());
        
        if (receta.getValorNutricional() != null) {
            validarValorNutricional(receta.getValorNutricional());
        }
        
        if (receta instanceof RecetaPostre recetaPostre) {
            validarRecetaPostre(recetaPostre);
        }
        
        if (receta instanceof RecetaEspecial recetaEspecial) {
            validarRecetaEspecial(recetaEspecial);
        }
    }
    
    /**
     * Valida que el ID de la receta sea válido.
     * 
     * @param id ID a validar
     * @throws RuntimeException si el ID no es válido
     */
    private void validarId(int id) {
        if (id <= 0) {
            throw new RuntimeException("El ID de la receta debe ser mayor a 0. ID recibido: " + id);
        }
    }
    
    /**
     * Valida los campos obligatorios de una receta.
     * 
     * @param receta Receta a validar
     * @throws RuntimeException si algún campo obligatorio es inválido
     */
    private void validarCamposObligatorios(Receta receta) {
        if (esStringVacio(receta.getDificultad())) {
            throw new RuntimeException("La dificultad de la receta es obligatoria");
        }
        
        if (esStringVacio(receta.getDescripcion())) {
            throw new RuntimeException("La descripción de la receta es obligatoria");
        }
        
        if (esStringVacio(receta.getTipoCoccion())) {
            throw new RuntimeException("El tipo de cocción es obligatorio");
        }
        
        if (esStringVacio(receta.getTipoReceta())) {
            throw new RuntimeException("El tipo de receta es obligatorio");
        }
        
        if (esStringVacio(receta.getCategoria())) {
            throw new RuntimeException("La categoría de la receta es obligatoria");
        }
    }
    
    /**
     * Valida los rangos numéricos de una receta.
     * 
     * @param receta Receta a validar
     * @throws RuntimeException si algún valor numérico está fuera de rango
     */
    private void validarRangosNumericos(Receta receta) {
        if (receta.getTiempoPreparacion() < 0) {
            throw new RuntimeException("El tiempo de preparación no puede ser negativo");
        }
        
        if (receta.getTiempoCoccion() < 0) {
            throw new RuntimeException("El tiempo de cocción no puede ser negativo");
        }
        
        if (receta.getPorciones() <= 0) {
            throw new RuntimeException("El número de porciones debe ser mayor a 0");
        }
        
        if (receta.getCalificacion() < CALIFICACION_MIN || receta.getCalificacion() > CALIFICACION_MAX) {
            throw new RuntimeException(
                String.format("La calificación debe estar entre %.1f y %.1f. Valor recibido: %.1f", 
                CALIFICACION_MIN, CALIFICACION_MAX, receta.getCalificacion()));
        }
        
        int anioActual = Year.now().getValue();
        if (receta.getAnioCreacion() < ANIO_MIN || receta.getAnioCreacion() > anioActual) {
            throw new RuntimeException(
                String.format("El año de creación debe estar entre %d y %d. Valor recibido: %d", 
                ANIO_MIN, anioActual, receta.getAnioCreacion()));
        }
    }
    
    /**
     * Valida el array de ingredientes.
     * 
     * @param ingredientes Array de ingredientes a validar
     * @throws RuntimeException si los ingredientes no son válidos
     */
    private void validarIngredientes(Ingrediente[] ingredientes) {
        if (ingredientes == null || ingredientes.length == 0) {
            throw new RuntimeException("La receta debe tener al menos un ingrediente");
        }
        
        for (int i = 0; i < ingredientes.length; i++) {
            if (ingredientes[i] == null) {
                throw new RuntimeException("El ingrediente en la posición " + i + " no puede ser null");
            }
            
            validarIngrediente(ingredientes[i], i);
        }
    }
    
    /**
     * Valida un ingrediente individual.
     * 
     * @param ingrediente Ingrediente a validar
     * @param posicion Posición del ingrediente en el array
     * @throws RuntimeException si el ingrediente no es válido
     */
    private void validarIngrediente(Ingrediente ingrediente, int posicion) {
        if (esStringVacio(ingrediente.getNombre())) {
            throw new RuntimeException("El nombre del ingrediente en posición " + posicion + " es obligatorio");
        }
        
        if (ingrediente.getCantidad() <= 0) {
            throw new RuntimeException("La cantidad del ingrediente '" + ingrediente.getNombre() + 
                "' debe ser mayor a 0");
        }
        
        if (esStringVacio(ingrediente.getUnidad())) {
            throw new RuntimeException("La unidad del ingrediente '" + ingrediente.getNombre() + 
                "' es obligatoria");
        }
    }
    
    /**
     * Valida el array de instrucciones.
     * 
     * @param instrucciones Array de instrucciones a validar
     * @throws RuntimeException si las instrucciones no son válidas
     */
    private void validarInstrucciones(Instruccion[] instrucciones) {
        if (instrucciones == null || instrucciones.length == 0) {
            throw new RuntimeException("La receta debe tener al menos una instrucción");
        }
        
        for (int i = 0; i < instrucciones.length; i++) {
            if (instrucciones[i] == null) {
                throw new RuntimeException("La instrucción en la posición " + i + " no puede ser null");
            }
            
            validarInstruccion(instrucciones[i], i);
        }
    }
    
    /**
     * Valida una instrucción individual.
     * 
     * @param instruccion Instrucción a validar
     * @param posicion Posición de la instrucción en el array
     * @throws RuntimeException si la instrucción no es válida
     */
    private void validarInstruccion(Instruccion instruccion, int posicion) {
        if (esStringVacio(instruccion.getId())) {
            throw new RuntimeException("El ID de la instrucción en posición " + posicion + " es obligatorio");
        }
        
        if (instruccion.getNumero() <= 0) {
            throw new RuntimeException("El número de paso de la instrucción '" + instruccion.getId() + 
                "' debe ser mayor a 0");
        }
        
        if (esStringVacio(instruccion.getDescripcion())) {
            throw new RuntimeException("La descripción de la instrucción '" + instruccion.getId() + 
                "' es obligatoria");
        }
        
        if (instruccion.getDuracion() < 0) {
            throw new RuntimeException("El tiempo de la instrucción '" + instruccion.getId() + 
                "' no puede ser negativo");
        }
    }
    
    /**
     * Valida la información del autor.
     * 
     * @param autor Autor a validar
     * @throws RuntimeException si el autor no es válido
     */
    private void validarAutor(Autor autor) {
        if (autor == null) {
            throw new RuntimeException("La receta debe tener un autor");
        }
        
        if (esStringVacio(autor.getNombre())) {
            throw new RuntimeException("El nombre del autor es obligatorio");
        }
        
        if (esStringVacio(autor.getCedula())) {
            throw new RuntimeException("La cédula del autor es obligatoria");
        }
        
        if (autor.getEdad() <= 0 || autor.getEdad() > 120) {
            throw new RuntimeException("La edad del autor debe estar entre 1 y 120 años. Edad recibida: " + 
                autor.getEdad());
        }
        
        if (autor.getExperiencia() < 0) {
            throw new RuntimeException("La experiencia del autor no puede ser negativa");
        }
        
        if (autor.getExperiencia() > autor.getEdad()) {
            throw new RuntimeException("La experiencia del autor no puede ser mayor a su edad");
        }
        
        if (!esEmailValido(autor.getEmail())) {
            throw new RuntimeException("El email del autor no tiene un formato válido: " + autor.getEmail());
        }
        
        if (autor.getPais() == null) {
            throw new RuntimeException("El país del autor es obligatorio");
        }
    }
    
    /**
     * Valida la información nutricional.
     * 
     * @param valor Valor nutricional a validar
     * @throws RuntimeException si la información nutricional no es válida
     */
    private void validarValorNutricional(ValorNutricional valor) {
        if (valor.getCalorias() < 0) {
            throw new RuntimeException("Las calorías no pueden ser negativas");
        }
        
        if (valor.getGrasas() < 0) {
            throw new RuntimeException("Las grasas no pueden ser negativas");
        }
        
        if (valor.getProteinas() < 0) {
            throw new RuntimeException("Las proteínas no pueden ser negativas");
        }
        
        if (valor.getCarbohidratos() < 0) {
            throw new RuntimeException("Los carbohidratos no pueden ser negativos");
        }
    }
    
    /**
     * Valida específicamente una receta de postre.
     * 
     * @param recetaPostre Receta de postre a validar
     * @throws RuntimeException si la receta de postre no es válida
     */
    private void validarRecetaPostre(RecetaPostre recetaPostre) {
        if (recetaPostre.getNivelDulzura() < DULZURA_MIN || recetaPostre.getNivelDulzura() > DULZURA_MAX) {
            throw new RuntimeException(
                String.format("El nivel de dulzura debe estar entre %d y %d. Valor recibido: %d", 
                DULZURA_MIN, DULZURA_MAX, recetaPostre.getNivelDulzura()));
        }
    }
    
    /**
     * Valida específicamente una receta especial.
     * 
     * @param recetaEspecial Receta especial a validar
     * @throws RuntimeException si la receta especial no es válida
     */
    private void validarRecetaEspecial(RecetaEspecial recetaEspecial) {
        if (esStringVacio(recetaEspecial.getEspecialidad())) {
            throw new RuntimeException("La especialidad es obligatoria para recetas especiales");
        }
    }
    
    /**
     * Valida que una búsqueda tenga criterios válidos.
     * 
     * @param criterio Criterio de búsqueda
     * @throws RuntimeException si el criterio no es válido
     */
    private void validarCriterioBusqueda(String criterio) {
        if (esStringVacio(criterio)) {
            throw new RuntimeException("El criterio de búsqueda no puede estar vacío");
        }
        
        if (criterio.length() < 2) {
            throw new RuntimeException("El criterio de búsqueda debe tener al menos 2 caracteres");
        }
    }
    
    /**
     * Verifica si una cadena está vacía o es null.
     * 
     * @param cadena Cadena a verificar
     * @return true si la cadena es null, vacía o contiene solo espacios
     */
    private boolean esStringVacio(String cadena) {
        return cadena == null || cadena.trim().isEmpty();
    }
    
    /**
     * Valida el formato de un email de forma básica.
     * 
     * @param email Email a validar
     * @return true si el email tiene un formato válido
     */
    private boolean esEmailValido(String email) {
        if (esStringVacio(email)) {
            return false;
        }
        
        return email.contains("@") && 
               email.indexOf("@") > 0 && 
               email.indexOf("@") < email.length() - 1 &&
               email.indexOf("@") == email.lastIndexOf("@") &&
               email.contains(".") &&
               email.lastIndexOf(".") > email.indexOf("@");
    }
}