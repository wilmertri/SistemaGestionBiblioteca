package ui;

import modelos.Profesor;
import servicios.ProfesorServicio;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * OOP: MenuProfesores — UI de gestión de profesores.
 *
 * Misma estructura que MenuEstudiantes, pero para la entidad Profesor.
 * Agrega la opción de búsqueda por departamento.
 *
 * OOP: COMPOSICIÓN — MenuProfesores TIENE UN ProfesorServicio.
 */
public class MenuProfesores {

    private ProfesorServicio servicio;
    private Scanner scanner;

    /**
     * Constructor — recibe el servicio y el scanner compartidos.
     *
     * @param servicio servicio de profesores ya configurado
     * @param scanner  scanner de consola compartido
     */
    public MenuProfesores(ProfesorServicio servicio, Scanner scanner) {
        this.servicio = servicio;
        this.scanner = scanner;
    }

    /**
     * Muestra el submenú de gestión de profesores y procesa la opción elegida.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n╔═══════════════════════════════╗");
            System.out.println("║    GESTIÓN DE PROFESORES      ║");
            System.out.println("╚═══════════════════════════════╝");
            System.out.println("1. Listar todos los profesores");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Buscar por departamento");
            System.out.println("5. Registrar nuevo profesor");
            System.out.println("6. Actualizar profesor");
            System.out.println("7. Eliminar profesor");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: listarTodos();              break;
                case 2: buscarPorId();              break;
                case 3: buscarPorNombre();          break;
                case 4: buscarPorDepartamento();    break;
                case 5: registrarProfesor();        break;
                case 6: actualizarProfesor();       break;
                case 7: eliminarProfesor();         break;
                case 0: System.out.println("Volviendo al menú principal..."); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ─── Opciones del menú ────────────────────────────────────────────────────

    private void listarTodos() {
        System.out.println("\n--- LISTADO DE PROFESORES ---");
        servicio.mostrarTodos();
    }

    private void buscarPorId() {
        System.out.print("Ingrese el ID del profesor: ");
        int id = leerEntero();
        Profesor encontrado = servicio.buscarPorId(id);
        if (encontrado != null) {
            System.out.println("\nProfesor encontrado:");
            encontrado.imprimir();
        } else {
            System.out.println("No se encontró ningún profesor con ID " + id);
        }
    }

    private void buscarPorNombre() {
        System.out.print("Ingrese el nombre o parte del nombre: ");
        String nombre = scanner.nextLine();
        ArrayList<Profesor> resultados = servicio.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron profesores con ese nombre.");
        } else {
            System.out.println("\nResultados encontrados (" + resultados.size() + "):");
            for (Profesor p : resultados) {
                p.imprimir();
            }
        }
    }

    private void buscarPorDepartamento() {
        System.out.print("Ingrese el departamento a buscar: ");
        String departamento = scanner.nextLine();
        ArrayList<Profesor> resultados = servicio.buscarPorDepartamento(departamento);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron profesores en el departamento '" + departamento + "'.");
        } else {
            System.out.println("\nProfesores del departamento '" + departamento + "':");
            for (Profesor p : resultados) {
                p.imprimir();
            }
        }
    }

    private void registrarProfesor() {
        System.out.println("\n--- REGISTRAR NUEVO PROFESOR ---");
        int nuevoId = servicio.generarSiguienteId();
        System.out.println("ID asignado automáticamente: " + nuevoId);

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Email institucional: ");
        String email = scanner.nextLine();

        System.out.print("Departamento: ");
        String departamento = scanner.nextLine();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        Profesor nuevo = new Profesor(nuevoId, nombre, telefono, email, departamento, especialidad);
        servicio.insertData(nuevo);
        System.out.println("Profesor registrado exitosamente.");
    }

    private void actualizarProfesor() {
        System.out.println("\n--- ACTUALIZAR PROFESOR ---");
        System.out.print("Ingrese el ID del profesor a actualizar: ");
        int id = leerEntero();

        Profesor actual = servicio.buscarPorId(id);
        if (actual == null) {
            System.out.println("No se encontró ningún profesor con ID " + id);
            return;
        }

        System.out.println("Datos actuales:");
        actual.imprimir();
        System.out.println("\nIngrese los nuevos datos (Enter para mantener el valor actual):");

        System.out.print("Nombre [" + actual.getNombre() + "]: ");
        String nombre = scanner.nextLine();
        if (nombre.isEmpty()) nombre = actual.getNombre();

        System.out.print("Teléfono [" + actual.getTelefono() + "]: ");
        String telefono = scanner.nextLine();
        if (telefono.isEmpty()) telefono = actual.getTelefono();

        System.out.print("Email [" + actual.getEmail() + "]: ");
        String email = scanner.nextLine();
        if (email.isEmpty()) email = actual.getEmail();

        System.out.print("Departamento [" + actual.getDepartamento() + "]: ");
        String departamento = scanner.nextLine();
        if (departamento.isEmpty()) departamento = actual.getDepartamento();

        System.out.print("Especialidad [" + actual.getEspecialidad() + "]: ");
        String especialidad = scanner.nextLine();
        if (especialidad.isEmpty()) especialidad = actual.getEspecialidad();

        Profesor actualizado = new Profesor(id, nombre, telefono, email, departamento, especialidad);
        servicio.updateData(actual, actualizado);
        System.out.println("Profesor actualizado exitosamente.");
    }

    private void eliminarProfesor() {
        System.out.println("\n--- ELIMINAR PROFESOR ---");
        System.out.print("Ingrese el ID del profesor a eliminar: ");
        int id = leerEntero();

        Profesor encontrado = servicio.buscarPorId(id);
        if (encontrado == null) {
            System.out.println("No se encontró ningún profesor con ID " + id);
            return;
        }

        System.out.println("¿Está seguro de eliminar al siguiente profesor?");
        encontrado.imprimir();
        System.out.print("Confirmar eliminación (s/n): ");
        String confirmacion = scanner.nextLine();

        if ("s".equalsIgnoreCase(confirmacion) || "si".equalsIgnoreCase(confirmacion)) {
            servicio.deleteData(encontrado);
            System.out.println("Profesor eliminado exitosamente.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    // ─── Utilidades ───────────────────────────────────────────────────────────

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
