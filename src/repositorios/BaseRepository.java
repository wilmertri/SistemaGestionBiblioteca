package repositorios;

import persistencia.FileManage;

/**
 * OOP: BaseRepository — clase abstracta base para todos los repositorios.
 *
 * HERENCIA: todos los repositorios concretos extienden esta clase.
 * Centraliza los atributos comunes que todos los repositorios necesitan:
 *   - fileManage: para leer y escribir en el archivo de texto
 *   - delimiter: el separador de campos dentro de cada línea
 *
 * ABSTRACCIÓN: al ser abstracta, no se puede instanciar directamente.
 * Solo sirve como plantilla para las subclases.
 *
 * ENCAPSULACIÓN: los atributos son 'protected' — accesibles por las subclases
 * (EstudianteRepository, ProfesorRepository, etc.) pero no desde fuera de la jerarquía.
 *
 * COMPOSICIÓN: BaseRepository TIENE UN FileManage. Los repositorios heredan
 * esta composición y pueden usar this.fileManage directamente.
 *
 * ¿Por qué separar BaseRepository de los repositorios concretos?
 * Si en el futuro se cambia de archivos .txt a archivos .csv, o se agrega
 * compresión, solo se modifica FileManage — los repositorios no cambian.
 */
public abstract class BaseRepository {

    // OOP: Encapsulación con 'protected' — accesible desde esta clase y sus subclases
    protected FileManage fileManage;
    protected String delimiter;

    /**
     * Constructor — inicializa FileManage con el nombre del archivo correspondiente.
     *
     * Las subclases llaman este constructor con super(nameFile, delimiter):
     *   EstudianteRepository → super("estudiantes.txt", "|")
     *   ProfesorRepository   → super("profesores.txt", "|")
     *   LibroRepository      → super("libros.txt", "|")
     *   PrestamoRepository   → super("prestamos.txt", "|")
     *
     * @param nameFile  nombre del archivo de datos (ej: "estudiantes.txt")
     * @param delimiter separador de campos dentro de cada línea (ej: "|")
     */
    public BaseRepository(String nameFile, String delimiter) {
        this.fileManage = new FileManage(nameFile);
        this.delimiter = delimiter;
    }
}
