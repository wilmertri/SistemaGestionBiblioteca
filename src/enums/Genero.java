package enums;

/**
 * OOP: Enum — tipo especial de clase que define un conjunto fijo de constantes.
 *
 * A diferencia de usar Strings como "NOVELA" o "CIENCIA" directamente en el código
 * (lo que se llama "magic strings"), un enum garantiza que los valores son válidos
 * en tiempo de compilación. Si escribes Genero.NOVEL (mal escrito), el compilador
 * lo detecta. Si usas el String "NOVEL", el error solo aparece en ejecución.
 *
 * Ventajas del enum sobre Strings:
 * - Seguridad de tipos: no puedes asignar un valor inválido
 * - Autocompletado en el IDE
 * - Se puede iterar con Genero.values()
 * - Puede tener atributos y métodos propios (como aquí, 'descripcion')
 */
public enum Genero {

    // Cada constante llama al constructor del enum con su descripción legible
    NOVELA("Novela"),
    CIENCIA("Ciencia y Tecnología"),
    TECNOLOGIA("Tecnología"),
    HISTORIA("Historia"),
    CLASICO("Clásico"),
    BIOLOGIA("Biología"),
    DERECHO("Derecho"),
    ARTE("Arte y Cultura"),
    FILOSOFIA("Filosofía"),
    MATEMATICAS("Matemáticas");

    // OOP: Encapsulación — atributo privado accesible solo a través del getter
    private final String descripcion;

    /**
     * Constructor del enum.
     * En los enums el constructor es siempre privado (implícitamente).
     * Solo se llama una vez por cada constante declarada arriba.
     *
     * @param descripcion texto legible para mostrar en la interfaz de usuario
     */
    Genero(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Getter de la descripción legible del género.
     *
     * @return descripción en español para mostrar al usuario
     */
    public String getDescripcion() {
        return descripcion;
    }
}
