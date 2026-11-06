package repositorios;

import interfaces.IRepository;
import modelos.Libro;
import modelos.Prestamo;
import modelos.Usuario;

import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * OOP: PrestamoRepository — el repositorio más complejo del sistema.
 *
 * COMPOSICIÓN: este repositorio TIENE tres repositorios colaboradores.
 * Los necesita porque el archivo prestamos.txt solo guarda IDs de usuarios y libros.
 * Para reconstruir un objeto Prestamo completo (con objetos Usuario y Libro),
 * necesita buscar esos objetos en sus respectivos archivos.
 *
 * Esto ilustra un problema clásico de persistencia en archivos planos:
 * las relaciones entre entidades se guardan como IDs y se resuelven al leer.
 *
 * En bases de datos relacionales esto se haría con JOIN entre tablas.
 * Aquí se hace manualmente: leer el ID del usuario, buscar en el archivo
 * de estudiantes o profesores según el tipo, y reconstruir el objeto.
 *
 * HERENCIA: extiende BaseRepository.
 * INTERFAZ: implementa IRepository<Prestamo>.
 */
public class PrestamoRepository extends BaseRepository implements IRepository<Prestamo> {

    // OOP: COMPOSICIÓN — este repositorio TIENE otros repositorios como colaboradores
    private EstudianteRepository estudianteRepository;
    private ProfesorRepository profesorRepository;
    private LibroRepository libroRepository;

    /**
     * Constructor — recibe los repositorios colaboradores por parámetro.
     *
     * Este patrón se llama "inyección de dependencias": en lugar de crear
     * los repositorios dentro del constructor (acoplamiento fuerte), se reciben
     * desde afuera (acoplamiento débil). Facilita reutilizar las mismas instancias
     * en toda la aplicación.
     *
     * @param estudianteRepository repositorio para buscar estudiantes por ID
     * @param profesorRepository   repositorio para buscar profesores por ID
     * @param libroRepository      repositorio para buscar libros por ID
     */
    public PrestamoRepository(EstudianteRepository estudianteRepository,
                               ProfesorRepository profesorRepository,
                               LibroRepository libroRepository) {
        super("prestamos.txt", "|");
        this.estudianteRepository = estudianteRepository;
        this.profesorRepository = profesorRepository;
        this.libroRepository = libroRepository;
    }

    /**
     * Lee todos los préstamos desde prestamos.txt y reconstruye los objetos completos.
     *
     * Formato de cada línea: id|idUsuario|tipoUsuario|idLibro|fechaInicio|fechaFin|estado
     *
     * Al leer cada línea:
     * 1. Se leen los IDs del usuario y del libro
     * 2. Se determina el tipo de usuario (Estudiante o Profesor)
     * 3. Se busca el objeto completo en el repositorio correspondiente
     * 4. Se construye el objeto Prestamo con los objetos reales
     *
     * OOP: POLIMORFISMO — la variable 'usuario' es de tipo Usuario (abstract),
     * pero en realidad apunta a un Estudiante o un Profesor según el tipo leído.
     *
     * @return lista de préstamos con objetos Usuario y Libro completos
     */
    @Override
    public ArrayList<Prestamo> getDataList() {
        ArrayList<Prestamo> prestamos = null;
        ArrayList<String> lines = this.fileManage.getDataOfFile();

        if (lines != null) {
            prestamos = new ArrayList<>();
            int maxId = 0;

            for (String line : lines) {
                StringTokenizer tokens = new StringTokenizer(line, this.delimiter);
                int id = Integer.parseInt(tokens.nextToken());
                int idUsuario = Integer.parseInt(tokens.nextToken());
                String tipoUsuario = tokens.nextToken();
                int idLibro = Integer.parseInt(tokens.nextToken());
                String fechaInicio = tokens.nextToken();
                String fechaFin = tokens.nextToken();
                String estado = tokens.nextToken();

                // OOP: POLIMORFISMO — se decide qué tipo de usuario buscar
                // según el valor guardado en el archivo. La variable 'usuario'
                // es de tipo Usuario (polimorfismo por herencia).
                Usuario usuario;
                if ("modelos.Estudiante".equals(tipoUsuario)) {
                    usuario = estudianteRepository.buscarPorId(idUsuario);
                } else {
                    usuario = profesorRepository.buscarPorId(idUsuario);
                }

                // OOP: COMPOSICIÓN — se reconstruye el objeto Libro completo
                Libro libro = libroRepository.buscarPorId(idLibro);

                // Solo se agrega el préstamo si se encontraron el usuario y el libro
                if (usuario != null && libro != null) {
                    Prestamo prestamo = new Prestamo(id, usuario, libro, fechaInicio, fechaFin, estado);
                    prestamos.add(prestamo);
                    if (id > maxId) maxId = id;
                }
            }
            // Sincroniza el contador estático de Prestamo con el último ID leído
            Prestamo.inicializarContador(maxId);
        }
        return prestamos;
    }

