package servicios;

import interfaces.IServicio;
import modelos.Libro;
import modelos.Prestamo;
import modelos.Usuario;
import repositorios.EstudianteRepository;
import repositorios.LibroRepository;
import repositorios.PrestamoRepository;
import repositorios.ProfesorRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * OOP: PrestamoServicio — el servicio más rico en lógica de negocio.
 *
 * RESPONSABILIDADES:
 * - Validar que un préstamo cumple todas las reglas antes de crearlo
 * - Calcular fechas de devolución según el tipo de usuario
 * - Coordinar con LibroServicio al prestar y devolver
 * - Gestionar la persistencia de préstamos en prestamos.txt
 *
 * OOP: COMPOSICIÓN — PrestamoServicio TIENE un PrestamoRepository,
 * y el repositorio TIENE los repositorios colaboradores (EstudianteRepository,
 * ProfesorRepository, LibroRepository). Composición en cascada.
 *
 * OOP: POLIMORFISMO — los métodos reciben Usuario (abstract) y funcionan
 * igualmente para Estudiante y Profesor. Las reglas diferentes
 * (maxLibros, diasMaximoPrestamo) se acceden polimórficamente.
 */
public class PrestamoServicio implements IServicio<Prestamo> {

    // OOP: COMPOSICIÓN — el servicio TIENE UN repositorio
    private PrestamoRepository repositorio;

    // Referencia al servicio de libros para coordinar disponibilidad
    private LibroServicio libroServicio;

    /**
     * Constructor — crea el servicio con todos sus colaboradores.
     *
     * El PrestamoRepository necesita los otros repositorios para reconstruir
     * objetos completos al leer el archivo. Se inyectan aquí.
     */
    public PrestamoServicio() {
        EstudianteRepository estRepo = new EstudianteRepository();
        ProfesorRepository profRepo = new ProfesorRepository();
        LibroRepository libroRepo = new LibroRepository();
        this.repositorio = new PrestamoRepository(estRepo, profRepo, libroRepo);
        this.libroServicio = new LibroServicio();
    }

    // ─── Implementación de IServicio ──────────────────────────────────────────

    /**
     * Retorna todos los préstamos registrados en prestamos.txt.
     *
     * @return lista de todos los préstamos con objetos Usuario y Libro completos
     */
    @Override
    public ArrayList<Prestamo> getDataList() {
        return repositorio.getDataList();
    }

