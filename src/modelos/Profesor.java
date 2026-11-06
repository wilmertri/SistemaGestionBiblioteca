package modelos;

import interfaces.IImprimible;

/**
 * OOP: Clase Profesor — hereda de Usuario e implementa IImprimible.
 *
 * HERENCIA (IS-A): Profesor ES UN Usuario.
 * Comparte con Estudiante los atributos base: id, nombre, telefono, email.
 * Agrega sus propios atributos: departamento, especialidad.
 *
 * POLIMORFISMO: Aunque Estudiante y Profesor son distintos, ambos pueden
 * tratarse como Usuario. El código que recibe un Usuario puede trabajar con
 * cualquiera de los dos tipos sin saber cuál es:
 *
 *   Usuario u = new Profesor(...);
 *   u.getMaxLibros();         → retorna 5 (del Profesor)
 *   u.getDiasMaximoPrestamo() → retorna 15 (del Profesor)
 *
 * Esto permite que PrestamoServicio valide las reglas sin importar el tipo de usuario.
 */
public class Profesor extends Usuario implements IImprimible {

    // Atributos específicos del Profesor
    private String departamento;
    private String especialidad;

    // ─── Constructores ────────────────────────────────────────────────────────

    /**
     * OOP: Constructor completo.
     *
     * @param id             identificador único del profesor
     * @param nombreCompleto nombre completo del profesor
     * @param telefono       teléfono de contacto
     * @param email          correo electrónico institucional
     * @param departamento   departamento académico al que pertenece
     * @param especialidad   área de especialización del profesor
     */
    public Profesor(int id, String nombreCompleto, String telefono,
                    String email, String departamento, String especialidad) {
        super(id, nombreCompleto, telefono, email);
        this.departamento = departamento;
        this.especialidad = especialidad;
        // Regla de negocio: un profesor puede tener hasta 5 libros prestados
        this.maxLibros = 5;
        // Regla de negocio: el plazo máximo de préstamo para un profesor es 15 días
        this.diasMaximoPrestamo = 15;
    }

    /**
     * OOP: Sobrecarga de constructores.
     *
     * Constructor alternativo para cuando no se conoce la especialidad del profesor.
     * Asigna "No especificada" por defecto.
     *
     * @param id           identificador único del profesor
     * @param nombre       nombre completo del profesor
     * @param telefono     teléfono de contacto
     * @param email        correo electrónico institucional
     * @param departamento departamento académico
     */
    public Profesor(int id, String nombre, String telefono, String email, String departamento) {
        this(id, nombre, telefono, email, departamento, "No especificada");
    }

    // ─── Sobreescritura de métodos abstractos de Usuario ─────────────────────

    /**
     * OOP: Sobreescritura de método abstracto — POLIMORFISMO.
     * El mismo método retorna valores distintos según el tipo real del objeto.
     *
     * @return 5 (límite de libros para profesores)
     */
    @Override
    public int getMaxLibros() {
        return maxLibros;
    }

    /**
     * @return 15 (días máximos de préstamo para profesores)
     */
    @Override
    public int getDiasMaximoPrestamo() {
        return diasMaximoPrestamo;
    }

    /**
     * @return "modelos.Profesor"
     */
    @Override
    public String getTipoUsuario() {
        return "modelos.Profesor";
    }

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() sobreescrito — incluye los atributos específicos del Profesor.
     *
     * @return representación completa del profesor como cadena de texto
     */
    @Override
    public String toString() {
        return "[" + id + "] " + nombre +
               " | " + email +
               " | Depto: " + departamento +
               " | Especialidad: " + especialidad +
               " | Max libros: " + maxLibros;
    }

    /**
     * OOP: equals() — dos profesores son iguales si tienen el mismo ID.
     *
     * @param obj objeto a comparar
     * @return true si ambos profesores tienen el mismo id
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    // ─── Implementación de IImprimible ────────────────────────────────────────

    /**
     * OOP: Implementación de IImprimible.imprimir().
     */
    @Override
    public void imprimir() {
        System.out.println(this.toString());
    }

    /**
     * OOP: Implementación de IImprimible.aLinea().
     * Formato compatible con profesores.txt: id|nombre|telefono|email|departamento|especialidad
     *
     * @return línea con formato del archivo de texto
     */
    @Override
    public String aLinea() {
        return id + "|" + nombre + "|" + telefono + "|" + email + "|" + departamento + "|" + especialidad;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String getDepartamento() {
        return this.departamento;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
