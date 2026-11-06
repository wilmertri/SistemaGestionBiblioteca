package ui;

import enums.Genero;
import modelos.Autor;
import modelos.Libro;
import servicios.LibroServicio;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * OOP: MenuLibros — UI de gestión de libros.
 *
 * Características adicionales respecto a otros menús:
 * - Al registrar un libro, el usuario selecciona el género desde un listado
 *   de los valores del enum Genero (demuestra iteración de enum con values()).
 * - Al registrar, se crea un objeto Autor (composición visible para el usuario).
 *
 * OOP: COMPOSICIÓN — MenuLibros TIENE UN LibroServicio.
 */
public class MenuLibros {

    private LibroServicio servicio;
    private Scanner scanner;

    /**
     * Constructor — recibe el servicio y el scanner compartidos.
     *
     * @param servicio servicio de libros ya configurado
     * @param scanner  scanner de consola compartido
     */
    public MenuLibros(LibroServicio servicio, Scanner scanner) {
        this.servicio = servicio;
        this.scanner = scanner;
    }

    /**
     * Muestra el submenú de gestión de libros y procesa la opción elegida.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║      GESTIÓN DE LIBROS       ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.println("1. Listar todos los libros");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Buscar por título");
            System.out.println("4. Buscar por ISBN");
            System.out.println("5. Buscar por género");
            System.out.println("6. Buscar por año de publicación");
            System.out.println("7. Registrar nuevo libro");
            System.out.println("8. Actualizar libro");
            System.out.println("9. Eliminar libro");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: listarTodos();          break;
                case 2: buscarPorId();          break;
                case 3: buscarPorTitulo();      break;
                case 4: buscarPorIsbn();        break;
                case 5: buscarPorGenero();      break;
                case 6: buscarPorAnio();        break;
                case 7: registrarLibro();       break;
                case 8: actualizarLibro();      break;
                case 9: eliminarLibro();        break;
                case 0: System.out.println("Volviendo al menú principal..."); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ─── Opciones del menú ────────────────────────────────────────────────────

    private void listarTodos() {
        System.out.println("\n--- LISTADO DE LIBROS ---");
        servicio.mostrarTodos();
    }

    private void buscarPorId() {
        System.out.print("Ingrese el ID del libro: ");
        int id = leerEntero();
        Libro encontrado = servicio.buscarPorId(id);
        if (encontrado != null) {
            System.out.println("\nLibro encontrado:");
            encontrado.imprimir();
        } else {
            System.out.println("No se encontró ningún libro con ID " + id);
        }
    }

    private void buscarPorTitulo() {
        System.out.print("Ingrese el título o parte del título: ");
        String titulo = scanner.nextLine();
        ArrayList<Libro> resultados = servicio.buscarPorNombre(titulo);
        mostrarListaLibros(resultados);
    }

    private void buscarPorIsbn() {
        System.out.print("Ingrese el ISBN del libro: ");
        String isbn = scanner.nextLine();
        Libro encontrado = servicio.buscar(isbn);
        if (encontrado != null) {
            System.out.println("\nLibro encontrado:");
            encontrado.imprimir();
        } else {
            System.out.println("No se encontró ningún libro con ISBN '" + isbn + "'");
        }
    }

    private void buscarPorGenero() {
        System.out.println("\nSeleccione el género:");
        Genero generoSeleccionado = seleccionarGenero();
        if (generoSeleccionado == null) return;

        ArrayList<Libro> resultados = servicio.buscar(generoSeleccionado);
        mostrarListaLibros(resultados);
    }

    private void buscarPorAnio() {
        System.out.print("Ingrese el año de publicación: ");
        int anio = leerEntero();
        ArrayList<Libro> resultados = servicio.buscar(anio);
        mostrarListaLibros(resultados);
    }

    private void registrarLibro() {
        System.out.println("\n--- REGISTRAR NUEVO LIBRO ---");
        System.out.println("(El libro se guardará en libros.txt — ALMACENAMIENTO PERMANENTE)");

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        // OOP: COMPOSICIÓN — se crea un objeto Autor separado, que luego se
        // inyecta como parte del objeto Libro. Libro TIENE UN Autor.
        System.out.print("Nombre del autor: ");
        String autorNombre = scanner.nextLine();
        System.out.print("Nacionalidad del autor: ");
        String autorNacionalidad = scanner.nextLine();
        Autor autor = new Autor(autorNombre, autorNacionalidad);

        System.out.print("Editorial: ");
        String editorial = scanner.nextLine();

        System.out.print("Año de publicación: ");
        int anio = leerEntero();

        System.out.print("Cantidad de ejemplares disponibles: ");
        int ejemplares = leerEntero();

        // OOP: ENUM — se muestra la lista de géneros iterando el enum con values()
        System.out.println("\nSeleccione el género:");
        Genero genero = seleccionarGenero();
        if (genero == null) {
            System.out.println("Registro cancelado.");
            return;
        }

        // OOP: Constructor sin ID (el servicio genera el ID automáticamente)
        Libro nuevo = new Libro(isbn, titulo, autor, editorial, anio, ejemplares, genero);
        servicio.insertData(nuevo);
        System.out.println("Libro registrado exitosamente con ID " + nuevo.getId());
    }

    private void actualizarLibro() {
        System.out.println("\n--- ACTUALIZAR LIBRO ---");
        System.out.print("Ingrese el ID del libro a actualizar: ");
        int id = leerEntero();

        Libro actual = servicio.buscarPorId(id);
        if (actual == null) {
            System.out.println("No se encontró ningún libro con ID " + id);
            return;
        }

        System.out.println("Datos actuales:");
        actual.imprimir();
        System.out.println("\nIngrese los nuevos datos (Enter para mantener el valor actual):");

        System.out.print("Título [" + actual.getTitulo() + "]: ");
        String titulo = scanner.nextLine();
        if (titulo.isEmpty()) titulo = actual.getTitulo();

        System.out.print("Editorial [" + actual.getEditorial() + "]: ");
        String editorial = scanner.nextLine();
        if (editorial.isEmpty()) editorial = actual.getEditorial();

        System.out.print("Año [" + actual.getAnio() + "]: ");
        String anioStr = scanner.nextLine();
        int anio = anioStr.isEmpty() ? actual.getAnio() : Integer.parseInt(anioStr);

        System.out.print("Ejemplares [" + actual.getCantidadEjemplares() + "]: ");
        String ejemplaresStr = scanner.nextLine();
        int ejemplares = ejemplaresStr.isEmpty() ? actual.getCantidadEjemplares() : Integer.parseInt(ejemplaresStr);

        Libro actualizado = new Libro(id, actual.getIsbn(), titulo, actual.getAutor(),
                                      editorial, anio, ejemplares, actual.getGenero());
        servicio.updateData(actual, actualizado);
        System.out.println("Libro actualizado exitosamente.");
    }

    private void eliminarLibro() {
        System.out.println("\n--- ELIMINAR LIBRO ---");
        System.out.print("Ingrese el ID del libro a eliminar: ");
        int id = leerEntero();

        Libro encontrado = servicio.buscarPorId(id);
        if (encontrado == null) {
            System.out.println("No se encontró ningún libro con ID " + id);
            return;
        }

        System.out.println("¿Está seguro de eliminar el siguiente libro?");
        encontrado.imprimir();
        System.out.print("Confirmar eliminación (s/n): ");
        String confirmacion = scanner.nextLine();

        if ("s".equalsIgnoreCase(confirmacion) || "si".equalsIgnoreCase(confirmacion)) {
            servicio.deleteData(encontrado);
            System.out.println("Libro eliminado exitosamente.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    // ─── Utilidades ───────────────────────────────────────────────────────────

    /**
     * Muestra el listado de valores del enum Genero y permite al usuario elegir uno.
     *
     * OOP: ENUM — Genero.values() retorna un arreglo con todas las constantes del enum.
     * Esto permite mostrarlas dinámicamente sin necesidad de hardcodear los nombres.
     *
     * @return el Genero seleccionado, o null si la opción es inválida
     */
    private Genero seleccionarGenero() {
        Genero[] generos = Genero.values();
        for (int i = 0; i < generos.length; i++) {
            System.out.println((i + 1) + ". " + generos[i].getDescripcion());
        }
        System.out.print("Opción: ");
        int opcion = leerEntero();
        if (opcion < 1 || opcion > generos.length) {
            System.out.println("Género no válido.");
            return null;
        }
        return generos[opcion - 1];
    }

    private void mostrarListaLibros(ArrayList<Libro> libros) {
        if (libros == null || libros.isEmpty()) {
            System.out.println("No se encontraron libros con ese criterio.");
        } else {
            System.out.println("\nResultados encontrados (" + libros.size() + "):");
            for (Libro libro : libros) {
                libro.imprimir();
            }
        }
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