    /**
     * Busca préstamos cuyo usuario tenga el nombre indicado.
     *
     * @param nombre nombre a buscar
     * @return lista de préstamos donde el usuario contiene ese nombre
     */
    @Override
    public ArrayList<Prestamo> buscarPorNombre(String nombre) {
        ArrayList<Prestamo> resultado = new ArrayList<>();
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return resultado;
        for (Prestamo p : todos) {
            if (p.getUsuario().getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Busca un préstamo por su ID único.
     *
     * @param id identificador del préstamo
     * @return el préstamo con ese ID, o null si no existe
     */
    @Override
    public Prestamo buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    /**
     * Verifica si existe un préstamo con el ID dado.
     *
     * @param id identificador a verificar
     * @return true si el préstamo existe
     */
    @Override
    public boolean existeEntidad(int id) {
        return buscarPorId(id) != null;
    }

    /**
     * Imprime en consola todos los préstamos activos.
     *
     * OOP: POLIMORFISMO — cada Prestamo llama a su toString() que accede
     * a los datos de Usuario y Libro a través de composición.
     */
    @Override
    public void mostrarTodos() {
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null || todos.isEmpty()) {
            System.out.println("No hay préstamos registrados.");
            return;
        }
        System.out.println("[MODO ARCHIVO - prestamos.txt]");
        System.out.println("─".repeat(70));
        for (Prestamo p : todos) {
            System.out.println(p.toString());
        }
        System.out.println("─".repeat(70));
        System.out.println("Total: " + todos.size() + " préstamo(s)");
    }

    // ─── Lógica de negocio — validación ──────────────────────────────────────

    /**
     * Valida que un préstamo cumple todas las reglas de negocio antes de crearlo.
     *
     * OOP: POLIMORFISMO — recibe un Usuario (abstract). Llama a getMaxLibros()
     * que retorna 3 para Estudiante y 5 para Profesor sin necesitar saber el tipo real.
     *
     * Reglas validadas:
     * 1. El libro debe tener ejemplares disponibles
     * 2. El usuario no puede superar su límite de libros activos
     * 3. El usuario no puede tener el mismo libro prestado dos veces
     *
     * @param usuario usuario que solicita el préstamo (Estudiante o Profesor)
     * @param libro   libro que se quiere prestar
     * @return null si el préstamo es válido, o mensaje de error si no lo es
     */
    public String validarNuevoPrestamo(Usuario usuario, Libro libro) {
        // Regla 1: disponibilidad del libro
        if (!libro.estaDisponible()) {
            return "No hay ejemplares disponibles del libro '" + libro.getTitulo() + "'.";
        }

        // Regla 2: límite de libros del usuario
        // OOP: POLIMORFISMO — getMaxLibros() retorna diferente valor según el tipo de usuario
        int prestamosActivos = contarPrestamosActivosPorUsuario(usuario.getId());
        if (prestamosActivos >= usuario.getMaxLibros()) {
            return "El usuario '" + usuario.getNombre() + "' ha alcanzado su límite de " +
                   usuario.getMaxLibros() + " libro(s) prestado(s) simultáneamente.";
        }

        // Regla 3: no puede tener el mismo libro dos veces
        if (tieneLibroPrestado(usuario.getId(), libro.getId())) {
            return "El usuario '" + usuario.getNombre() + "' ya tiene prestado el libro '" +
                   libro.getTitulo() + "'.";
        }

        return null; // null indica que el préstamo es válido
    }

    /**
     * Cuenta cuántos préstamos activos tiene un usuario.
     *
     * @param idUsuario ID del usuario a consultar
     * @return número de préstamos con estado "ACTIVO" para ese usuario
     */
    public int contarPrestamosActivosPorUsuario(int idUsuario) {
        int contador = 0;
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return 0;
        for (Prestamo p : todos) {
            if (p.getUsuario().getId() == idUsuario && "ACTIVO".equals(p.getEstado())) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Verifica si un usuario ya tiene prestado un libro específico.
     *
     * @param idUsuario ID del usuario
     * @param idLibro   ID del libro
     * @return true si el usuario tiene ese libro con estado "ACTIVO"
     */
    public boolean tieneLibroPrestado(int idUsuario, int idLibro) {
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return false;
        for (Prestamo p : todos) {
            if (p.getUsuario().getId() == idUsuario &&
                p.getLibro().getId() == idLibro &&
                "ACTIVO".equals(p.getEstado())) {
                return true;
            }
        }
        return false;
    }

    // ─── Lógica de negocio — creación y devolución ───────────────────────────

    /**
     * Calcula la fecha de devolución sumando los días permitidos al usuario.
     *
     * OOP: POLIMORFISMO — getDiasMaximoPrestamo() retorna 7 para Estudiante
     * y 15 para Profesor. El mismo código funciona para ambos tipos.
     *
     * @param usuario     usuario que toma el préstamo
     * @param fechaInicio fecha de inicio en formato "yyyy-MM-dd"
     * @return fecha de devolución en formato "yyyy-MM-dd"
     */
    public String calcularFechaDevolucion(Usuario usuario, String fechaInicio) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate inicio = LocalDate.parse(fechaInicio, formato);
        // OOP: POLIMORFISMO — getDiasMaximoPrestamo() varía según el tipo de usuario
        LocalDate fin = inicio.plusDays(usuario.getDiasMaximoPrestamo());
        return fin.format(formato);
    }

    /**
     * Crea y persiste un nuevo préstamo después de validarlo.
     *
     * Coordina tres operaciones:
     * 1. Valida el préstamo (reglas de negocio)
     * 2. Reduce un ejemplar del libro en el archivo
     * 3. Guarda el préstamo en prestamos.txt
     *
     * @param usuario usuario que solicita el préstamo
     * @param libro   libro que se quiere prestar
     * @return el préstamo creado, o null si la validación falló
     */
    public Prestamo crearPrestamo(Usuario usuario, Libro libro) {
        // Valida antes de crear
        String error = validarNuevoPrestamo(usuario, libro);
        if (error != null) {
            System.out.println("Error: " + error);
            return null;
        }

        String fechaInicio = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String fechaFin = calcularFechaDevolucion(usuario, fechaInicio);
        int nuevoId = repositorio.generarSiguienteId();

        Prestamo nuevoPrestamo = new Prestamo(nuevoId, usuario, libro, fechaInicio, fechaFin, "ACTIVO");

        // Reduce un ejemplar del libro y actualiza el archivo
        libroServicio.registrarSalida(libro.getId());

        // Persiste el préstamo en prestamos.txt
        repositorio.insertData(nuevoPrestamo);

        return nuevoPrestamo;
    }

    /**
     * Registra la devolución de un libro.
     *
     * OOP: COMPOSICIÓN entre servicios — PrestamoServicio coordina con
     * LibroServicio para restaurar la disponibilidad del libro.
     *
     * @param idPrestamo ID del préstamo a cerrar
     * @return true si la devolución fue exitosa, false si el préstamo no existe o no está activo
     */
    public boolean devolverLibro(int idPrestamo) {
        Prestamo prestamo = buscarPorId(idPrestamo);
        if (prestamo == null) {
            System.out.println("No existe un préstamo con ID " + idPrestamo);
            return false;
        }
        if (!"ACTIVO".equals(prestamo.getEstado())) {
            System.out.println("El préstamo #" + idPrestamo + " ya fue cerrado (estado: " + prestamo.getEstado() + ")");
            return false;
        }

        // Guarda el estado anterior para reemplazarlo en el archivo
        Prestamo prestamoAnterior = new Prestamo(
                prestamo.getId(), prestamo.getUsuario(), prestamo.getLibro(),
                prestamo.getFechaInicio(), prestamo.getFechaFin(), prestamo.getEstado()
        );

        // Cambia el estado a DEVUELTO
        prestamo.setEstado("DEVUELTO");
        repositorio.updateData(prestamoAnterior, prestamo);

        // Restaura un ejemplar del libro
        libroServicio.registrarEntrada(prestamo.getLibro().getId());

        return true;
    }

    // ─── Consultas adicionales ────────────────────────────────────────────────

    /**
     * Retorna todos los préstamos de un usuario específico (activos y devueltos).
     *
     * @param idUsuario ID del usuario
     * @return historial completo de préstamos del usuario
     */
    public ArrayList<Prestamo> buscarPorUsuario(int idUsuario) {
        return repositorio.buscarPorUsuario(idUsuario);
    }

    /**
     * Retorna el historial de préstamos de un libro específico.
     *
     * @param idLibro ID del libro
     * @return lista de todos los préstamos del libro
     */
    public ArrayList<Prestamo> buscarPorLibro(int idLibro) {
        return repositorio.buscarPorLibro(idLibro);
    }

    /**
     * Retorna solo los préstamos que tienen estado "ACTIVO".
     *
     * @return lista de préstamos activos
     */
    public ArrayList<Prestamo> getPrestamosActivos() {
        ArrayList<Prestamo> activos = new ArrayList<>();
        ArrayList<Prestamo> todos = getDataList();
        if (todos == null) return activos;
        for (Prestamo p : todos) {
            if ("ACTIVO".equals(p.getEstado())) activos.add(p);
        }
        return activos;
    }
}
