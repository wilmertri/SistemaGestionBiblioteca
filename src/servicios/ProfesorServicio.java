package servicios;

import interfaces.IServicio;
import modelos.Profesor;
import repositorios.ProfesorRepository;

import java.util.ArrayList;

/**
 * OOP: ProfesorServicio — capa de servicios para la entidad Profesor.
 *
 * Sigue exactamente el mismo patrón que EstudianteServicio:
 * - Modo ARCHIVO: datos persistidos en profesores.txt
 * - Modo ARRAYLIST: datos solo en RAM
 *
 * Esto refuerza el patrón de la capa de servicios:
 * la lógica de negocio y el modo de almacenamiento están
 * encapsulados aquí, invisible para la UI.
 *
 * OOP: INTERFAZ — implementa IServicio<Profesor>.
 * OOP: COMPOSICIÓN — tiene un ProfesorRepository como atributo.
 * OOP: SOBRECARGA DE CONSTRUCTORES — modo archivo vs. modo memoria.
 */
public class ProfesorServicio implements IServicio<Profesor> {

    // OOP: COMPOSICIÓN — el servicio TIENE UN repositorio
    private ProfesorRepository repositorio;
    private boolean modoMemoria;
    private ArrayList<Profesor> listaMemoria;

    // ─── Constructores (Sobrecarga) ───────────────────────────────────────────

    /**
     * OOP: Constructor 1 — MODO ARCHIVO.
     * Datos persistidos en profesores.txt.
     */
    public ProfesorServicio() {
        this.repositorio = new ProfesorRepository();
        this.modoMemoria = false;
        this.listaMemoria = null;
    }

    /**
     * OOP: Constructor 2 — MODO ARRAYLIST.
     * Datos solo en RAM, no persisten al cerrar el programa.
     *
     * @param datosIniciales lista de profesores con la que iniciar el ArrayList
     */
    public ProfesorServicio(ArrayList<Profesor> datosIniciales) {
        this.repositorio = null;
        this.modoMemoria = true;
        this.listaMemoria = new ArrayList<>(datosIniciales);
    }

    // ─── Implementación de IServicio ──────────────────────────────────────────

    /**
     * Retorna todos los profesores según el modo activo.
     *
     * @return lista de profesores del modo activo
     */
    @Override
    public ArrayList<Profesor> getDataList() {
        if (modoMemoria) {
            return new ArrayList<>(listaMemoria);
        } else {
            return repositorio.getDataList();
        }
    }

    /**
     * Busca profesores cuyo nombre contenga el texto indicado.
     *
     * @param nombre texto a buscar
     * @return lista de profesores que coinciden
     */
    @Override
    public ArrayList<Profesor> buscarPorNombre(String nombre) {
        ArrayList<Profesor> resultado = new ArrayList<>();
        ArrayList<Profesor> todos = getDataList();
        if (todos == null) return resultado;
        for (Profesor p : todos) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Busca un profesor por su ID único.
     *
     * @param id identificador único del profesor
     * @return el profesor con ese ID, o null si no existe
     */
    @Override
    public Profesor buscarPorId(int id) {
        ArrayList<Profesor> todos = getDataList();
        if (todos == null) return null;
        for (Profesor p : todos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    /**
     * Verifica si existe un profesor con el ID dado.
     *
     * @param id identificador a verificar
     * @return true si el profesor existe
     */
    @Override
    public boolean existeEntidad(int id) {
        return buscarPorId(id) != null;
    }

    /**
     * Imprime en consola todos los profesores del servicio.
     */
    @Override
    public void mostrarTodos() {
        ArrayList<Profesor> todos = getDataList();
        if (todos == null || todos.isEmpty()) {
            System.out.println("No hay profesores registrados.");
            return;
        }
        String modoActual = modoMemoria ? "[MODO ARRAYLIST - en memoria]" : "[MODO ARCHIVO - profesores.txt]";
        System.out.println(modoActual);
        System.out.println("─".repeat(60));
        for (Profesor p : todos) {
            p.imprimir();
        }
        System.out.println("─".repeat(60));
        System.out.println("Total: " + todos.size() + " profesor(es)");
    }

    // ─── Métodos de escritura ─────────────────────────────────────────────────

    /**
     * Registra un nuevo profesor según el modo activo.
     *
     * @param profesor objeto Profesor a registrar
     */
    public void insertData(Profesor profesor) {
        if (modoMemoria) {
            listaMemoria.add(profesor);
        } else {
            repositorio.insertData(profesor);
        }
    }

    /**
     * Actualiza los datos de un profesor existente.
     *
     * @param oldProfesor profesor con los datos actuales
     * @param newProfesor profesor con los datos actualizados
     */
    public void updateData(Profesor oldProfesor, Profesor newProfesor) {
        if (modoMemoria) {
            int index = listaMemoria.indexOf(oldProfesor);
            if (index >= 0) listaMemoria.set(index, newProfesor);
        } else {
            repositorio.updateData(oldProfesor, newProfesor);
        }
    }

    /**
     * Elimina un profesor según el modo activo.
     *
     * @param profesor profesor a eliminar
     */
    public void deleteData(Profesor profesor) {
        if (modoMemoria) {
            listaMemoria.remove(profesor);
        } else {
            repositorio.deleteData(profesor);
        }
    }

    // ─── Métodos de negocio adicionales ──────────────────────────────────────

    /**
     * Busca profesores que pertenezcan a un departamento específico.
     *
     * @param departamento nombre del departamento a filtrar
     * @return lista de profesores del departamento indicado
     */
    public ArrayList<Profesor> buscarPorDepartamento(String departamento) {
        ArrayList<Profesor> resultado = new ArrayList<>();
        ArrayList<Profesor> todos = getDataList();
        if (todos == null) return resultado;
        for (Profesor p : todos) {
            if (p.getDepartamento().toLowerCase().contains(departamento.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Genera el siguiente ID disponible para un nuevo profesor.
     *
     * @return siguiente ID disponible
     */
    public int generarSiguienteId() {
        ArrayList<Profesor> todos = getDataList();
        if (todos == null || todos.isEmpty()) return 1;
        int maxId = 0;
        for (Profesor p : todos) {
            if (p.getId() > maxId) maxId = p.getId();
        }
        return maxId + 1;
    }

    /**
     * @return el modo actual del servicio como texto legible
     */
    public String getModoActual() {
        return modoMemoria ? "ARRAYLIST (en memoria)" : "ARCHIVO (profesores.txt)";
    }
}
