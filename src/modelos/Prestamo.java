package modelos;

/**
 * OOP: Clase Prestamo — demuestra COMPOSICIÓN MÚLTIPLE y ATRIBUTO ESTÁTICO.
 *
 * COMPOSICIÓN MÚLTIPLE: Prestamo TIENE UN Usuario Y TIENE UN Libro.
 * Un préstamo es la relación entre un usuario y un libro con fechas y estado.
 * Si el préstamo se elimina, el Usuario y el Libro siguen existiendo — esto
 * es AGREGACIÓN (forma débil de composición).
 *
 * Contraste:
 * - IS-A (herencia): Prestamo NO ES UN Usuario ni UN Libro
 * - HAS-A (composición): Prestamo TIENE UN Usuario y TIENE UN Libro
 *
 * ATRIBUTO ESTÁTICO: contadorPrestamos es compartido por TODAS las instancias
 * de Prestamo. Permite generar IDs únicos sin necesidad de una base de datos.
 *
 * MÉTODO ESTÁTICO: generarId() puede llamarse sin crear un objeto Prestamo.
 */
public class Prestamo {

    // ─── Atributo estático (compartido entre todas las instancias) ────────────

    /**
     * OOP: Atributo estático — existe una ÚNICA copia de esta variable en memoria,
     * independientemente de cuántos objetos Prestamo se creen.
     *
     * Cada vez que se llama generarId(), este contador aumenta, garantizando
     * que cada préstamo tenga un ID único durante la sesión del programa.
     */
    private static int contadorPrestamos = 0;

    // ─── Atributos de instancia ───────────────────────────────────────────────

    private int id;

    // OOP: COMPOSICIÓN — Prestamo TIENE UN Usuario (el que hace el préstamo)
    private Usuario usuario;

    // OOP: COMPOSICIÓN — Prestamo TIENE UN Libro (el que se presta)
    private Libro libro;

    private String fechaInicio;    // formato: "yyyy-MM-dd"
    private String fechaFin;       // fecha máxima de devolución
    private String estado;         // "ACTIVO", "DEVUELTO" o "VENCIDO"

    // ─── Constructor ──────────────────────────────────────────────────────────

    /**
     * Constructor completo de Prestamo.
     *
     * Recibe objetos completos de Usuario y Libro (composición),
     * no solo sus IDs. Esto permite acceder a todos sus datos directamente.
     *
     * @param id          identificador único del préstamo
     * @param usuario     objeto Usuario que solicita el préstamo (Estudiante o Profesor)
     * @param libro       objeto Libro que se presta
     * @param fechaInicio fecha de inicio del préstamo (formato "yyyy-MM-dd")
     * @param fechaFin    fecha límite de devolución (formato "yyyy-MM-dd")
     * @param estado      estado del préstamo: "ACTIVO", "DEVUELTO" o "VENCIDO"
     */
    public Prestamo(int id, Usuario usuario, Libro libro,
                    String fechaInicio, String fechaFin, String estado) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    // ─── Método estático ──────────────────────────────────────────────────────

    /**
     * OOP: Método estático — genera el próximo ID disponible para un préstamo.
     *
     * Se llama directamente sobre la clase: Prestamo.generarId()
     * No requiere crear un objeto Prestamo para usarlo.
     *
     * En cada sesión del programa el contador empieza en 0. Para un sistema
     * de producción, este ID vendría de la última línea del archivo prestamos.txt.
     *
     * @return el siguiente ID disponible (incrementa el contador global)
     */
    public static int generarId() {
        return ++contadorPrestamos;
    }

    /**
     * OOP: Método estático — inicializa el contador a partir de un valor dado.
     * Se llama al cargar el archivo para que los nuevos IDs continúen desde el último.
     *
     * @param ultimoId el ID más alto encontrado en el archivo de prestamos
     */
    public static void inicializarContador(int ultimoId) {
        if (ultimoId > contadorPrestamos) {
            contadorPrestamos = ultimoId;
        }
    }

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() — demuestra el acceso a datos a través de la composición.
     *
     * Al llamar usuario.getNombre() y libro.getTitulo(), se accede a los datos
     * de los objetos contenidos. Esto es la composición en acción:
     * Prestamo puede usar los métodos de sus objetos miembro.
     *
     * @return representación legible del préstamo
     */
    @Override
    public String toString() {
        return "Préstamo #" + id +
               " | Usuario: " + usuario.getNombre() +
               " (" + usuario.getTipoUsuario().replace("modelos.", "") + ")" +
               " | Libro: " + libro.getTitulo() +
               " | Inicio: " + fechaInicio +
               " | Vence: " + fechaFin +
               " | Estado: " + estado;
    }

    /**
     * OOP: equals() — dos préstamos son iguales si tienen el mismo ID.
     *
     * @param obj objeto a comparar
     * @return true si ambos préstamos tienen el mismo id
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Prestamo)) return false;
        Prestamo otro = (Prestamo) obj;
        return this.id == otro.id;
    }

    // ─── Serialización para archivo ───────────────────────────────────────────

    /**
     * Convierte el préstamo al formato del archivo prestamos.txt.
     *
     * En el archivo se guardan los IDs de usuario y libro (no los objetos completos),
     * ya que los archivos solo pueden almacenar texto plano.
     * Al leer el archivo, el PrestamoRepository reconstruye los objetos completos
     * usando los IDs para buscarlos en sus respectivos repositorios.
     *
     * @return línea con formato: id|idUsuario|tipoUsuario|idLibro|fechaInicio|fechaFin|estado
     */
    public String aLineaArchivo() {
        return id + "|" + usuario.getId() + "|" + usuario.getTipoUsuario() + "|" +
               libro.getId() + "|" + fechaInicio + "|" + fechaFin + "|" + estado;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }
}
