package ui;

import servicios.EstudianteServicio;
import servicios.LibroServicio;
import servicios.PrestamoServicio;
import servicios.ProfesorServicio;

import java.util.Scanner;

/**
 * OOP: MenuPrincipal — punto de entrada de la interfaz de usuario.
 *
 * RESPONSABILIDAD ÚNICA: coordinar el flujo principal del sistema,
 * inicializar los servicios y delegar a los submenús según la opción elegida.
 *
 * OOP: COMPOSICIÓN — MenuPrincipal TIENE cuatro servicios y cuatro submenús.
 * Esta es la composición más alta del sistema: el menú principal "contiene"
 * a todos los demás componentes.
 *
 * Arquitectura de capas (visible desde aquí):
 *
 *   MenuPrincipal (UI)
 *     ├── MenuEstudiantes  → EstudianteServicio  → EstudianteRepository → estudiantes.txt
 *     ├── MenuProfesores   → ProfesorServicio    → ProfesorRepository   → profesores.txt
 *     ├── MenuLibros       → LibroServicio       → LibroRepository      → libros.txt
 *     ├── MenuPrestamos    → PrestamoServicio    → PrestamoRepository   → prestamos.txt
 *     └── DemoAlmacenamiento (demostración educativa)
 */
public class MenuPrincipal {

    // OOP: COMPOSICIÓN — los servicios se crean aquí y se comparten con los submenús
    private EstudianteServicio estudianteServicio;
    private ProfesorServicio profesorServicio;
    private LibroServicio libroServicio;
    private PrestamoServicio prestamoServicio;

    // OOP: COMPOSICIÓN — los submenús también son atributos (objetos dentro de este objeto)
    private MenuEstudiantes menuEstudiantes;
    private MenuProfesores menuProfesores;
    private MenuLibros menuLibros;
    private MenuPrestamos menuPrestamos;

    // Un único Scanner compartido entre todos los menús para evitar conflictos
    private Scanner scanner;

    /**
     * Constructor — inicializa todos los servicios y submenús.
     *
     * El orden de inicialización importa: los submenús necesitan los servicios,
     * por lo que los servicios se crean primero.
     */
    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);

        // Inicialización de servicios (capa de servicios)
        this.estudianteServicio = new EstudianteServicio();
        this.profesorServicio = new ProfesorServicio();
        this.libroServicio = new LibroServicio();
        this.prestamoServicio = new PrestamoServicio();

        // Inicialización de submenús (capa de UI) — reciben los servicios por composición
        this.menuEstudiantes = new MenuEstudiantes(estudianteServicio, scanner);
        this.menuProfesores = new MenuProfesores(profesorServicio, scanner);
        this.menuLibros = new MenuLibros(libroServicio, scanner);
        this.menuPrestamos = new MenuPrestamos(prestamoServicio, estudianteServicio,
                                                profesorServicio, libroServicio, scanner);
    }

    /**
     * Inicia el bucle principal del menú.
     * Permanece activo hasta que el usuario elija salir (opción 0).
     */
    public void iniciar() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE GESTIÓN DE BIBLIOTECA        ║");
        System.out.println("║    Universidad de La Sabana - POO 2025     ║");
        System.out.println("╚════════════════════════════════════════════╝");

        int opcion;
        do {
            System.out.println("\n┌────────────────────────────────────────────┐");
            System.out.println("│              MENÚ PRINCIPAL                │");
            System.out.println("├────────────────────────────────────────────┤");
            System.out.println("│  1. Gestión de Estudiantes                 │");
            System.out.println("│  2. Gestión de Profesores                  │");
            System.out.println("│  3. Gestión de Libros                      │");
            System.out.println("│  4. Gestión de Préstamos                   │");
            System.out.println("│  5. Demo: ArrayList vs Archivo [EDUCATIVO] │");
            System.out.println("│  0. Salir                                  │");
            System.out.println("└────────────────────────────────────────────┘");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuEstudiantes.mostrar();
                    break;
                case 2:
                    menuProfesores.mostrar();
                    break;
                case 3:
                    menuLibros.mostrar();
                    break;
                case 4:
                    menuPrestamos.mostrar();
                    break;
                case 5:
                    // OOP: Método estático — se llama directamente sobre la clase
                    DemoAlmacenamiento.ejecutarDemo();
                    break;
                case 0:
                    System.out.println("\n¡Hasta luego! Los datos guardados en archivos .txt");
                    System.out.println("permanecerán disponibles en la próxima ejecución.");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor ingrese un número entre 0 y 5.");
            }
        } while (opcion != 0);

        scanner.close();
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
