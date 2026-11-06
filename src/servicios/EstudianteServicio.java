package servicios;

import interfaces.IServicio;
import modelos.Estudiante;
import repositorios.EstudianteRepository;

import java.util.ArrayList;

/**
 * OOP: EstudianteServicio — capa de servicios para la entidad Estudiante.
 *
 * RESPONSABILIDADES de la capa de Servicios:
 * - Contiene la lógica de negocio (validaciones, reglas)
 * - Actúa como intermediario entre la UI y el Repositorio
 * - Decide SI y CÓMO persistir los datos
 *
 * ┌──────┐    ┌──────────┐    ┌────────────────────┐    ┌────────────┐
 * │  UI  │ →  │ Servicio │ →  │    Repositorio     │ →  │  Archivo   │
 * └──────┘    └──────────┘    └────────────────────┘    └────────────┘
 *
 * DEMOSTRACIÓN CENTRAL — ArrayList vs Archivo de texto:
 *
 * Este servicio puede operar en DOS MODOS diferentes:
 *
 * MODO ARCHIVO (modoMemoria = false):
 *   - Los datos se leen desde y se escriben en estudiantes.txt
 *   - Los datos PERSISTEN entre ejecuciones del programa
 *   - Más lento (requiere I/O de disco)
 *   - Uso real: sistemas de producción
 *
 * MODO ARRAYLIST (modoMemoria = true):
 *   - Los datos viven solo en RAM (en un ArrayList)
 *   - Los datos DESAPARECEN al cerrar el programa
 *   - Más rápido (solo acceso a memoria RAM)
 *   - Uso real: caché, procesamiento temporal, pruebas
 *
 * OOP: SOBRECARGA DE CONSTRUCTORES — el modo se selecciona al crear el servicio.
 * OOP: INTERFAZ — implementa IServicio<Estudiante>.
 * OOP: COMPOSICIÓN — tiene un EstudianteRepository como atributo.
 */
public class EstudianteServicio implements IServicio<Estudiante> {

    // OOP: COMPOSICIÓN — el servicio TIENE UN repositorio para acceso a datos en archivo
    private EstudianteRepository repositorio;

    // Bandera que determina el modo de almacenamiento
    private boolean modoMemoria;

    // La lista en memoria — solo se usa cuando modoMemoria = true
    private ArrayList<Estudiante> listaMemoria;

    // ─── Constructores (Sobrecarga) ───────────────────────────────────────────

    /**
     * OOP: Constructor 1 — MODO ARCHIVO (por defecto).
     *
     * Al usar este constructor, todos los datos se leen y escriben en estudiantes.txt.
     * Los cambios persisten entre ejecuciones.
     *
     * Ejemplo de uso:
     *   EstudianteServicio servicio = new EstudianteServicio();
     */
    public EstudianteServicio() {
        this.repositorio = new EstudianteRepository();
        this.modoMemoria = false;
        this.listaMemoria = null;
    }

    /**
     * OOP: Constructor 2 — MODO ARRAYLIST (en memoria).
     *
     * Al usar este constructor, los datos viven solo en el ArrayList en RAM.
     * Ningún cambio se escribe en ningún archivo. Al terminar el programa, todo se pierde.
     *
     * Este constructor es la demostración clave de la diferencia entre
     * almacenamiento dinámico (ArrayList) y permanente (archivo de texto).
     *
     * @param datosIniciales lista de estudiantes con la que iniciar el ArrayList en memoria
     *
     * Ejemplo de uso:
     *   ArrayList<Estudiante> lista = new ArrayList<>();
     *   lista.add(new Estudiante(1, "Demo", "300", "demo@test.com", "POO", 1));
     *   EstudianteServicio servicio = new EstudianteServicio(lista);
     */
    public EstudianteServicio(ArrayList<Estudiante> datosIniciales) {
        this.repositorio = null;
        this.modoMemoria = true;
        // Se hace una copia para no modificar la lista original que se pasó
        this.listaMemoria = new ArrayList<>(datosIniciales);
    }

    // ─── Implementación de IServicio ──────────────────────────────────────────

    /**
     * Retorna todos los estudiantes según el modo activo.
     *
     * OOP: POLIMORFISMO DE COMPORTAMIENTO — el mismo método se comporta diferente
     * según el modo en que fue inicializado el servicio.
     *
     * MODO ARCHIVO   → lee estudiantes.txt desde disco cada vez que se llama
     * MODO ARRAYLIST → retorna el ArrayList que vive en RAM (mucho más rápido)
     *
     * @return lista de todos los estudiantes disponibles en el modo actual
     */
    @Override
    public ArrayList<Estudiante> getDataList() {
        if (modoMemoria) {
            // Retorna una copia para que el caller no modifique la lista interna
            return new ArrayList<>(listaMemoria);
        } else {
            return repositorio.getDataList();
        }
    }

