package repositorios;

import enums.Genero;
import interfaces.IRepository;
import modelos.Autor;
import modelos.Libro;

import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * OOP: LibroRepository — repositorio concreto para la entidad Libro.
 *
 * HERENCIA: extiende BaseRepository.
 * INTERFAZ: implementa IRepository<Libro>.
 *
 * Complejidades adicionales respecto a Estudiante/Profesor:
 *
 * 1. ENUM al leer: el género se guardó como nombre del enum ("NOVELA") y se
 *    reconstruye usando Genero.valueOf("NOVELA").
 *
 * 2. COMPOSICIÓN al leer: en el archivo solo se guarda el nombre del autor.
 *    Al leer, se reconstruye un objeto Autor con ese nombre. Así se demuestra
 *    que los archivos planos almacenan texto, pero los objetos en memoria
 *    pueden tener estructura más compleja (composición).
 *
 * 3. SOBRECARGA de métodos de búsqueda: buscarPorTitulo, buscarPorGenero,
 *    buscarPorIsbn, buscarPorId — mismo propósito, diferente criterio.
 */
public class LibroRepository extends BaseRepository implements IRepository<Libro> {

    /**
     * Constructor — usa el archivo libros.txt con delimitador pipe (|).
     */
    public LibroRepository() {
        super("libros.txt", "|");
    }

    /**
     * Lee todos los libros desde libros.txt y reconstruye los objetos completos.
     *
     * Formato de cada línea: id|isbn|titulo|autorNombre|editorial|anio|cantidadEjemplares|genero
     *
     * OOP: aquí se ve la COMPOSICIÓN en acción — se crea un objeto Autor
     * a partir del nombre guardado en el archivo, y se asigna dentro de Libro.
     *
     * @return lista de libros con objetos Autor embebidos, o null si no hay archivo
     */
    @Override
    public ArrayList<Libro> getDataList() {
        ArrayList<Libro> libros = null;
        ArrayList<String> lines = this.fileManage.getDataOfFile();

        if (lines != null) {
            libros = new ArrayList<>();
            for (String line : lines) {
                StringTokenizer tokens = new StringTokenizer(line, this.delimiter);
                int id = Integer.parseInt(tokens.nextToken());
                String isbn = tokens.nextToken();
                String titulo = tokens.nextToken();

                // OOP: COMPOSICIÓN — se crea un Autor con el nombre leído del archivo.
                // La nacionalidad no se guarda en el archivo para mantenerlo simple.
                String autorNombre = tokens.nextToken();
                Autor autor = new Autor(autorNombre, "Desconocida");

                String editorial = tokens.nextToken();
                int anio = Integer.parseInt(tokens.nextToken());
                int cantidadEjemplares = Integer.parseInt(tokens.nextToken());

                // OOP: ENUM — Genero.valueOf() convierte el String "NOVELA" al enum Genero.NOVELA
                Genero genero = Genero.valueOf(tokens.nextToken());

                Libro libro = new Libro(id, isbn, titulo, autor, editorial, anio, cantidadEjemplares, genero);
                libros.add(libro);
            }
        }
        return libros;
    }

    /**
     * Escribe un nuevo libro al final del archivo libros.txt.
     *
     * @param libro objeto Libro a persistir
     */
    @Override
    public void insertData(Libro libro) {
        this.fileManage.writeFile(this.getDataLine(libro));
    }

    /**
     * Reemplaza los datos de un libro existente en el archivo.
     *
     * @param oldLibro libro con los datos actuales
     * @param newLibro libro con los datos actualizados
     */
    @Override
    public void updateData(Libro oldLibro, Libro newLibro) {
        this.fileManage.updateFile(
                this.getDataLine(oldLibro),
                this.getDataLine(newLibro)
        );
    }

    /**
     * Elimina un libro del archivo libros.txt.
     *
     * @param libro libro a eliminar
     */
    @Override
    public void deleteData(Libro libro) {
        this.fileManage.deleteFile(this.getDataLine(libro));
    }

    /**
     * Convierte un objeto Libro a la línea de texto del archivo.
     *
     * Delega en libro.aLinea() que ya conoce su propio formato.
     * Nota: solo guarda el nombre del autor, no su nacionalidad.
     *
     * @param libro objeto Libro a serializar
     * @return cadena con formato: id|isbn|titulo|autorNombre|editorial|anio|cantidad|genero
     */
    @Override
    public String getDataLine(Libro libro) {
        return libro.aLinea();
    }

    // ─── Métodos de búsqueda adicionales (Sobrecarga) ─────────────────────────

    /**
     * OOP: Sobrecarga — busca libros cuyo título contenga el texto indicado.
     * La búsqueda es insensible a mayúsculas/minúsculas.
     *
     * @param titulo texto a buscar en el título del libro
     * @return lista de libros que coinciden
     */
    public ArrayList<Libro> buscarPorTitulo(String titulo) {
        ArrayList<Libro> resultado = new ArrayList<>();
        ArrayList<Libro> todos = getDataList();
        if (todos == null) return resultado;
        for (Libro libro : todos) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    /**
     * OOP: Sobrecarga — busca libros que pertenezcan a un género específico.
     *
     * @param genero género literario a filtrar (enum Genero)
     * @return lista de libros del género indicado
     */
    public ArrayList<Libro> buscarPorGenero(Genero genero) {
        ArrayList<Libro> resultado = new ArrayList<>();
        ArrayList<Libro> todos = getDataList();
        if (todos == null) return resultado;
        for (Libro libro : todos) {
            if (libro.getGenero() == genero) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    /**
     * OOP: Sobrecarga — busca un libro por su código ISBN.
     *
     * @param isbn código ISBN a buscar
     * @return el libro con ese ISBN, o null si no existe
     */
    public Libro buscarPorIsbn(String isbn) {
        ArrayList<Libro> todos = getDataList();
        if (todos == null) return null;
        for (Libro libro : todos) {
            if (libro.getIsbn().equals(isbn)) return libro;
        }
        return null;
    }

    /**
     * OOP: Sobrecarga — busca un libro por su ID único en el sistema.
     *
     * @param id identificador único del libro
     * @return el libro con ese ID, o null si no existe
     */
    public Libro buscarPorId(int id) {
        ArrayList<Libro> todos = getDataList();
        if (todos == null) return null;
        for (Libro libro : todos) {
            if (libro.getId() == id) return libro;
        }
        return null;
    }

    /**
     * Calcula el próximo ID disponible basándose en el ID más alto en el archivo.
     *
     * @return el siguiente ID a usar para un libro nuevo
     */
    public int generarSiguienteId() {
        ArrayList<Libro> todos = getDataList();
        if (todos == null || todos.isEmpty()) return 1;
        int maxId = 0;
        for (Libro libro : todos) {
            if (libro.getId() > maxId) maxId = libro.getId();
        }
        return maxId + 1;
    }
}
