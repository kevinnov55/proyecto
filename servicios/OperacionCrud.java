package co.edu.poli.examen1.servicios;

import co.edu.poli.examen1.model.*;

/**
 * Clase abstracta que define las operaciones CRUD (Create, Read, Update, Delete)
 * para el manejo de recetas en el sistema de gestión de recetas.
 * 
 * Esta clase abstracta proporciona un contrato para todas las operaciones básicas
 * que se pueden realizar sobre las recetas, incluyendo creación, lectura,
 * actualización, eliminación y búsquedas específicas.
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-09-25
 */
public abstract class OperacionCrud {
    
    /**
     * Crea una nueva receta en el sistema.
     * La receta se inserta en la primera posición null encontrada de izquierda a derecha.
     * Si el array está lleno, se expande automáticamente para permitir agregación infinita.
     * 
     * @param receta La receta a crear. No puede ser null.
     * @return true si la receta se creó exitosamente
     * @throws RuntimeException si la receta es null o no pasa las validaciones
     */
    public abstract boolean create(Receta receta);
    
    /**
     * Lee una receta específica del sistema basándose en su ID.
     * 
     * @param id El ID de la receta a buscar. Debe ser mayor a 0.
     * @return La receta encontrada, o null si no existe
     * @throws RuntimeException si el ID es inválido
     */
    public abstract Receta read(int id);
    
    /**
     * Actualiza una receta existente en el sistema.
     * La receta se busca por ID y se reemplaza completamente.
     * 
     * @param receta La receta con los datos actualizados. No puede ser null.
     * @return true si la receta se actualizó exitosamente
     * @throws RuntimeException si la receta es null, no pasa las validaciones o no existe
     */
    public abstract boolean update(Receta receta);
    
    /**
     * Elimina una receta del sistema basándose en su ID.
     * La posición de la receta eliminada queda como null.
     * 
     * @param id El ID de la receta a eliminar. Debe ser mayor a 0.
     * @return true si la receta se eliminó exitosamente
     * @throws RuntimeException si el ID es inválido o la receta no existe
     */
    public abstract boolean delete(int id);
    
    /**
     * Obtiene todas las recetas almacenadas en el sistema.
     * 
     * @return Array con todas las recetas no-null del sistema
     */
    public abstract Receta[] readAll();
    
    /**
     * Busca recetas por categoría específica.
     * 
     * @param categoria La categoría a buscar. No puede ser null o vacía.
     * @return Array con las recetas que coinciden con la categoría
     * @throws RuntimeException si la categoría es inválida
     */
    public abstract Receta[] findByCategoria(String categoria);
    
    /**
     * Busca recetas por autor específico.
     * 
     * @param nombreAutor El nombre del autor a buscar. No puede ser null o vacío.
     * @return Array con las recetas que coinciden con el autor
     * @throws RuntimeException si el nombre del autor es inválido
     */
    public abstract Receta[] findByAutor(String nombreAutor);
    
    /**
     * Obtiene el número total de recetas almacenadas en el sistema.
     * 
     * @return Cantidad de recetas no-null en el sistema
     */
    public abstract int count();
    
    /**
     * Verifica si una receta con el ID específico existe en el sistema.
     * 
     * @param id El ID de la receta a verificar
     * @return true si existe una receta con ese ID, false en caso contrario
     */
    public abstract boolean exists(int id);
}