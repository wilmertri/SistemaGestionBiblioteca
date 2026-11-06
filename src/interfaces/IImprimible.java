package interfaces;

/**
 * OOP: Interfaz de impresión — contrato que cualquier entidad puede implementar
 * si desea mostrar su información por consola de forma estandarizada.
 *
 * Separar la responsabilidad de "cómo me muestro" del modelo de datos es un
 * principio de diseño llamado Separación de Responsabilidades (SRP).
 *
 * Una clase puede implementar MÚLTIPLES interfaces en Java (a diferencia de la
 * herencia, que es simple). Por ejemplo, Libro puede implementar tanto IImprimible
 * como IRepository<Libro> al mismo tiempo.
 *
 * Esto es diferente a una clase abstracta:
 * - Interfaz: solo define el contrato (qué métodos debe tener), sin implementación
 * - Clase abstracta: puede tener implementaciones parciales y atributos
 */
public interface IImprimible {

    /**
     * Imprime la información del objeto directamente en la consola.
     * Cada clase que implemente esta interfaz decide cómo formatearse.
     */
    void imprimir();

    /**
     * Retorna una representación del objeto como una línea de texto formateada,
     * útil para mostrar en tablas o listados en consola.
     *
     * @return línea de texto formateada con los datos del objeto
     */
    String aLinea();
}
