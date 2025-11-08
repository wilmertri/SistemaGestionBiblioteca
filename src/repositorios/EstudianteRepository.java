package repositorios;

import interfaces.IRepository;
import modelos.Estudiante;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class EstudianteRepository extends BaseRepository implements IRepository<Estudiante> {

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
        // 2|Fernanda Martinez|324854121|fer@mail.com|Ingenieria informatica|7
        return estudiante.getId() + this.delimiter + estudiante.getNombre() +
                this.delimiter + estudiante.getTelefono() + this.delimiter + estudiante.getEmail()
                + this.delimiter + estudiante.getPrograma() + this.delimiter + estudiante.getSemestre();
    }
}
