package modelos;

import interfaces.IImprimible;

/**
 * OOP: Clase Estudiante — hereda de Usuario e implementa IImprimible.
 *
 * HERENCIA (IS-A): Estudiante ES UN Usuario.
 * Hereda los atributos: id, nombre, telefono, email, maxLibros, diasMaximoPrestamo
 * Agrega sus propios atributos: programa, semestre
 *
 * INTERFACES MÚLTIPLES: Estudiante implementa IImprimible además de heredar Usuario.
 * En Java, una clase solo puede heredar de UNA clase (herencia simple),
 * pero puede implementar MÚLTIPLES interfaces. Esto compensa la falta de
 * herencia múltiple.
 *
 * POLIMORFISMO: Un objeto Estudiante puede tratarse como:
 *   - Estudiante    → acceso a todos sus métodos
 *   - Usuario       → acceso solo a los métodos de Usuario (polimorfismo por herencia)
 *   - IImprimible   → acceso solo a imprimir() y aLinea() (polimorfismo por interfaz)
 */
public class Estudiante extends Usuario implements IImprimible {

    // Atributos específicos del Estudiante — no existen en la clase padre Usuario
    private String programa;
    private int semestre;

    // ─── Constructores ────────────────────────────────────────────────────────

    /**
     * OOP: Constructor completo.
     *
     * @param id       identificador único del estudiante
     * @param nombre   nombre completo
     * @param telefono teléfono de contacto
     * @param email    correo electrónico
     * @param programa programa académico (ej: "Ingenieria Informatica")
     * @param semestre semestre actual del estudiante
     */
    public Estudiante(int id, String nombre, String telefono,
                      String email, String programa, int semestre) {
        // OOP: super() llama al constructor de la clase padre (Usuario)
        // Es obligatorio llamarlo primero si la clase padre no tiene constructor sin argumentos
        super(id, nombre, telefono, email);
        this.programa = programa;
        this.semestre = semestre;
        // Regla de negocio: un estudiante puede tener máximo 3 libros prestados a la vez
        this.maxLibros = 3;
        // Regla de negocio: el plazo máximo de préstamo para un estudiante es 7 días
        this.diasMaximoPrestamo = 7;
    }

    /**
     * OOP: Sobrecarga de constructores (Constructor Overloading).
     *
     * Se define un segundo constructor con el MISMO nombre pero DIFERENTE firma
     * (distinto número o tipo de parámetros). Java los distingue automáticamente.
     *
     * Este constructor es útil cuando se crea un estudiante sin conocer su semestre
     * (se asume semestre 1 por defecto).
     *
     * Llama al constructor completo usando this(...) — forma de reusar código
     * entre constructores de la misma clase.
     *
     * @param id       identificador único del estudiante
     * @param nombre   nombre completo
     * @param telefono teléfono de contacto
     * @param email    correo electrónico
     * @param programa programa académico
     */
    public Estudiante(int id, String nombre, String telefono, String email, String programa) {
        // this(...) llama al otro constructor de esta misma clase con semestre = 1
        this(id, nombre, telefono, email, programa, 1);
    }

    // ─── Sobreescritura de métodos abstractos de Usuario ─────────────────────

    /**
     * OOP: Sobreescritura (@Override) de método abstracto.
     * Cada tipo de usuario retorna su propio límite de libros — esto es POLIMORFISMO.
     *
     * @return 3 (límite de libros para estudiantes)
     */
    @Override
    public int getMaxLibros() {
        return maxLibros;
    }

    /**
     * OOP: Sobreescritura del método abstracto de Usuario.
     *
     * @return 7 (días máximos de préstamo para estudiantes)
     */
    @Override
    public int getDiasMaximoPrestamo() {
        return diasMaximoPrestamo;
    }

    /**
     * OOP: Sobreescritura del método abstracto de Usuario.
     * Retorna el nombre completo de la clase para identificar el tipo en archivos.
     *
     * @return "modelos.Estudiante"
     */
    @Override
    public String getTipoUsuario() {
        return "modelos.Estudiante";
    }

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() — sobreescritura del método heredado de Usuario (que a su
     * vez lo sobreescribió de Object). Incluye los atributos específicos del Estudiante.
     *
     * @return representación completa del estudiante como cadena de texto
     */
    @Override
    public String toString() {
        return "[" + id + "] " + nombre +
               " | " + email +
               " | Programa: " + programa +
               " | Semestre: " + semestre +
               " | Max libros: " + maxLibros;
    }

    /**
     * OOP: equals() — dos estudiantes son iguales si tienen el mismo ID.
     * Llama al equals() del padre para reutilizar esa lógica.
     *
     * @param obj objeto a comparar
     * @return true si ambos estudiantes tienen el mismo id
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    // ─── Implementación de IImprimible ────────────────────────────────────────

    /**
     * OOP: Implementación de IImprimible.imprimir().
     * Imprime el estudiante en consola usando su toString().
     */
    @Override
    public void imprimir() {
        System.out.println(this.toString());
    }

    /**
     * OOP: Implementación de IImprimible.aLinea().
     * Retorna una línea formateada con los datos del estudiante, compatible
     * con el formato del archivo estudiantes.txt (delimitado por |).
     *
     * @return línea con formato: id|nombre|telefono|email|programa|semestre
     */
    @Override
    public String aLinea() {
        return id + "|" + nombre + "|" + telefono + "|" + email + "|" + programa + "|" + semestre;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String getPrograma() {
        return this.programa;
    }

    public int getSemestre() {
        return this.semestre;
    }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
