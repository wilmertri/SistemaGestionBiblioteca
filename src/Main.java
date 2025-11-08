import modelos.Estudiante;
import repositorios.EstudianteRepository;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        EstudianteRepository estudianteRepository = new EstudianteRepository();
        ArrayList<Estudiante> estudiantes = estudianteRepository.getDataList();
        /*
        int newId = estudiantes.size() + 1;

        Estudiante nuevoEstudiante = new Estudiante(
                newId,
                "Juliana Castro",
                "3254425314",
                "jul@mail.com",
                "Ingenieria informatica",
                2);

        estudianteRepository.insertData(nuevoEstudiante);
        */

        /*
        Estudiante oldEstudiante = estudiantes.get(5); //6|Sofia Gonzalez|3147859632|sofi@mail.com|Ingenieria industrial|1
        Estudiante newEstudiante = new Estudiante(
                oldEstudiante.getId(),
                "Sofia Bermudez",
                "3257846341",
                oldEstudiante.getEmail(),
                "Ingenieria informatica",
                4
        );

        estudianteRepository.updateData(oldEstudiante, newEstudiante);

        Estudiante estudiante3 = estudiantes.get(3);
        estudianteRepository.deleteData(estudiante3);
        */

        estudiantes = estudianteRepository.getDataList();

        for(Estudiante estudiante : estudiantes){
            System.out.println("==================================");
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Email: " + estudiante.getEmail());
            System.out.println("Carrera: " + estudiante.getPrograma());
            System.out.println("Semestre: " + estudiante.getSemestre());
        }

    }
}