    /**
     * Escribe un nuevo préstamo al final del archivo prestamos.txt.
     *
     * @param prestamo objeto Prestamo a persistir
     */
    @Override
    public void insertData(Prestamo prestamo) {
        this.fileManage.writeFile(this.getDataLine(prestamo));
    }

    /**
     * Reemplaza los datos de un préstamo existente en el archivo.
     *
     * @param oldPrestamo préstamo con los datos actuales
     * @param newPrestamo préstamo con los datos actualizados
     */
    @Override
    public void updateData(Prestamo oldPrestamo, Prestamo newPrestamo) {
        this.fileManage.updateFile(
                this.getDataLine(oldPrestamo),
                this.getDataLine(newPrestamo)
        );
    }

    /**
     * Elimina un préstamo del archivo prestamos.txt.
     *
     * @param prestamo préstamo a eliminar
     */
    @Override
    public void deleteData(Prestamo prestamo) {
        this.fileManage.deleteFile(this.getDataLine(prestamo));
    }

    /**
     * Convierte un objeto Prestamo a la línea de texto del archivo.
     *
     * Delega en prestamo.aLineaArchivo() que serializa los IDs de las
     * referencias cruzadas (usuario y libro).
     *
     * @param prestamo objeto Prestamo a serializar
     * @return cadena con formato: id|idUsuario|tipoUsuario|idLibro|fechaInicio|fechaFin|estado
     */
    @Override
    public String getDataLine(Prestamo prestamo) {
        return prestamo.aLineaArchivo();
    }

    /**
     * Busca un préstamo por su ID único.
     *
     * @param id identificador del préstamo
     * @return el préstamo con ese ID, o null si no existe
     */
    public Prestamo buscarPorId(int id) {
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return null;
        for (Prestamo p : todos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    /**
     * Retorna todos los préstamos activos o devueltos de un usuario específico.
     *
     * @param idUsuario ID del usuario cuyo historial se quiere consultar
     * @return lista de préstamos del usuario
     */
    public ArrayList<Prestamo> buscarPorUsuario(int idUsuario) {
        ArrayList<Prestamo> resultado = new ArrayList<>();
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return resultado;
        for (Prestamo p : todos) {
            if (p.getUsuario().getId() == idUsuario) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Retorna el historial de préstamos de un libro específico.
     *
     * @param idLibro ID del libro cuyo historial se quiere consultar
     * @return lista de préstamos del libro
     */
    public ArrayList<Prestamo> buscarPorLibro(int idLibro) {
        ArrayList<Prestamo> resultado = new ArrayList<>();
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return resultado;
        for (Prestamo p : todos) {
            if (p.getLibro().getId() == idLibro) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Calcula el próximo ID disponible basándose en el ID más alto en el archivo.
     *
     * @return el siguiente ID a usar para un préstamo nuevo
     */
    public int generarSiguienteId() {
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null || todos.isEmpty()) return 1;
        int maxId = 0;
        for (Prestamo p : todos) {
            if (p.getId() > maxId) maxId = p.getId();
        }
        return maxId + 1;
    }
}
