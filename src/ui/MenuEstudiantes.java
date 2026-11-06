package ui;

import modelos.Estudiante;
import servicios.EstudianteServicio;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * OOP: MenuEstudiantes — UI de gestión de estudiantes.
 *
 * Esta clase pertenece a la capa de UI (interfaz de usuario).
 * Su única responsabilidad es interactuar con el usuario por consola.
 * NO contiene lógica de negocio ni accede a archivos directamente.
 * Toda operación se delega a EstudianteServicio.
 *
 * Arquitectura de 4 capas:
 * UI (aquí) → Servicio → Repositorio → Archivo
 *
 * OOP: COMPOSICIÓN — MenuEstudiantes TIENE UN EstudianteServicio.
 */
public class MenuEstudiantes {

    // OOP: COMPOSICIÓN — la UI TIENE UN servicio para delegar las operaciones
    private EstudianteServicio servicio;
    private Scanner scanner;

    /**
     * Constructor — recibe el servicio y el scanner compartidos desde MenuPrincipal.
     *
     * @param servicio servicio de estudiantes ya configurado
     * @param scanner  scanner de consola compartido con el resto de menús
     */
    public MenuEstudiantes(EstudianteServicio servicio, Scanner scanner) {
        this.servicio = servicio;
        this.scanner = scanner;
    }

    /**
     * Muestra el submenú de gestión de estudiantes y procesa la opción elegida.
     * Permanece en el menú hasta que el usuario elija salir (opción 0).
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║    GESTIÓN DE ESTUDIANTES    ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.println("1. Listar todos los estudiantes");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Registrar nuevo estudiante");
            System.out.println("5. Actualizar estudiante");
            System.out.println("6. Eliminar estudiante");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: listarTodos();           break;
                case 2: buscarPorId();           break;
                case 3: buscarPorNombre();       break;
                case 4: registrarEstudiante();   break;
                case 5: actualizarEstudiante();  break;
                case 6: eliminarEstudiante();    break;
                case 0: System.out.println("Volviendo al menú principal..."); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ─── Opciones del menú ────────────────────────────────────────────────────

    private void listarTodos() {
        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
        servicio.mostrarTodos();
    }

    private void buscarPorId() {
        System.out.print("Ingrese el ID del estudiante: ");
        int id = leerEntero();
        Estudiante encontrado = servicio.buscarPorId(id);
        if (encontrado != null) {
            System.out.println("\nEstudiante encontrado:");
            encontrado.imprimir();
        } else {
            System.out.println("No se encontró ningún estudiante con ID " + id);
        }
    }

    private void buscarPorNombre() {
        System.out.print("Ingrese el nombre o parte del nombre: ");
        String nombre = scanner.nextLine();
        ArrayList<Estudiante> resultados = servicio.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron estudiantes con ese nombre.");
        } else {
            System.out.println("\nResultados encontrados (" + resultados.size() + "):");
            for (Estudiante e : resultados) {
                e.imprimir();
            }
        }
    }

    private void registrarEstudiante() {
        System.out.println("\n--- REGISTRAR NUEVO ESTUDIANTE ---");
        int nuevoId = servicio.generarSiguienteId();
        System.out.println("ID asignado automáticamente: " + nuevoId);

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Programa académico: ");
        String programa = scanner.nextLine();

        System.out.print("Semestre actual: ");
        int semestre = leerEntero();

        Estudiante nuevo = new Estudiante(nuevoId, nombre, telefono, email, programa, semestre);
        servicio.insertData(nuevo);
        System.out.println("Estudiante registrado exitosamente.");
        System.out.println("Modo de almacenamiento usado: " + servicio.getModoActual());
    }

    private void actualizarEstudiante() {
        System.out.println("\n--- ACTUALIZAR ESTUDIANTE ---");
        System.out.print("Ingrese el ID del estudiante a actualizar: ");
        int id = leerEntero();

        Estudiante actual = servicio.buscarPorId(id);
        if (actual == null) {
            System.out.println("No se encontró ningún estudiante con ID " + id);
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

        System.out.print("Programa [" + actual.getPrograma() + "]: ");
        String programa = scanner.nextLine();
        if (programa.isEmpty()) programa = actual.getPrograma();

        System.out.print("Semestre [" + actual.getSemestre() + "]: ");
        String semestreStr = scanner.nextLine();
        int semestre = semestreStr.isEmpty() ? actual.getSemestre() : Integer.parseInt(semestreStr);

        Estudiante actualizado = new Estudiante(id, nombre, telefono, email, programa, semestre);
        servicio.updateData(actual, actualizado);
        System.out.println("Estudiante actualizado exitosamente.");
    }

    private void eliminarEstudiante() {
        System.out.println("\n--- ELIMINAR ESTUDIANTE ---");
        System.out.print("Ingrese el ID del estudiante a eliminar: ");
        int id = leerEntero();

        Estudiante encontrado = servicio.buscarPorId(id);
        if (encontrado == null) {
            System.out.println("No se encontró ningún estudiante con ID " + id);
            return;
        }

        System.out.println("¿Está seguro de eliminar al siguiente estudiante?");
        encontrado.imprimir();
        System.out.print("Confirmar eliminación (s/n): ");
        String confirmacion = scanner.nextLine();

        if ("s".equalsIgnoreCase(confirmacion) || "si".equalsIgnoreCase(confirmacion)) {
            servicio.deleteData(encontrado);
            System.out.println("Estudiante eliminado exitosamente.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    // ─── Utilidades ───────────────────────────────────────────────────────────

    /**
     * Lee un entero desde consola con manejo básico de errores.
     * Si el usuario ingresa algo que no es un número, retorna -1.
     */
    private int leerEntero() {
        try {
            String linea = scanner.nextLine();
            return Integer.parseInt(linea.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
