package interfaces;

import java.util.ArrayList;

/**
 * OOP: Interfaz genérica para la capa de Servicios.
 *
 * Define el contrato mínimo que todo servicio debe cumplir, independientemente
 * del tipo de entidad que maneje. El parámetro de tipo {@code <T>} permite
 * reutilizar esta interfaz para Estudiante, Profesor, Libro o cualquier entidad.
 *
 * Diferencia con IRepository:
 * - IRepository<T>: maneja la PERSISTENCIA (leer/escribir datos en archivo o memoria)
 * - IServicio<T>:   maneja la LÓGICA DE NEGOCIO (búsquedas, validaciones, operaciones)
 *
 * Una clase puede implementar múltiples interfaces. Los servicios implementan IServicio.
 *
 * OOP — Genericidad: el tipo T se define al implementar la interfaz.
 * Ejemplo: EstudianteServicio implements IServicio<Estudiante>
 *
 * @param <T> tipo de entidad que maneja el servicio
 */
public interface IServicio<T> {

    /**
     * Retorna todos los registros del servicio según el modo activo
     * (ArrayList en memoria o archivo de texto).
     *
     * @return lista con todas las entidades disponibles
     */
    ArrayList<T> getDataList();

    /**
     * Busca entidades cuyo nombre contenga el texto indicado.
     *
     * @param nombre texto a buscar en el nombre de la entidad
     * @return lista de entidades que coinciden con el criterio
     */
    ArrayList<T> buscarPorNombre(String nombre);

    /**
     * Busca una entidad por su identificador único.
     *
     * @param id identificador único de la entidad
     * @return la entidad encontrada, o null si no existe
     */
    T buscarPorId(int id);

    /**
     * Verifica si existe una entidad con el ID dado.
     *
     * @param id identificador único a verificar
     * @return true si la entidad existe, false en caso contrario
     */
    boolean existeEntidad(int id);

    /**
     * Imprime en consola la lista completa de entidades del servicio.
     * Delega la impresión a cada entidad a través de IImprimible o toString().
     */
    void mostrarTodos();
}
