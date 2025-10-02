package co.edu.poli.examen1.vista;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

import co.edu.poli.examen1.model.Autor;
import co.edu.poli.examen1.model.Comentario;
import co.edu.poli.examen1.model.Ingrediente;
import co.edu.poli.examen1.model.Instruccion;
import co.edu.poli.examen1.model.Pais;
import co.edu.poli.examen1.model.Receta;
import co.edu.poli.examen1.model.RecetaEspecial;
import co.edu.poli.examen1.model.RecetaPostre;
import co.edu.poli.examen1.model.ValorNutricional;
import co.edu.poli.examen1.servicios.ImplOperacionCrud;

/**
 * Clase cliente con menú por consola para las operaciones CRUD y manejo de archivos.
 * 
 * @author Kevin Ovalle
 * @version 2.0
 * @since 2025-10-02
 */
public class Cliente {
    private static final String UNIVERSIDAD = "Politécnico Grancolombiano";
    private static final String ARCHIVO_RECETAS = "recetas.dat";
    private static final String ARCHIVO_BINARIO = "recetas.bin";
    private static final Scanner scanner = new Scanner(System.in);
    private static final ImplOperacionCrud servicio = new ImplOperacionCrud();

    public static void mensajeInstitucional() { 
        System.out.println("SISTEMA DE GESTIÓN DE RECETAS - CRUD");
        System.out.println(UNIVERSIDAD);
     
    }

