package modelos;

import enums.Genero;
import interfaces.IImprimible;

/**
 * OOP: Clase Libro — demuestra COMPOSICIÓN, ENUM, CONSTANTES ESTÁTICAS y SOBRECARGA.
 *
 * COMPOSICIÓN (HAS-A): Libro TIENE UN Autor.
 * El objeto Autor es un atributo de Libro. Si el Libro "desaparece", el Autor
 * no necesariamente desaparece — es una relación de composición débil (agregación).
 *
 * Contraste con herencia: Libro NO hereda de Autor porque un Libro NO ES UN Autor.
 * La relación correcta es que un Libro TIENE UN Autor.
 *
 * USO DE ENUM: el género del libro se representa con el enum Genero, no con un String.
 * Esto garantiza que solo se puedan asignar géneros válidos y predefinidos.
 *
 * CONSTANTE ESTÁTICA: MAX_EJEMPLARES_POR_LIBRO es una constante compartida por
 * TODAS las instancias de Libro. Solo existe una copia en memoria.
 */
public class Libro implements IImprimible {

    // ─── Constante estática ────────────────────────────────────────────────────

    /**
     * OOP: Constante estática (static final).
     *
     * 'static': pertenece a la clase Libro, no a ninguna instancia específica.
     *           Se accede como Libro.MAX_EJEMPLARES_POR_LIBRO sin crear un objeto.
     * 'final':  su valor no puede cambiar después de ser asignado.
     *
     * Convención: las constantes se escriben en MAYÚSCULAS con guiones bajos.
     */
    public static final int MAX_EJEMPLARES_POR_LIBRO = 20;

    // ─── Atributos de instancia ───────────────────────────────────────────────

    private int id;
    private String isbn;
    private String titulo;

    // OOP: COMPOSICIÓN — Libro TIENE UN Autor (objeto de otra clase como atributo)
    private Autor autor;

    private String editorial;
    private int anio;
    private int cantidadEjemplares;

    // OOP: USO DE ENUM — el tipo del atributo es el enum Genero, no un String
    private Genero genero;

    // ─── Constructores (Sobrecarga) ───────────────────────────────────────────

    /**
     * OOP: Constructor 1 — COMPLETO.
     * Usado para reconstruir un libro leído desde el archivo libros.txt.
     *
     * @param id                identificador único del libro en el sistema
     * @param isbn              código ISBN internacional del libro
     * @param titulo            título del libro
     * @param autor             objeto Autor (composición)
     * @param editorial         nombre de la editorial
     * @param anio              año de publicación
     * @param cantidadEjemplares número de ejemplares disponibles en la biblioteca
     * @param genero            género literario (enum Genero)
     */
    public Libro(int id, String isbn, String titulo, Autor autor,
                 String editorial, int anio, int cantidadEjemplares, Genero genero) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.anio = anio;
        this.cantidadEjemplares = cantidadEjemplares;
        this.genero = genero;
    }

    /**
     * OOP: Constructor 2 — SIN ID (Sobrecarga de constructores).
     *
     * Se usa cuando se va a registrar un libro nuevo y el ID todavía no se ha
     * generado (lo asigna el repositorio automáticamente).
     * El ID se inicializa en 0 como valor temporal.
     *
     * @param isbn              código ISBN del libro
     * @param titulo            título del libro
     * @param autor             objeto Autor (composición)
     * @param editorial         editorial del libro
     * @param anio              año de publicación
     * @param cantidadEjemplares ejemplares disponibles
     * @param genero            género literario (enum Genero)
     */
    public Libro(String isbn, String titulo, Autor autor,
                 String editorial, int anio, int cantidadEjemplares, Genero genero) {
        this(0, isbn, titulo, autor, editorial, anio, cantidadEjemplares, genero);
    }

    /**
     * OOP: Constructor 3 — MÍNIMO (Sobrecarga de constructores).
     *
     * Se usa para búsquedas rápidas o para comparar libros por ISBN y título
     * sin necesitar todos los demás datos. El autor se asigna como "Desconocido"
     * usando el método estático Autor.desconocido().
     *
     * @param isbn   código ISBN del libro
     * @param titulo título del libro
     */
    public Libro(String isbn, String titulo) {
        // Llama al constructor completo con valores por defecto
        this(0, isbn, titulo, Autor.desconocido(), "", 0, 0, Genero.CLASICO);
    }

    // ─── Métodos de negocio ───────────────────────────────────────────────────

    /**
     * Verifica si el libro tiene ejemplares disponibles para préstamo.
     *
     * @return true si hay al menos un ejemplar disponible
     */
    public boolean estaDisponible() {
        return cantidadEjemplares > 0;
    }

    /**
     * Reduce en uno el número de ejemplares disponibles cuando se presta el libro.
     * Solo reduce si hay ejemplares disponibles.
     */
    public void reducirEjemplar() {
        if (cantidadEjemplares > 0) {
            cantidadEjemplares--;
        }
    }

    /**
     * Aumenta en uno el número de ejemplares cuando se devuelve el libro.
     * Respeta el límite máximo de ejemplares permitidos.
     */
    public void aumentarEjemplar() {
        if (cantidadEjemplares < MAX_EJEMPLARES_POR_LIBRO) {
            cantidadEjemplares++;
        }
    }

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() — incluye los datos del Autor a través de composición.
     *
     * Cuando se llama autor.toString(), se ejecuta el toString() de la clase Autor.
     * Esto demuestra cómo la composición permite acceder al comportamiento del
     * objeto contenido.
     *
     * @return representación legible del libro con su autor
     */
    @Override
    public String toString() {
        return "[" + id + "] " + titulo +
               " | Autor: " + autor.toString() +
               " | " + anio +
               " | " + genero.getDescripcion() +
               " | Ejemplares: " + cantidadEjemplares;
    }

    /**
     * OOP: equals() — dos libros son iguales si tienen el mismo ISBN.
     * El ISBN es el identificador único universal de un libro.
     *
     * @param obj objeto a comparar
     * @return true si ambos libros tienen el mismo ISBN
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Libro)) return false;
        Libro otro = (Libro) obj;
        return this.isbn.equals(otro.isbn);
    }

    // ─── Implementación de IImprimible ────────────────────────────────────────

    /**
     * OOP: Implementación de IImprimible.imprimir().
     * Muestra el libro en consola con formato completo.
     */
    @Override
    public void imprimir() {
        System.out.println(this.toString());
    }

    /**
     * OOP: Implementación de IImprimible.aLinea().
     *
     * Serializa el libro al formato del archivo libros.txt.
     * Nota: del Autor solo se guarda el nombre (no la nacionalidad) para
     * mantener simple el formato del archivo. La composición completa
     * se reconstruye en memoria al leer el archivo.
     *
     * @return línea con formato: id|isbn|titulo|autorNombre|editorial|anio|cantidadEjemplares|genero
     */
    @Override
    public String aLinea() {
        return id + "|" + isbn + "|" + titulo + "|" + autor.getNombre() + "|" +
               editorial + "|" + anio + "|" + cantidadEjemplares + "|" + genero.name();
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public int getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public int getAnio() {
        return anio;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    public Genero getGenero() {
        return genero;
    }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setCantidadEjemplares(int cantidadEjemplares) {
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