    /**
     * Busca estudiantes cuyo nombre contenga el texto indicado.
     *
     * @param nombre texto a buscar en el nombre del estudiante
     * @return lista de estudiantes que contienen el texto en su nombre
     */
    @Override
    public ArrayList<Estudiante> buscarPorNombre(String nombre) {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        ArrayList<Estudiante> todos = getDataList();
        if (todos == null) return resultado;
        for (Estudiante e : todos) {
            if (e.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    /**
     * OOP: SOBRECARGA DE MÉTODOS — misma operación con parámetro adicional.
     *
     * Este método permite elegir entre búsqueda exacta o parcial.
     * Mismo nombre, diferente firma → sobrecarga.
     *
     * @param nombre  texto a buscar
     * @param parcial si es true, busca texto contenido; si es false, coincidencia exacta
     * @return lista de estudiantes que coinciden con el criterio
     */
    public ArrayList<Estudiante> buscarPorNombre(String nombre, boolean parcial) {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        ArrayList<Estudiante> todos = getDataList();
        if (todos == null) return resultado;
        for (Estudiante e : todos) {
            boolean coincide = parcial
                    ? e.getNombre().toLowerCase().contains(nombre.toLowerCase())
                    : e.getNombre().equalsIgnoreCase(nombre);
            if (coincide) resultado.add(e);
        }
        return resultado;
    }

    /**
     * Busca un estudiante por su ID único.
     *
     * @param id identificador único del estudiante
     * @return el estudiante con ese ID, o null si no existe
     */
    @Override
    public Estudiante buscarPorId(int id) {
        ArrayList<Estudiante> todos = getDataList();
        if (todos == null) return null;
        for (Estudiante e : todos) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    /**
     * Verifica si existe un estudiante con el ID dado.
     *
     * @param id identificador a verificar
     * @return true si el estudiante existe
     */
    @Override
    public boolean existeEntidad(int id) {
        return buscarPorId(id) != null;
    }

    /**
     * Imprime en consola todos los estudiantes del servicio.
     *
     * OOP: POLIMORFISMO — llama a imprimir() de cada estudiante.
     * Como Estudiante implementa IImprimible, la llamada es polimórfica.
     */
    @Override
    public void mostrarTodos() {
        ArrayList<Estudiante> todos = getDataList();
        if (todos == null || todos.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        String modoActual = modoMemoria ? "[MODO ARRAYLIST - en memoria]" : "[MODO ARCHIVO - estudiantes.txt]";
        System.out.println(modoActual);
        System.out.println("─".repeat(60));
        for (Estudiante e : todos) {
            e.imprimir();
        }
        System.out.println("─".repeat(60));
        System.out.println("Total: " + todos.size() + " estudiante(s)");
    }

    // ─── Métodos de escritura ─────────────────────────────────────────────────

    /**
     * Registra un nuevo estudiante según el modo activo.
     *
     * MODO ARCHIVO   → escribe una nueva línea en estudiantes.txt (persiste)
     * MODO ARRAYLIST → agrega el objeto al ArrayList en RAM (no persiste)
     *
     * @param estudiante objeto Estudiante a registrar
     */
    public void insertData(Estudiante estudiante) {
        if (modoMemoria) {
            listaMemoria.add(estudiante);
        } else {
            repositorio.insertData(estudiante);
        }
    }

    /**
     * Actualiza los datos de un estudiante existente según el modo activo.
     *
     * @param oldEstudiante estudiante con los datos actuales
     * @param newEstudiante estudiante con los datos actualizados
     */
    public void updateData(Estudiante oldEstudiante, Estudiante newEstudiante) {
        if (modoMemoria) {
            int index = listaMemoria.indexOf(oldEstudiante);
            if (index >= 0) listaMemoria.set(index, newEstudiante);
        } else {
            repositorio.updateData(oldEstudiante, newEstudiante);
        }
    }

    /**
     * Elimina un estudiante según el modo activo.
     *
     * @param estudiante estudiante a eliminar
     */
    public void deleteData(Estudiante estudiante) {
        if (modoMemoria) {
            listaMemoria.remove(estudiante);
        } else {
            repositorio.deleteData(estudiante);
        }
    }

    // ─── Métodos de negocio ───────────────────────────────────────────────────

    /**
     * Genera el siguiente ID disponible para un nuevo estudiante.
     *
     * MODO ARCHIVO   → consulta el archivo para encontrar el ID más alto
     * MODO ARRAYLIST → recorre el ArrayList para encontrar el ID más alto
     *
     * @return siguiente ID disponible
     */
    public int generarSiguienteId() {
        if (modoMemoria) {
            int maxId = 0;
            for (Estudiante e : listaMemoria) {
                if (e.getId() > maxId) maxId = e.getId();
            }
            return maxId + 1;
        } else {
            return repositorio.generarSiguienteId();
        }
    }

    /**
     * Retorna el modo actual del servicio como texto legible.
     *
     * @return "ARRAYLIST (en memoria)" o "ARCHIVO (estudiantes.txt)"
     */
    public String getModoActual() {
        return modoMemoria ? "ARRAYLIST (en memoria)" : "ARCHIVO (estudiantes.txt)";
    }

    /**
     * @return true si el servicio está en modo ArrayList (memoria)
     */
    public boolean isModoMemoria() {
        return modoMemoria;
    }
}
