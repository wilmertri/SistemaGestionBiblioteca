package ui;

import modelos.Libro;
import modelos.Prestamo;
import modelos.Usuario;
import servicios.EstudianteServicio;
import servicios.LibroServicio;
import servicios.PrestamoServicio;
import servicios.ProfesorServicio;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * OOP: MenuPrestamos — UI de gestión de préstamos.
 *
 * El menú más complejo: coordina entre tres servicios para registrar préstamos.
 * Muestra al usuario el flujo completo: seleccionar tipo de usuario, verificar
 * disponibilidad, validar reglas de negocio y registrar el préstamo.
 *
 * OOP: COMPOSICIÓN — MenuPrestamos TIENE cuatro servicios.
 * OOP: POLIMORFISMO — usa la variable de tipo Usuario que puede ser Estudiante o Profesor.
 */
public class MenuPrestamos {

    // OOP: COMPOSICIÓN — el menú TIENE cuatro servicios colaboradores
    private PrestamoServicio prestamoServicio;
    private EstudianteServicio estudianteServicio;
    private ProfesorServicio profesorServicio;
    private LibroServicio libroServicio;
    private Scanner scanner;

    /**
     * Constructor — recibe todos los servicios necesarios.
     *
     * @param prestamoServicio  servicio de préstamos
     * @param estudianteServicio servicio de estudiantes
     * @param profesorServicio  servicio de profesores
     * @param libroServicio     servicio de libros
     * @param scanner           scanner de consola compartido
     */
    public MenuPrestamos(PrestamoServicio prestamoServicio,
                         EstudianteServicio estudianteServicio,
                         ProfesorServicio profesorServicio,
                         LibroServicio libroServicio,
                         Scanner scanner) {
        this.prestamoServicio = prestamoServicio;
        this.estudianteServicio = estudianteServicio;
        this.profesorServicio = profesorServicio;
        this.libroServicio = libroServicio;
        this.scanner = scanner;
    }

    /**
     * Muestra el submenú de préstamos y procesa la opción elegida.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║    GESTIÓN DE PRÉSTAMOS      ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.println("1. Ver todos los préstamos");
            System.out.println("2. Ver préstamos activos");
            System.out.println("3. Ver historial de un usuario");
            System.out.println("4. Ver historial de un libro");
            System.out.println("5. Registrar nuevo préstamo");
            System.out.println("6. Registrar devolución");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1: verTodos();              break;
                case 2: verActivos();            break;
                case 3: historialUsuario();      break;
                case 4: historialLibro();        break;
                case 5: registrarPrestamo();     break;
                case 6: registrarDevolucion();   break;
                case 0: System.out.println("Volviendo al menú principal..."); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ─── Opciones del menú ────────────────────────────────────────────────────

    private void verTodos() {
        System.out.println("\n--- TODOS LOS PRÉSTAMOS ---");
        prestamoServicio.mostrarTodos();
    }

    private void verActivos() {
        System.out.println("\n--- PRÉSTAMOS ACTIVOS ---");
        ArrayList<Prestamo> activos = prestamoServicio.getPrestamosActivos();
        if (activos.isEmpty()) {
            System.out.println("No hay préstamos activos en este momento.");
        } else {
            for (Prestamo p : activos) {
                System.out.println(p.toString());
            }
            System.out.println("Total activos: " + activos.size());
        }
    }

    private void historialUsuario() {
        System.out.print("Ingrese el ID del usuario: ");
        int id = leerEntero();
        ArrayList<Prestamo> prestamos = prestamoServicio.buscarPorUsuario(id);
        if (prestamos.isEmpty()) {
            System.out.println("No se encontraron préstamos para el usuario con ID " + id);
        } else {
            System.out.println("\nHistorial de préstamos del usuario #" + id + ":");
            for (Prestamo p : prestamos) {
                System.out.println(p.toString());
            }
        }
    }

    private void historialLibro() {
        System.out.print("Ingrese el ID del libro: ");
        int id = leerEntero();
        Libro libro = libroServicio.buscarPorId(id);
        if (libro == null) {
            System.out.println("No existe un libro con ID " + id);
            return;
        }
        ArrayList<Prestamo> prestamos = prestamoServicio.buscarPorLibro(id);
        System.out.println("\nHistorial del libro: " + libro.getTitulo());
        if (prestamos.isEmpty()) {
            System.out.println("Este libro no ha sido prestado.");
        } else {
            for (Prestamo p : prestamos) {
                System.out.println(p.toString());
            }
        }
    }

    private void registrarPrestamo() {
        System.out.println("\n--- REGISTRAR NUEVO PRÉSTAMO ---");

        // Paso 1: seleccionar tipo de usuario
        System.out.println("¿Quién solicita el préstamo?");
        System.out.println("1. Estudiante");
        System.out.println("2. Profesor");
        System.out.print("Tipo de usuario: ");
        int tipoUsuario = leerEntero();

        // OOP: POLIMORFISMO — la variable usuario es de tipo Usuario (abstracto)
        // pero apuntará a un Estudiante o Profesor según la elección del usuario
        Usuario usuario = null;

        if (tipoUsuario == 1) {
            System.out.print("ID del estudiante: ");
            int id = leerEntero();
            usuario = estudianteServicio.buscarPorId(id);
            if (usuario == null) {
                System.out.println("No existe un estudiante con ID " + id);
                return;
            }
        } else if (tipoUsuario == 2) {
            System.out.print("ID del profesor: ");
            int id = leerEntero();
            usuario = profesorServicio.buscarPorId(id);
            if (usuario == null) {
                System.out.println("No existe un profesor con ID " + id);
                return;
            }
        } else {
            System.out.println("Tipo de usuario no válido.");
            return;
        }

        System.out.println("Usuario seleccionado: " + usuario.getNombre() +
                           " | Préstamos activos: " + prestamoServicio.contarPrestamosActivosPorUsuario(usuario.getId()) +
                           "/" + usuario.getMaxLibros());

        // Paso 2: seleccionar libro
        System.out.print("ID del libro a prestar: ");
        int idLibro = leerEntero();
        Libro libro = libroServicio.buscarPorId(idLibro);
        if (libro == null) {
            System.out.println("No existe un libro con ID " + idLibro);
            return;
        }

        System.out.println("Libro seleccionado: " + libro.getTitulo() +
                           " | Ejemplares disponibles: " + libro.getCantidadEjemplares());

        // Paso 3: validar y crear el préstamo
        // OOP: POLIMORFISMO — validarNuevoPrestamo recibe Usuario (abstracto)
        // y usa getMaxLibros() / getDiasMaximoPrestamo() que varían según el tipo real
        Prestamo nuevo = prestamoServicio.crearPrestamo(usuario, libro);

        if (nuevo != null) {
            System.out.println("\nPréstamo registrado exitosamente:");
            System.out.println(nuevo.toString());
            System.out.println("(Guardado permanentemente en prestamos.txt)");
        }
    }

    private void registrarDevolucion() {
        System.out.println("\n--- REGISTRAR DEVOLUCIÓN ---");
        System.out.print("Ingrese el ID del préstamo a cerrar: ");
        int idPrestamo = leerEntero();

        boolean exitoso = prestamoServicio.devolverLibro(idPrestamo);
        if (exitoso) {
            System.out.println("Devolución registrada exitosamente.");
            System.out.println("El ejemplar del libro ha sido restaurado.");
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
