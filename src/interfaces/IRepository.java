package interfaces;

import java.util.ArrayList;

/**
 * OOP: Interfaz genérica — contrato CRUD para todos los repositorios del sistema.
 *
 * INTERFAZ: define QUÉ operaciones debe tener cualquier repositorio, sin definir CÓMO.
 * Cada repositorio concreto implementa esta interfaz a su manera.
 *
 * CRUD = Create, Read, Update, Delete — las cuatro operaciones básicas de persistencia.
 *
 * GENERICIDAD: el parámetro de tipo {@code <T>} permite reutilizar la interfaz
 * para cualquier entidad del dominio:
 *   IRepository<Estudiante>  → para EstudianteRepository
 *   IRepository<Profesor>    → para ProfesorRepository
 *   IRepository<Libro>       → para LibroRepository
 *   IRepository<Prestamo>    → para PrestamoRepository
 *
 * Ventajas de definir este contrato:
 * 1. Garantiza que TODOS los repositorios tienen las mismas operaciones básicas
 * 2. Permite escribir código genérico que funcione con cualquier repositorio
 * 3. Facilita cambiar la implementación (de archivo a base de datos) sin cambiar el resto
 *
 * @param <T> tipo de entidad que el repositorio maneja
 */
public interface IRepository<T> {

    /**
     * READ — retorna todos los registros del almacenamiento.
     *
     * @return lista con todos los objetos del tipo T, o null si no hay datos
     */
    ArrayList<T> getDataList();

    /**
     * CREATE — persiste un nuevo objeto en el almacenamiento.
     *
     * @param entity objeto a persistir
     */
    void insertData(T entity);

    /**
     * UPDATE — reemplaza un objeto existente con datos nuevos.
     *
     * @param oldEntity objeto con los datos actuales (se usa para localizarlo)
     * @param newEntity objeto con los datos nuevos que lo reemplazarán
     */
    void updateData(T oldEntity, T newEntity);

    /**
     * DELETE — elimina un objeto del almacenamiento.
     *
     * @param entity objeto a eliminar
     */
    void deleteData(T entity);

    /**
     * SERIALIZACIÓN — convierte un objeto a la cadena de texto que se guarda en el archivo.
     *
     * Cada repositorio define el formato según los campos de su entidad.
     * Ejemplo para Estudiante: "1|Pablo Picapiedra|3225634789|pablo@mail.com|Informatica|3"
     *
     * @param entity objeto a convertir en línea de texto
     * @return cadena con los campos del objeto separados por el delimitador
     */
    String getDataLine(T entity);
}
