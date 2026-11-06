import ui.MenuPrincipal;

/**
 * Punto de entrada del Sistema de Gestión de Biblioteca.
 *
 * Arquitectura del sistema (4 capas):
 *
 *   ┌──────────────────────────────────────────────────────────┐
 *   │  CAPA UI (ui/)                                           │
 *   │  MenuPrincipal, MenuEstudiantes, MenuProfesores,         │
 *   │  MenuLibros, MenuPrestamos, DemoAlmacenamiento           │
 *   ├──────────────────────────────────────────────────────────┤
 *   │  CAPA SERVICIOS (servicios/)                             │
 *   │  EstudianteServicio, ProfesorServicio,                   │
 *   │  LibroServicio, PrestamoServicio                         │
 *   ├──────────────────────────────────────────────────────────┤
 *   │  CAPA REPOSITORIOS (repositorios/)                       │
 *   │  EstudianteRepository, ProfesorRepository,               │
 *   │  LibroRepository, PrestamoRepository                     │
 *   ├──────────────────────────────────────────────────────────┤
 *   │  CAPA MODELOS (modelos/ + enums/ + interfaces/)          │
 *   │  Usuario, Estudiante, Profesor, Libro, Autor, Prestamo   │
 *   │  IRepository, IServicio, IImprimible, Genero             │
 *   └──────────────────────────────────────────────────────────┘
 *
 * Conceptos POO demostrados:
 *   • Herencia           → Estudiante/Profesor extienden Usuario
 *   • Abstracción        → Usuario (abstract), IRepository, IServicio, IImprimible
 *   • Polimorfismo       → getMaxLibros() difiere por tipo; modo dual en servicios
 *   • Encapsulación      → campos private con getters/setters
 *   • Composición        → Libro HAS-A Autor; Prestamo HAS-A Usuario + Libro
 *   • Interfaces múltiples → clases implementan IImprimible + IRepository
 *   • toString/equals    → sobreescritos en todos los modelos
 *   • Sobrecarga         → constructores y métodos buscar()
 *   • Métodos estáticos  → Autor.desconocido(), Prestamo.generarId()
 *   • Enum               → Genero con descripción
 *   • ArrayList vs Archivo → DemoAlmacenamiento con EstudianteServicio dual
 */
public class Main {

    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
    }
}
