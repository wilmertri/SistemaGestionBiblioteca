package modelos;

/**
 * OOP: Clase Autor — demuestra COMPOSICIÓN y MÉTODOS ESTÁTICOS.
 *
 * COMPOSICIÓN: Autor no hereda de ninguna clase de dominio. En cambio, es
 * "contenido dentro" de la clase Libro. Esta relación se llama HAS-A (tiene-un):
 *   Libro HAS-A Autor → un Libro TIENE UN Autor
 *
 * Composición vs Herencia:
 * - Herencia (IS-A): Estudiante ES UN Usuario
 * - Composición (HAS-A): Libro TIENE UN Autor
 *
 * Cuándo usar composición: cuando la relación entre clases es de "parte de" o
 * "contiene a", no de "es un tipo de".
 */
public class Autor {

    // OOP: Encapsulación — atributos privados, solo accesibles via getters
    private String nombre;
    private String nacionalidad;

    /**
     * Constructor completo de Autor.
     *
     * @param nombre       nombre completo del autor
     * @param nacionalidad país de origen del autor
     */
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    // ─── Métodos estáticos ────────────────────────────────────────────────────

    /**
     * OOP: Método estático — pertenece a la CLASE, no a una instancia específica.
     *
     * Se llama directamente sobre la clase: Autor.desconocido()
     * No se necesita crear un objeto Autor para llamarlo.
     *
     * Cuándo usar métodos estáticos:
     * - Cuando el método no depende del estado de ningún objeto (no usa 'this')
     * - Para métodos de fábrica (factory methods) que crean objetos de forma conveniente
     * - Para utilidades que son independientes del estado del objeto
     *
     * @return un Autor con datos genéricos para cuando no se conoce el autor
     */
    public static Autor desconocido() {
        return new Autor("Autor Desconocido", "Desconocida");
    }

    // ─── Sobreescritura de Object ─────────────────────────────────────────────

    /**
     * OOP: toString() — sobreescritura del método heredado de java.lang.Object.
     *
     * TODOS los objetos en Java heredan de Object, que tiene un toString() por defecto
     * que retorna algo como "modelos.Autor@1b6d3586" (tipo + dirección en memoria).
     *
     * Al sobreescribir toString(), controlamos cómo se representa el objeto como texto.
     * Esto es útil para imprimir objetos directamente con System.out.println(autor).
     *
     * @return representación textual legible del autor
     */
    @Override
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }

    /**
     * OOP: equals() — sobreescritura del método heredado de java.lang.Object.
     *
     * Por defecto, equals() en Java compara REFERENCIAS (si dos variables apuntan
     * al mismo objeto en memoria). Al sobreescribirlo, comparamos por CONTENIDO.
     *
     * Dos autores se consideran iguales si tienen el mismo nombre, sin importar
     * si son dos objetos distintos en memoria.
     *
     * Ejemplo:
     *   Autor a1 = new Autor("García Márquez", "Colombiana");
     *   Autor a2 = new Autor("García Márquez", "Colombiana");
     *   a1 == a2          → false (referencias distintas)
     *   a1.equals(a2)     → true  (mismo contenido)
     *
     * @param obj objeto a comparar con este Autor
     * @return true si ambos autores tienen el mismo nombre
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Autor)) return false;
        Autor otro = (Autor) obj;
        return this.nombre.equalsIgnoreCase(otro.nombre);
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }
}
