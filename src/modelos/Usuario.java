package modelos;

/**
 * OOP: Clase Abstracta — base de la jerarquía de usuarios del sistema.
 *
 * Una clase abstracta NO puede instanciarse directamente. No puedes escribir:
 *   new Usuario(...)  → ERROR de compilación
 *
 * Su propósito es definir una estructura común para todas sus subclases
 * (Estudiante, Profesor) y forzar que cada una implemente los métodos abstractos.
 *
 * OOP — Herencia: Estudiante y Profesor heredan de Usuario.
 *   - Comparten los atributos: id, nombre, telefono, email
 *   - Cada uno implementa a su manera: getMaxLibros(), getDiasMaximoPrestamo(), getTipoUsuario()
 *
 * OOP — Abstracción: los métodos abstractos definen QUÉ debe hacer cada subclase,
 * sin definir CÓMO lo hace. Cada subclase decide la implementación.
 */
public abstract class Usuario {

    // OOP: Encapsulación con modificador 'protected' — accesibles desde esta clase
    // y sus subclases, pero no desde fuera de la jerarquía
    protected int id;
    protected String nombre;
    protected String telefono;
    protected String email;
    protected int maxLibros;
    protected int diasMaximoPrestamo;

    /**
     * Constructor de la clase abstracta. Solo puede ser llamado desde las subclases
     * usando super(id, nombre, telefono, email).
     *
     * @param id       identificador único del usuario
     * @param nombre   nombre completo del usuario
     * @param telefono número de teléfono de contacto
     * @param email    correo electrónico del usuario
     */
    public Usuario(int id, String nombre, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // ─── Métodos abstractos ───────────────────────────────────────────────────

    /**
     * OOP: Método abstracto — obliga a cada subclase a definir cuántos libros
     * puede tener prestados simultáneamente.
     *
     * Estudiante → 3 libros
     * Profesor   → 5 libros
     *
     * @return número máximo de libros que puede tener prestados este tipo de usuario
     */
    public abstract int getMaxLibros();

    /**
     * OOP: Método abstracto — obliga a cada subclase a definir el plazo máximo
     * de préstamo en días.
     *
     * Estudiante → 7 días
     * Profesor   → 15 días
     *
     * @return número máximo de días para un préstamo de este tipo de usuario
     */
    public abstract int getDiasMaximoPrestamo();

    /**
     * OOP: Método abstracto — retorna un identificador del tipo de usuario.
     * Útil para serializar y deserializar préstamos en el archivo prestamos.txt.
     *
     * @return nombre completo de la clase (ej: "modelos.Estudiante")
     */
    public abstract String getTipoUsuario();

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() sobreescrito — representación textual del usuario.
     *
     * Al ser una clase abstracta, toString() se define aquí para que todas las
     * subclases hereden esta implementación. Pueden sobreescribirla si necesitan
     * mostrar sus atributos específicos.
     *
     * @return cadena con los datos principales del usuario
     */
    @Override
    public String toString() {
        return "[" + id + "] " + nombre +
               " | " + email +
               " | Tipo: " + getTipoUsuario() +
               " | Max libros: " + getMaxLibros() +
               " | Días préstamo: " + getDiasMaximoPrestamo();
    }

    /**
     * OOP: equals() sobreescrito — dos usuarios son iguales si tienen el mismo ID.
     *
     * Esto permite comparar usuarios por identidad de negocio, no por referencia.
     *
     * @param obj objeto a comparar
     * @return true si ambos usuarios tienen el mismo id
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Usuario)) return false;
        Usuario otro = (Usuario) obj;
        return this.id == otro.id;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getEmail() {
        return this.email;
    }

    // ─── Setters ─────────────────────────────────────────────────────────────
    // Necesarios para la operación de actualización (updateData en el repositorio)

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
