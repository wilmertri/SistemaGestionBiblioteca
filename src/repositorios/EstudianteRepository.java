package repositorios;

import interfaces.IRepository;
import modelos.Estudiante;

import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * OOP: EstudianteRepository — repositorio concreto para la entidad Estudiante.
 *
 * HERENCIA: extiende BaseRepository (hereda fileManage y delimiter).
 * INTERFAZ: implementa IRepository<Estudiante> (cumple el contrato CRUD).
 *
 * Responsabilidad única: leer y escribir objetos Estudiante en estudiantes.txt.
 * La lógica de negocio (validaciones, búsquedas complejas) va en EstudianteServicio.
 *
 * Formato del archivo estudiantes.txt:
 *   id|nombre|telefono|email|programa|semestre
 *   Ejemplo: 1|Pablo Picapiedra|3225634789|pablo@mail.com|Ingenieria informatica|3
 */
public class EstudianteRepository extends BaseRepository implements IRepository<Estudiante> {

    /**
     * Constructor — configura el repositorio para usar el archivo estudiantes.txt
     * con el delimitador pipe (|).
     */
    public EstudianteRepository(){
        super("estudiantes.txt", "|");
    }

    @Override
    public ArrayList<Estudiante> getDataList(){
        ArrayList<Estudiante> estudiantes = null;
        ArrayList<String> lines = this.fileManage.getDataOfFile();
        if(lines != null){
            estudiantes = new ArrayList<>();
            for(String line : lines){
                StringTokenizer tokens = new StringTokenizer(line, this.delimiter);
                int id = Integer.parseInt(tokens.nextToken());
                String nombre = tokens.nextToken();
                String telefono = tokens.nextToken();
                String email = tokens.nextToken();
                String programa = tokens.nextToken();
                int semestre = Integer.parseInt(tokens.nextToken());
                Estudiante estudiante = new Estudiante(id, nombre, telefono, email, programa, semestre);
                estudiantes.add(estudiante);
            }
        }
        return estudiantes;
    }

    @Override
    public void insertData(Estudiante estudiante) {
        this.fileManage.writeFile(this.getDataLine(estudiante));
    }

    @Override
    public void updateData(Estudiante oldEstudiante, Estudiante newEstudiante) {
        this.fileManage.updateFile(
                this.getDataLine(oldEstudiante),
                this.getDataLine(newEstudiante)
        );
    }

    @Override
    public void deleteData(Estudiante estudiante) {
        fileManage.deleteFile(getDataLine(estudiante));
    }

    @Override
    public String getDataLine(Estudiante estudiante) {
        // Formato: id|nombre|telefono|email|programa|semestre
        return estudiante.getId() + this.delimiter + estudiante.getNombre() +
                this.delimiter + estudiante.getTelefono() + this.delimiter + estudiante.getEmail()
                + this.delimiter + estudiante.getPrograma() + this.delimiter + estudiante.getSemestre();
    }

    /**
     * Busca un estudiante por su ID único.
     *
     * OOP: método adicional no definido en IRepository, necesario para que
     * PrestamoRepository pueda reconstruir el objeto Usuario desde el archivo
     * de préstamos (que solo guarda el ID del usuario).
     *
     * @param id identificador único del estudiante
     * @return el estudiante con ese ID, o null si no existe
     */
    public Estudiante buscarPorId(int id) {
        ArrayList<Estudiante> estudiantes = getDataList();
        if (estudiantes == null) return null;
        for (Estudiante e : estudiantes) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    /**
     * Calcula el próximo ID disponible basándose en el ID más alto en el archivo.
     *
     * @return el siguiente ID a usar para un estudiante nuevo
     */
    public int generarSiguienteId() {
        ArrayList<Estudiante> todos = getDataList();
        if (todos == null || todos.isEmpty()) return 1;
        int maxId = 0;
        for (Estudiante e : todos) {
            if (e.getId() > maxId) maxId = e.getId();
        }
        return maxId + 1;
    }
}
