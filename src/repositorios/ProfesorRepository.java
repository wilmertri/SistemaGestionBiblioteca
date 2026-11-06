package repositorios;

import interfaces.IRepository;
import modelos.Profesor;

import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * OOP: ProfesorRepository — repositorio concreto para la entidad Profesor.
 *
 * HERENCIA: extiende BaseRepository (hereda fileManage y delimiter).
 * INTERFAZ: implementa IRepository<Profesor> (cumple el contrato CRUD).
 *
 * Este repositorio sigue exactamente el mismo patrón que EstudianteRepository.
 * La diferencia está en:
 * - El archivo de datos: profesores.txt
 * - Los campos del modelo: departamento, especialidad (en lugar de programa, semestre)
 * - La clase que se instancia: Profesor (en lugar de Estudiante)
 *
 * Separación de responsabilidades:
 * Este repositorio SOLO se encarga de leer y escribir datos en profesores.txt.
 * La lógica de negocio (validaciones, búsquedas complejas) va en ProfesorServicio.
 */
public class ProfesorRepository extends BaseRepository implements IRepository<Profesor> {

    /**
     * Constructor — configura el repositorio para usar el archivo profesores.txt
     * con el delimitador pipe (|) heredado de BaseRepository.
     */
    public ProfesorRepository() {
        super("profesores.txt", "|");
    }

    /**
     * Lee todos los profesores desde el archivo profesores.txt.
     *
     * Formato de cada línea: id|nombre|telefono|email|departamento|especialidad
     *
     * OOP: Sobreescritura de IRepository — implementación concreta del contrato.
     *
     * @return lista de todos los profesores, o null si el archivo no existe
     */
    @Override
    public ArrayList<Profesor> getDataList() {
        ArrayList<Profesor> profesores = null;
        ArrayList<String> lines = this.fileManage.getDataOfFile();

        if (lines != null) {
            profesores = new ArrayList<>();
            for (String line : lines) {
                // StringTokenizer divide la línea por el delimitador "|"
                StringTokenizer tokens = new StringTokenizer(line, this.delimiter);
                int id = Integer.parseInt(tokens.nextToken());
                String nombre = tokens.nextToken();
                String telefono = tokens.nextToken();
                String email = tokens.nextToken();
                String departamento = tokens.nextToken();
                String especialidad = tokens.nextToken();
                Profesor profesor = new Profesor(id, nombre, telefono, email, departamento, especialidad);
                profesores.add(profesor);
            }
        }
        return profesores;
    }

    /**
     * Escribe un nuevo profesor al final del archivo profesores.txt.
     *
     * @param profesor objeto Profesor a persistir en el archivo
     */
    @Override
    public void insertData(Profesor profesor) {
        this.fileManage.writeFile(this.getDataLine(profesor));
    }

    /**
     * Reemplaza los datos de un profesor existente en el archivo.
     *
     * @param oldProfesor profesor con los datos actuales (para encontrarlo en el archivo)
     * @param newProfesor profesor con los datos nuevos que reemplazarán a los anteriores
     */
    @Override
    public void updateData(Profesor oldProfesor, Profesor newProfesor) {
        this.fileManage.updateFile(
                this.getDataLine(oldProfesor),
                this.getDataLine(newProfesor)
        );
    }

    /**
     * Elimina un profesor del archivo profesores.txt.
     *
     * @param profesor profesor a eliminar
     */
    @Override
    public void deleteData(Profesor profesor) {
        this.fileManage.deleteFile(this.getDataLine(profesor));
    }

    /**
     * Convierte un objeto Profesor a la línea de texto que se guarda en el archivo.
     *
     * Formato: id|nombre|telefono|email|departamento|especialidad
     *
     * @param profesor objeto Profesor a serializar
     * @return cadena con los datos del profesor separados por el delimitador
     */
    @Override
    public String getDataLine(Profesor profesor) {
        return profesor.getId() + this.delimiter + profesor.getNombre() +
               this.delimiter + profesor.getTelefono() +
               this.delimiter + profesor.getEmail() +
               this.delimiter + profesor.getDepartamento() +
               this.delimiter + profesor.getEspecialidad();
    }

    /**
     * Busca un profesor por su ID único.
     *
     * OOP: Sobrecarga — método adicional de búsqueda no definido en IRepository.
     * Los servicios usan este método para resolver referencias cruzadas.
     *
     * @param id identificador único del profesor
     * @return el profesor encontrado, o null si no existe
     */
    public Profesor buscarPorId(int id) {
        ArrayList<Profesor> profesores = getDataList();
        if (profesores == null) return null;
        for (Profesor p : profesores) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