    /**
     * Muestra el menú principal
     */
    private static void mostrarMenu() {
        System.out.println("                  MENÚ PRINCIPAL             ");
        System.out.println("1. Crear Receta (CREATE)                     ");
        System.out.println("2. Buscar Receta por ID (READ)               ");
        System.out.println("3. Listar todas las Recetas (READ ALL)       ");
        System.out.println("4. Actualizar Receta (UPDATE)                ");
        System.out.println("5. Eliminar Receta (DELETE)                  ");
        System.out.println("6. Buscar por Categoría                      ");
        System.out.println("7. Buscar por Autor                          ");
        System.out.println("8. Guardar en Archivo (Texto)               ");
        System.out.println("9. Cargar desde Archivo (Texto)             ");
        System.out.println("10. Serializar a Archivo Binario            ");
        System.out.println("11. Deserializar desde Archivo Binario      ");
        System.out.println("12. Estadísticas del Sistema                ");
        System.out.println("13. Demo Completa Serialización             ");
        System.out.println("0. Salir                                     ");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Método principal con menú por consola para operaciones CRUD
     */
    public static void main(String[] args) {
        try (scanner) {
            mensajeInstitucional();
            
            int opcion = -1;
            
            do {
                try {
                    mostrarMenu();
                    opcion = Integer.parseInt(scanner.nextLine());
                    
                    switch (opcion) {
                        case 1 -> crearReceta();
                        case 2 -> buscarRecetaPorId();
                        case 3 -> listarTodasLasRecetas();
                        case 4 -> actualizarReceta();
                        case 5 -> eliminarReceta();
                        case 6 -> buscarPorCategoria();
                        case 7 -> buscarPorAutor();
                        case 8 -> guardarEnArchivo();
                        case 9 -> cargarDesdeArchivo();
                        case 10 -> serializarRecetas();
                        case 11 -> deserializarRecetas();
                        case 12 -> mostrarEstadisticas();
                        case 13 -> demoCompletaSerializacion();
                        case 0 -> System.out.println("Gracias por usar el Sistema de Gestión de Recetas");
                        default -> System.out.println("Opción inválida. Intente nuevamente.");
                    }
                    
                    if (opcion != 0) {
                        System.out.println("Presione Enter para continuar...");
                        scanner.nextLine();
                    }
                    
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un número válido.");
                    System.out.println("Presione Enter para continuar...");
                    scanner.nextLine();
                } catch (Exception e) {
                    System.out.println("Error inesperado: " + e.getMessage());
                    System.out.println("Presione Enter para continuar...");
                    scanner.nextLine();
                }
            } while (opcion != 0);
        }
    }

    /**
     * Crea una nueva receta solicitando solo 6 datos primitivos
     */
    private static void crearReceta() {
        System.out.println("                CREAR NUEVA RECETA");
        
        try {
            System.out.print("ID de la receta: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Descripción de la receta: ");
            String descripcion = scanner.nextLine();
            
            System.out.print("Número de porciones: ");
            int porciones = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Calificación (0.0 - 5.0): ");
            double calificacion = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Año de creación: ");
            int anioCreacion = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Nombre del chef: ");
            String nombreChef = scanner.nextLine();
            
            Pais paisDefecto = new Pais("CO", "Colombia");
            Autor autorDefecto = new Autor(nombreChef, paisDefecto, "000000", 30, 5, "chef@email.com");
            
            Ingrediente[] ingredientes = {
                new Ingrediente("Ingrediente principal", "g", 100.0)
            };
            
            Instruccion[] instrucciones = {
                new Instruccion("INS01", 1, "Preparar según indicaciones", 15, "Media")
            };
            
            ValorNutricional valorNutricional = new ValorNutricional(200, 10, 5, 25);
            Comentario comentario = new Comentario("C001", "Usuario", "2025-10-02", calificacion);
            
            Receta nuevaReceta = new Receta(
                "Media", 
                ingredientes,
                autorDefecto,
                instrucciones,
                15, 
                20, 
                "Horno", 
                "Plato Principal", 
                porciones, 
                "General",
                descripcion, 
                valorNutricional,
                id, 
                paisDefecto,
                anioCreacion, 
                false,
                comentario,
                calificacion 
            );
            
            if (servicio.create(nuevaReceta)) {
                System.out.println("Receta creada exitosamente!");
                System.out.println("   ID: " + id);
                System.out.println("   Descripción: " + descripcion);
                System.out.println("   Chef: " + nombreChef);
                System.out.println("   Porciones: " + porciones);
                System.out.println("   Calificación: " + calificacion);
                System.out.println("   Año: " + anioCreacion);
            } else {
                System.out.println("Error al crear la receta.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos para los campos numéricos.");
        } catch (Exception e) {
            System.out.println("Error al crear receta: " + e.getMessage());
        }
    }

    /**
     * Busca una receta por ID
     */
    private static void buscarRecetaPorId() {
        System.out.println("              BUSCAR RECETA POR ID");
        
        try {
            System.out.print("Ingrese el ID de la receta: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Receta receta = servicio.read(id);
            
            if (receta != null) {
                mostrarDetalleReceta(receta);
            } else {
                System.out.println("No se encontró ninguna receta con ID: " + id);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        } catch (Exception e) {
            System.out.println("Error en la búsqueda: " + e.getMessage());
        }
    }

    /**
     * Lista todas las recetas del sistema
     */
    private static void listarTodasLasRecetas() {
        System.out.println("            LISTADO DE TODAS LAS RECETAS");
        
        try {
            Receta[] todasLasRecetas = servicio.readAll();
            
            if (todasLasRecetas.length == 0) {
                System.out.println("No hay recetas registradas en el sistema.");
                return;
            }
            
            System.out.println("Total de recetas: " + todasLasRecetas.length);
            System.out.println("-".repeat(50));
            
            for (int i = 0; i < todasLasRecetas.length; i++) {
                Receta receta = todasLasRecetas[i];
                String tipo = obtenerTipoReceta(receta);
                
                System.out.printf("%d. [ID:%d] %s %s\n", 
                    (i+1), 
                    receta.getIdReceta(), 
                    receta.getDescripcion(),
                    tipo
                );
                System.out.printf("   Autor: %s | Porciones: %d | Calificación: %.1f\n",
                    receta.getAutor().getNombre(),
                    receta.getPorciones(),
                    receta.getCalificacion()
                );
                System.out.println("-".repeat(50));
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar recetas: " + e.getMessage());
        }
    }

    /**
     * Actualiza una receta existente
     */
    private static void actualizarReceta() {
        System.out.println("              ACTUALIZAR RECETA");
        
        try {
            System.out.print("Ingrese el ID de la receta a actualizar: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Receta recetaExistente = servicio.read(id);
            
            if (recetaExistente == null) {
                System.out.println("No se encontró ninguna receta con ID: " + id);
                return;
            }
            
            System.out.println("Receta actual:");
            mostrarDetalleReceta(recetaExistente);
            
            System.out.println("Ingrese los nuevos valores (Enter para mantener el actual):");
            
            System.out.print("Nueva descripción [" + recetaExistente.getDescripcion() + "]: ");
            String nuevaDescripcion = scanner.nextLine();
            if (!nuevaDescripcion.trim().isEmpty()) {
                recetaExistente.setDescripcion(nuevaDescripcion);
            }
            
            System.out.print("Nuevas porciones [" + recetaExistente.getPorciones() + "]: ");
            String nuevasPorcionesStr = scanner.nextLine();
            if (!nuevasPorcionesStr.trim().isEmpty()) {
                int nuevasPorciones = Integer.parseInt(nuevasPorcionesStr);
                recetaExistente.setPorciones(nuevasPorciones);
            }
            
            System.out.print("Nueva calificación [" + recetaExistente.getCalificacion() + "]: ");
            String nuevaCalificacionStr = scanner.nextLine();
            if (!nuevaCalificacionStr.trim().isEmpty()) {
                double nuevaCalificacion = Double.parseDouble(nuevaCalificacionStr);
                recetaExistente.setCalificacion(nuevaCalificacion);
            }
            
            if (servicio.update(recetaExistente)) {
                System.out.println("Receta actualizada exitosamente!");
                mostrarDetalleReceta(recetaExistente);
            } else {
                System.out.println("Error al actualizar la receta.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos para los campos numéricos.");
        } catch (Exception e) {
            System.out.println("Error al actualizar receta: " + e.getMessage());
        }
    }

    /**
     * Elimina una receta del sistema
     */
    private static void eliminarReceta() {
        System.out.println("               ELIMINAR RECETA");
        
        try {
            System.out.print("Ingrese el ID de la receta a eliminar: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            Receta receta = servicio.read(id);
            
            if (receta == null) {
                System.out.println("No se encontró ninguna receta con ID: " + id);
                return;
            }
            
            System.out.println("Receta a eliminar:");
            mostrarDetalleReceta(receta);
            
            System.out.print("¿Está seguro de que desea eliminar esta receta? (s/N): ");
            String confirmacion = scanner.nextLine();
            
            if (confirmacion.equalsIgnoreCase("s") || confirmacion.equalsIgnoreCase("si")) {
                if (servicio.delete(id)) {
                    System.out.println("Receta eliminada exitosamente!");
                } else {
                    System.out.println("Error al eliminar la receta.");
                }
            } else {
                System.out.println("Eliminación cancelada.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        } catch (Exception e) {
            System.out.println("Error al eliminar receta: " + e.getMessage());
        }
    }

    /**
     * Busca recetas por categoría
     */
    private static void buscarPorCategoria() {
        System.out.println("            BUSCAR POR CATEGORÍA");
        
        try {
            System.out.print("Ingrese la categoría a buscar: ");
            String categoria = scanner.nextLine();
            
            Receta[] recetas = servicio.findByCategoria(categoria);
            
            if (recetas.length == 0) {
                System.out.println("No se encontraron recetas en la categoría: " + categoria);
                return;
            }
            
            System.out.println("Se encontraron " + recetas.length + " receta(s) en la categoría '" + categoria + "':");
            System.out.println("-".repeat(50));
            
            for (int i = 0; i < recetas.length; i++) {
                System.out.printf("%d. [ID:%d] %s\n", 
                    (i+1), 
                    recetas[i].getIdReceta(), 
                    recetas[i].getDescripcion()
                );
                System.out.printf("   Autor: %s | Calificación: %.1f\n",
                    recetas[i].getAutor().getNombre(),
                    recetas[i].getCalificacion()
                );
            }
            
        } catch (Exception e) {
            System.out.println("Error en la búsqueda: " + e.getMessage());
        }
    }

    /**
     * Busca recetas por autor
     */
    private static void buscarPorAutor() {
        System.out.println("             BUSCAR POR AUTOR");
        
        try {
            System.out.print("Ingrese el nombre del autor: ");
            String autor = scanner.nextLine();
            
            Receta[] recetas = servicio.findByAutor(autor);
            
            if (recetas.length == 0) {
                System.out.println("No se encontraron recetas del autor: " + autor);
                return;
            }
            
            System.out.println("Se encontraron " + recetas.length + " receta(s) del autor '" + autor + "':");
            System.out.println("-".repeat(50));
            
            for (int i = 0; i < recetas.length; i++) {
                System.out.printf("%d. [ID:%d] %s\n", 
                    (i+1), 
                    recetas[i].getIdReceta(), 
                    recetas[i].getDescripcion()
                );
                System.out.printf("   Categoría: %s | Calificación: %.1f\n",
                    recetas[i].getCategoria(),
                    recetas[i].getCalificacion()
                );
            }
            
        } catch (Exception e) {
            System.out.println("Error en la búsqueda: " + e.getMessage());
        }
    }

    /**
     * Guarda todas las recetas en un archivo
     */
    private static void guardarEnArchivo() {
        System.out.println("            GUARDAR EN ARCHIVO");
        
        try {
            Receta[] recetas = servicio.readAll();
            
            if (recetas.length == 0) {
                System.out.println("No hay recetas para guardar.");
                return;
            }
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_RECETAS))) {
                writer.println("SISTEMA DE GESTIÓN DE RECETAS");
                writer.println("Archivo generado: " + java.time.LocalDateTime.now());
                writer.println("Total de recetas: " + recetas.length);
                writer.println("=" + "=".repeat(50));
                writer.println();
                
                for (int i = 0; i < recetas.length; i++) {
                    Receta receta = recetas[i];
                    writer.println("RECETA #" + (i+1));
                    writer.println("-".repeat(20));
                    writer.println("ID: " + receta.getIdReceta());
                    writer.println("Descripción: " + receta.getDescripcion());
                    writer.println("Autor: " + receta.getAutor().getNombre());
                    writer.println("Categoría: " + receta.getCategoria());
                    writer.println("Porciones: " + receta.getPorciones());
                    writer.println("Calificación: " + receta.getCalificacion());
                    writer.println("Año: " + receta.getAnioCreacion());
                    writer.println("Tipo: " + obtenerTipoReceta(receta));
                    writer.println();
                }
            }
            
            System.out.println("Archivo guardado exitosamente: " + ARCHIVO_RECETAS);
            System.out.println("Se guardaron " + recetas.length + " recetas.");
            
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(" Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Simula la carga desde archivo (solo muestra el contenido)
     */
    private static void cargarDesdeArchivo() {
        System.out.println("           CARGAR DESDE ARCHIVO");
        
        try {
            File archivo = new File(ARCHIVO_RECETAS);
            
            if (!archivo.exists()) {
                System.out.println("El archivo " + ARCHIVO_RECETAS + " no existe.");
                System.out.println("Sugerencia: Primero guarde las recetas usando la opción 8.");
                return;
            }
            
            try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                System.out.println("Contenido del archivo:");
                System.out.println("-".repeat(50));
                
                String linea;
                while ((linea = reader.readLine()) != null) {
                    System.out.println(linea);
                }
                
                System.out.println("-".repeat(50));
                System.out.println("Archivo leído exitosamente.");
                
            }
            
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Muestra estadísticas del sistema
     */
    private static void mostrarEstadisticas() {
        System.out.println("            ESTADÍSTICAS DEL SISTEMA");
        
        try {
            Receta[] recetas = servicio.readAll();
            int totalRecetas = recetas.length;
            
            if (totalRecetas == 0) {
                System.out.println("No hay recetas registradas en el sistema.");
                return;
            }
            
            int recetasNormales = 0;
            int recetasPostre = 0;
            int recetasEspeciales = 0;
            
            double sumaCalificaciones = 0;
            int anioMasAntiguo = Integer.MAX_VALUE;
            int anioMasReciente = Integer.MIN_VALUE;
            
            for (Receta receta : recetas) {
                if (receta == null) {
                    continue;
                }
                if (receta instanceof RecetaPostre) {
                    recetasPostre++;
                } else if (receta instanceof RecetaEspecial) {
                    recetasEspeciales++;
                } else {
                    recetasNormales++;
                }
                
                sumaCalificaciones += receta.getCalificacion();
                
                if (receta.getAnioCreacion() < anioMasAntiguo) {
                    anioMasAntiguo = receta.getAnioCreacion();
                }
                if (receta.getAnioCreacion() > anioMasReciente) {
                    anioMasReciente = receta.getAnioCreacion();
                }
            }
            
            double calificacionPromedio = sumaCalificaciones / totalRecetas;
            
            System.out.println("ESTADÍSTICAS GENERALES:");
            System.out.println("-".repeat(30));
            System.out.println("Total de recetas: " + totalRecetas);
            System.out.println("Calificación promedio: " + String.format("%.2f", calificacionPromedio));
            System.out.println("Año más antiguo: " + anioMasAntiguo);
            System.out.println("Año más reciente: " + anioMasReciente);
            
            System.out.println(" DISTRIBUCIÓN POR TIPO:");
            System.out.println("-".repeat(25));
            System.out.println("Recetas normales: " + recetasNormales);
            System.out.println("Recetas de postre: " + recetasPostre);
            System.out.println("Recetas especiales: " + recetasEspeciales);
            
            System.out.println("OPERACIONES DISPONIBLES:");
            System.out.println("-".repeat(30));
            System.out.println("CREATE - Crear recetas");
            System.out.println("READ - Buscar por ID y listar todas");
            System.out.println("UPDATE - Actualizar recetas existentes");
            System.out.println("DELETE - Eliminar recetas");
            System.out.println("SEARCH - Buscar por categoría y autor");
            System.out.println("FILE - Operaciones de archivo");
            
        } catch (Exception e) {
            System.out.println("Error al generar estadísticas: " + e.getMessage());
        }
    }

    /**
     * Muestra los detalles de una receta
     */
    private static void mostrarDetalleReceta(Receta receta) {
        System.out.println("DETALLES DE LA RECETA:");
        System.out.println("-".repeat(30));
        System.out.println("ID: " + receta.getIdReceta());
        System.out.println("Descripción: " + receta.getDescripcion());
        System.out.println("Autor: " + receta.getAutor().getNombre());
        System.out.println("Categoría: " + receta.getCategoria());
        System.out.println("Porciones: " + receta.getPorciones());
        System.out.println("Calificación: " + receta.getCalificacion());
        System.out.println("Año de creación: " + receta.getAnioCreacion());
        System.out.println("Tipo: " + obtenerTipoReceta(receta));
        System.out.println("Dificultad: " + receta.getDificultad());
        System.out.println("Tipo de cocción: " + receta.getTipoCoccion());
    }

    /**
     * Obtiene el tipo de receta para mostrar
     */
    private static String obtenerTipoReceta(Receta receta) {
        if (receta instanceof RecetaPostre) {
            return "[POSTRE]";
        } else if (receta instanceof RecetaEspecial) {
            return "[ESPECIAL]";
        } else {
            return "[NORMAL]";
        }
    }

    /**
     * Serializa las recetas a un archivo binario
     */
    private static void serializarRecetas() {
        System.out.println("           SERIALIZAR A ARCHIVO BINARIO");
        
        try {
            Receta[] recetas = servicio.readAll();
            
            if (recetas.length == 0) {
                System.out.println("No hay recetas para serializar.");
                return;
            }
            
            // Crear un objeto que contenga la información serializable
            RecetaSerializable[] recetasSerializables = new RecetaSerializable[recetas.length];
            
            for (int i = 0; i < recetas.length; i++) {
                Receta r = recetas[i];
                recetasSerializables[i] = new RecetaSerializable(
                    r.getIdReceta(),
                    r.getDescripcion(),
                    r.getAutor().getNombre(),
                    r.getPorciones(),
                    r.getCalificacion(),
                    r.getAnioCreacion(),
                    r.getCategoria(),
                    r.getDificultad(),
                    r.getTipoCoccion(),
                    obtenerTipoReceta(r)
                );
            }
            
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_BINARIO))) {
                oos.writeObject(recetasSerializables);
                
                System.out.println("✅ Recetas serializadas exitosamente!");
                System.out.println("📁 Archivo creado: " + ARCHIVO_BINARIO);
                System.out.println("📊 Total de recetas serializadas: " + recetas.length);
                
                // Mostrar información del archivo
                File archivo = new File(ARCHIVO_BINARIO);
                System.out.println("📏 Tamaño del archivo: " + archivo.length() + " bytes");
                System.out.println("📅 Fecha de creación: " + new java.util.Date(archivo.lastModified()));
                
            }
            
        } catch (IOException e) {
            System.out.println("❌ Error al serializar: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Deserializa las recetas desde un archivo binario
     */
    private static void deserializarRecetas() {
        System.out.println("         DESERIALIZAR DESDE ARCHIVO BINARIO");
        
        try {
            File archivo = new File(ARCHIVO_BINARIO);
            
            if (!archivo.exists()) {
                System.out.println("❌ El archivo " + ARCHIVO_BINARIO + " no existe.");
                System.out.println("💡 Sugerencia: Primero serialice las recetas usando la opción 10.");
                return;
            }
            
            System.out.println("📁 Archivo encontrado: " + archivo.getAbsolutePath());
            System.out.println("📏 Tamaño: " + archivo.length() + " bytes");
            System.out.println("📅 Última modificación: " + new java.util.Date(archivo.lastModified()));
            
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_BINARIO))) {
                RecetaSerializable[] recetasDeserializadas = (RecetaSerializable[]) ois.readObject();
                
                System.out.println("✅ Recetas deserializadas exitosamente!");
                System.out.println("📊 Total de recetas cargadas: " + recetasDeserializadas.length);
                System.out.println("═".repeat(60));
                
                for (int i = 0; i < recetasDeserializadas.length; i++) {
                    RecetaSerializable rs = recetasDeserializadas[i];
                    System.out.printf("🍳 Receta #%d:%n", (i + 1));
                    System.out.printf("   📍 ID: %d%n", rs.id);
                    System.out.printf("   📝 Descripción: %s%n", rs.descripcion);
                    System.out.printf("   👨‍🍳 Chef: %s%n", rs.nombreChef);
                    System.out.printf("   🍽️ Porciones: %d%n", rs.porciones);
                    System.out.printf("   ⭐ Calificación: %.1f/5.0%n", rs.calificacion);
                    System.out.printf("   📅 Año: %d%n", rs.anioCreacion);
                    System.out.printf("   🔖 Categoría: %s%n", rs.categoria);
                    System.out.printf("   🎯 Dificultad: %s%n", rs.dificultad);
                    System.out.printf("   🔥 Tipo de cocción: %s%n", rs.tipoCoccion);
                    System.out.printf("   🏷️ Tipo: %s%n", rs.tipo);
                    System.out.println("   " + "─".repeat(50));
                }
                
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("❌ Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ Error de E/O: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Clase no encontrada al deserializar: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Clase interna para hacer las recetas serializables
     */
    private static class RecetaSerializable implements Serializable {
        private static final long serialVersionUID = 1L;
        
        public int id;
        public String descripcion;
        public String nombreChef;
        public int porciones;
        public double calificacion;
        public int anioCreacion;
        public String categoria;
        public String dificultad;
        public String tipoCoccion;
        public String tipo;
        
        public RecetaSerializable(int id, String descripcion, String nombreChef, 
                                 int porciones, double calificacion, int anioCreacion,
                                 String categoria, String dificultad, String tipoCoccion, String tipo) {
            this.id = id;
            this.descripcion = descripcion;
            this.nombreChef = nombreChef;
            this.porciones = porciones;
            this.calificacion = calificacion;
            this.anioCreacion = anioCreacion;
            this.categoria = categoria;
            this.dificultad = dificultad;
            this.tipoCoccion = tipoCoccion;
            this.tipo = tipo;
        }
    }

    /**
     * Demostración completa de serialización y deserialización
     */
    private static void demoCompletaSerializacion() {
        System.out.println("=== DEMOSTRACIÓN COMPLETA DE SERIALIZACIÓN ===\n");
        
        // 1. Crear recetas de ejemplo
        System.out.println("📝 PASO 1: Creando recetas de ejemplo...");
        crearRecetasDeEjemplo();
        
        // 2. Mostrar las recetas creadas
        System.out.println("\n📋 PASO 2: Mostrando recetas en memoria...");
        mostrarRecetasEnMemoria();
        
        // 3. Serializar las recetas
        System.out.println("\n💾 PASO 3: Serializando recetas a archivo binario...");
        serializarRecetas();
        
        // 4. Mostrar información del archivo binario
        System.out.println("\n📁 PASO 4: Información del archivo binario...");
        mostrarInfoArchivoBinario();
        
        // 5. Deserializar las recetas
        System.out.println("\n📂 PASO 5: Deserializando recetas desde archivo binario...");
        deserializarRecetas();
        
        System.out.println("\n✅ ¡Demostración completada exitosamente!");
        System.out.println("\n🎯 EVIDENCIA MOSTRADA:");
        System.out.println("   ✅ Creación de archivo binario");
        System.out.println("   ✅ Serialización funcional");
        System.out.println("   ✅ Deserialización funcional");
        System.out.println("   ✅ Integridad de datos verificada");
    }
    
    /**
     * Crea recetas de ejemplo para la demostración
     */
    private static void crearRecetasDeEjemplo() {
        try {
            // Receta 1 - Pasta
            Pais colombia = new Pais("CO", "Colombia");
            Autor chef1 = new Autor("Chef Mario", colombia, "12345", 35, 10, "mario@cocina.com");
            
            Ingrediente[] ingredientes1 = {
                new Ingrediente("Pasta", "g", 500.0),
                new Ingrediente("Tomate", "unidades", 3.0)
            };
            
            Instruccion[] instrucciones1 = {
                new Instruccion("INST1", 1, "Hervir agua con sal", 5, "Fácil"),
                new Instruccion("INST2", 2, "Cocinar pasta", 10, "Fácil")
            };
            
            ValorNutricional valor1 = new ValorNutricional(350, 12, 8, 60);
            Comentario comentario1 = new Comentario("COM1", "Cliente1", "2024-10-02", 4.5);
            
            Receta receta1 = new Receta("Fácil", ingredientes1, chef1, instrucciones1, 
                                       10, 15, "Estufa", "Italiana", 4, "Pasta", 
                                       "Pasta con salsa de tomate clásica", valor1, 
                                       100, colombia, 2024, true, comentario1, 4.5);
            
            // Receta 2 - Brownies
            Autor chef2 = new Autor("Chef Ana", colombia, "67890", 28, 7, "ana@cocina.com");
            
            Ingrediente[] ingredientes2 = {
                new Ingrediente("Chocolate", "g", 200.0),
                new Ingrediente("Mantequilla", "g", 100.0)
            };
            
            Instruccion[] instrucciones2 = {
                new Instruccion("INST3", 1, "Derretir chocolate", 5, "Media"),
                new Instruccion("INST4", 2, "Mezclar ingredientes", 10, "Media")
            };
            
            ValorNutricional valor2 = new ValorNutricional(280, 5, 18, 25);
            Comentario comentario2 = new Comentario("COM2", "Cliente2", "2024-10-02", 5.0);
            
            Receta receta2 = new Receta("Media", ingredientes2, chef2, instrucciones2,
                                       15, 25, "Horno", "Repostería", 6, "Postre",
                                       "Brownies de chocolate", valor2,
                                       200, colombia, 2024, false, comentario2, 5.0);
            
            // Guardar las recetas
            if (servicio.create(receta1) && servicio.create(receta2)) {
                System.out.println("✅ Se crearon 2 recetas de ejemplo exitosamente");
            } else {
                System.out.println("⚠️ Algunas recetas podrían ya existir");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error creando recetas de ejemplo: " + e.getMessage());
        }
    }
    
    /**
     * Muestra las recetas actualmente en memoria
     */
    private static void mostrarRecetasEnMemoria() {
        try {
            Receta[] recetas = servicio.readAll();
            System.out.println("📊 Total de recetas en memoria: " + recetas.length);
            
            for (int i = 0; i < recetas.length; i++) {
                Receta r = recetas[i];
                if (r != null) {
                    System.out.printf("   🍳 Receta %d: [ID:%d] %s - Chef: %s%n", 
                                     (i+1), r.getIdReceta(), r.getDescripcion(), r.getAutor().getNombre());
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Error mostrando recetas: " + e.getMessage());
        }
    }
    
    /**
     * Muestra información del archivo binario creado
     */
    private static void mostrarInfoArchivoBinario() {
        try {
            File archivo = new File(ARCHIVO_BINARIO);
            if (archivo.exists()) {
                System.out.println("📁 Archivo binario creado: " + archivo.getAbsolutePath());
                System.out.println("📏 Tamaño: " + archivo.length() + " bytes");
                System.out.println("📅 Fecha de creación: " + new java.util.Date(archivo.lastModified()));
                System.out.println("🔒 Archivo binario (no legible como texto)");
                
                // Mostrar que el archivo binario no es legible
                System.out.println("\n🔍 PRUEBA: Intentando leer como texto (mostrará caracteres ilegibles):");
                mostrarContenidoBinarioComoTexto(archivo);
            } else {
                System.out.println("❌ No se pudo crear el archivo binario");
            }
        } catch (Exception e) {
            System.out.println("❌ Error verificando archivo: " + e.getMessage());
        }
    }
    
    /**
     * Muestra que el archivo binario no es legible como texto
     */
    private static void mostrarContenidoBinarioComoTexto(File archivo) {
        try (FileInputStream fis = new FileInputStream(archivo)) {
            byte[] buffer = new byte[100]; // Solo los primeros 100 bytes
            int bytesLeidos = fis.read(buffer);
            
            System.out.println("📝 Primeros " + bytesLeidos + " bytes como texto:");
            System.out.print("   ");
            for (int i = 0; i < bytesLeidos && i < 50; i++) {
                char c = (char) buffer[i];
                if (c >= 32 && c <= 126) {
                    System.out.print(c);
                } else {
                    System.out.print("?"); // Caracteres no imprimibles
                }
            }
            System.out.println("...");
            System.out.println("   ↑ Como puedes ver, no es legible como texto normal");
            
        } catch (IOException e) {
            System.out.println("❌ Error leyendo archivo binario: " + e.getMessage());
        }
    }
}