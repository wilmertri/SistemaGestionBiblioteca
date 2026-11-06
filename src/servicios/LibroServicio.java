package servicios;

import enums.Genero;
import interfaces.IServicio;
import modelos.Libro;
import repositorios.LibroRepository;

import java.util.ArrayList;

/**
 * OOP: LibroServicio — capa de servicios para la entidad Libro.
 *
 * Responsabilidades:
 * - Gestionar la disponibilidad de ejemplares
 * - Proporcionar búsquedas sobrecargadas por distintos criterios
 * - Coordinar la actualización del archivo cuando cambia la cantidad de ejemplares
 *
 * A diferencia de EstudianteServicio y ProfesorServicio, LibroServicio solo opera
 * en MODO ARCHIVO (los libros siempre se persisten). Esto simplifica el diseño
 * y muestra que no todos los servicios necesitan modo dual.
 *
 * OOP: INTERFAZ — implementa IServicio<Libro>.
 * OOP: COMPOSICIÓN — tiene un LibroRepository como atributo.
 * OOP: SOBRECARGA DE MÉTODOS — múltiples versiones de buscar().
 */
public class LibroServicio implements IServicio<Libro> {

    // OOP: COMPOSICIÓN — el servicio TIENE UN repositorio
    private LibroRepository repositorio;

    /**
     * Constructor — crea el servicio con acceso a libros.txt.
     */
    public LibroServicio() {
        this.repositorio = new LibroRepository();
    }

    // ─── Implementación de IServicio ──────────────────────────────────────────

    /**
     * Retorna todos los libros del archivo libros.txt.
     *
     * @return lista de todos los libros registrados
     */
    @Override
    public ArrayList<Libro> getDataList() {
        return repositorio.getDataList();
    }

    /**
     * Busca libros cuyo título contenga el texto indicado.
     *
     * @param nombre texto a buscar en el título del libro
     * @return lista de libros que coinciden
     */
    @Override
    public ArrayList<Libro> buscarPorNombre(String nombre) {
        return repositorio.buscarPorTitulo(nombre);
    }

    /**
     * Busca un libro por su ID único.
     *
     * @param id identificador del libro
     * @return el libro con ese ID, o null si no existe
     */
    @Override
    public Libro buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    /**
     * Verifica si existe un libro con el ID dado.
     *
     * @param id identificador a verificar
     * @return true si el libro existe
     */
    @Override
    public boolean existeEntidad(int id) {
        return buscarPorId(id) != null;
    }

    /**
     * Imprime en consola todos los libros registrados.
     *
     * OOP: POLIMORFISMO — llama a imprimir() de cada libro (IImprimible).
     */
    @Override
    public void mostrarTodos() {
        ArrayList<Libro> todos = getDataList();
        if (todos == null || todos.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        System.out.println("[MODO ARCHIVO - libros.txt]");
        System.out.println("─".repeat(70));
        for (Libro libro : todos) {
            libro.imprimir();
        }
        System.out.println("─".repeat(70));
        System.out.println("Total: " + todos.size() + " libro(s)");
    }

    // ─── Búsquedas sobrecargadas ──────────────────────────────────────────────

    /**
     * OOP: SOBRECARGA — busca libros por género (enum Genero).
     * Mismo propósito que buscarPorNombre pero con criterio diferente.
     *
     * @param genero género literario a filtrar
     * @return lista de libros del género indicado
     */
    public ArrayList<Libro> buscar(Genero genero) {
        return repositorio.buscarPorGenero(genero);
    }

    /**
     * OOP: SOBRECARGA — busca libros publicados en un año específico.
     *
     * @param anio año de publicación a buscar
     * @return lista de libros publicados en ese año
     */
    public ArrayList<Libro> buscar(int anio) {
        ArrayList<Libro> resultado = new ArrayList<>();
        ArrayList<Libro> todos = getDataList();
        if (todos == null) return resultado;
        for (Libro libro : todos) {
            if (libro.getAnio() == anio) resultado.add(libro);
        }
        return resultado;
    }

    /**
     * OOP: SOBRECARGA — busca un libro por ISBN exacto.
     *
     * @param isbn código ISBN a buscar
     * @return el libro con ese ISBN, o null si no existe
     */
    public Libro buscar(String isbn) {
        return repositorio.buscarPorIsbn(isbn);
    }

    // ─── Métodos de escritura ─────────────────────────────────────────────────

    /**
     * Registra un nuevo libro en el sistema.
     * Genera el ID automáticamente si el libro tiene id = 0.
     *
     * @param libro objeto Libro a registrar
     */
    public void insertData(Libro libro) {
        if (libro.getId() == 0) {
            libro.setId(repositorio.generarSiguienteId());
        }
        repositorio.insertData(libro);
    }

    /**
     * Actualiza los datos de un libro existente.
     *
     * @param oldLibro libro con los datos actuales
     * @param newLibro libro con los datos actualizados
     */
    public void updateData(Libro oldLibro, Libro newLibro) {
        repositorio.updateData(oldLibro, newLibro);
    }

    /**
     * Elimina un libro del sistema.
     *
     * @param libro libro a eliminar
     */
    public void deleteData(Libro libro) {
        repositorio.deleteData(libro);
    }

    // ─── Métodos de negocio de disponibilidad ────────────────────────────────

    /**
     * Verifica si un libro tiene ejemplares disponibles para préstamo.
     *
     * @param idLibro ID del libro a verificar
     * @return true si hay al menos un ejemplar disponible
     */
    public boolean estaDisponible(int idLibro) {
        Libro libro = buscarPorId(idLibro);
        return libro != null && libro.estaDisponible();
    }

    /**
     * Registra la salida de un ejemplar del libro (al prestarlo).
     * Reduce en uno la cantidad de ejemplares y actualiza el archivo.
     *
     * @param idLibro ID del libro prestado
     */
    public void registrarSalida(int idLibro) {
        Libro libroActual = buscarPorId(idLibro);
        if (libroActual != null && libroActual.estaDisponible()) {
            // Clona el libro con los datos actuales (para usarlo como oldLibro en updateData)
            Libro libroAntes = clonarLibro(libroActual);
            libroActual.reducirEjemplar();
            repositorio.updateData(libroAntes, libroActual);
        }
    }

    /**
     * Registra la entrada de un ejemplar del libro (al devolverlo).
     * Aumenta en uno la cantidad de ejemplares y actualiza el archivo.
     *
     * @param idLibro ID del libro devuelto
     */
    public void registrarEntrada(int idLibro) {
        Libro libroActual = buscarPorId(idLibro);
        if (libroActual != null) {
            Libro libroAntes = clonarLibro(libroActual);
            libroActual.aumentarEjemplar();
            repositorio.updateData(libroAntes, libroActual);
        }
    }

    /**
     * Genera el siguiente ID disponible para un nuevo libro.
     *
     * @return siguiente ID disponible
     */
    public int generarSiguienteId() {
        return repositorio.generarSiguienteId();
    }

    // ─── Métodos auxiliares privados ─────────────────────────────────────────

    /**
     * Crea una copia del libro con la misma cantidad de ejemplares que tenía antes
     * de modificarse. Necesario para el método updateData del repositorio, que
     * busca la línea exacta del libro en el archivo para reemplazarla.
     *
     * @param libro libro a clonar
     * @return nuevo objeto Libro con los mismos datos
     */
    private Libro clonarLibro(Libro libro) {
        return new Libro(
                libro.getId(),
                libro.getIsbn(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getEditorial(),
                libro.getAnio(),
                libro.getCantidadEjemplares(),
                libro.getGenero()
        );
    }
}
