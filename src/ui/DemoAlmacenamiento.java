package ui;

import modelos.Estudiante;
import servicios.EstudianteServicio;

import java.util.ArrayList;

/**
 * DEMO EDUCATIVA: ArrayList vs Archivo de texto plano.
 *
 * Esta clase es la herramienta pedagógica central del proyecto.
 * Muestra de forma explícita y medible la diferencia entre:
 *
 * ALMACENAMIENTO DINÁMICO (ArrayList en memoria RAM):
 * - Los datos viven en la memoria RAM del computador
 * - Son extremadamente rápidos de leer y escribir
 * - DESAPARECEN al cerrar el programa (volátiles)
 * - Útiles para: procesamiento temporal, caché, datos de sesión
 *
 * ALMACENAMIENTO PERMANENTE (Archivo de texto .txt):
 * - Los datos se guardan en el disco duro del computador
 * - Son más lentos (requieren operaciones de I/O)
 * - PERSISTEN entre ejecuciones del programa
 * - Útiles para: guardar datos definitivamente, registros, configuraciones
 *
 * En sistemas reales, el almacenamiento permanente suele ser una base de datos
 * (MySQL, PostgreSQL, MongoDB), no un archivo de texto. El archivo de texto
 * se usa aquí por simplicidad académica.
 *
 * OOP: Esta clase usa los DOS constructores de EstudianteServicio para mostrar
 * ambos modos de forma simultánea y comparativa.
 */
public class DemoAlmacenamiento {

    /**
     * Ejecuta la demostración completa de ambos modos de almacenamiento.
     *
     * El flujo de la demo:
     * 1. Muestra cuántos registros hay en el ARCHIVO (estudiantes.txt)
     * 2. Muestra cuántos registros hay en el ARRAYLIST (datos de prueba en RAM)
     * 3. Agrega un estudiante de prueba en AMBOS modos
     * 4. Compara tiempos de escritura
     * 5. Muestra el mensaje clave: el de archivo persiste, el de memoria no
     * 6. Limpia el dato de prueba del archivo (para no contaminarlo)
     */
    public static void ejecutarDemo() {
        imprimirEncabezado();

        // ─── MODO ARCHIVO ─────────────────────────────────────────────────────────
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│            MODO ARCHIVO (Almacenamiento Permanente)     │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println("Archivo utilizado: src/files/estudiantes.txt");
        System.out.println();

        // OOP: Constructor sin argumentos → MODO ARCHIVO
        EstudianteServicio servicioArchivo = new EstudianteServicio();

        long t1 = System.currentTimeMillis();
        ArrayList<Estudiante> desdeArchivo = servicioArchivo.getDataList();
        long t2 = System.currentTimeMillis();

        int cantidadArchivo = (desdeArchivo != null) ? desdeArchivo.size() : 0;
        System.out.println("► Lectura desde ARCHIVO completada en: " + (t2 - t1) + " ms");
        System.out.println("► Registros encontrados en el archivo: " + cantidadArchivo);
        System.out.println("► Ubicación: disco duro (src/files/estudiantes.txt)");

        // ─── MODO ARRAYLIST ───────────────────────────────────────────────────────
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│          MODO ARRAYLIST (Almacenamiento en Memoria)     │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println("Almacenamiento: RAM del computador (memoria volátil)");
        System.out.println();

        // Creamos algunos estudiantes de prueba para el modo memoria
        ArrayList<Estudiante> datosDemo = new ArrayList<>();
        datosDemo.add(new Estudiante(901, "Demo Estudiante 1", "300", "demo1@test.com", "POO Demo", 1));
        datosDemo.add(new Estudiante(902, "Demo Estudiante 2", "301", "demo2@test.com", "POO Demo", 2));
        datosDemo.add(new Estudiante(903, "Demo Estudiante 3", "302", "demo3@test.com", "POO Demo", 3));

        // OOP: Constructor con ArrayList → MODO ARRAYLIST EN MEMORIA
        EstudianteServicio servicioMemoria = new EstudianteServicio(datosDemo);

        long t3 = System.currentTimeMillis();
        ArrayList<Estudiante> desdeMemoria = servicioMemoria.getDataList();
        long t4 = System.currentTimeMillis();

        System.out.println("► Lectura desde ARRAYLIST completada en: " + (t4 - t3) + " ms");
        System.out.println("► Registros en el ArrayList: " + desdeMemoria.size());
        System.out.println("► Ubicación: RAM (memory address ~" + System.identityHashCode(datosDemo) + ")");

        // ─── COMPARACIÓN DE ESCRITURA ────────────────────────────────────────────
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│                 COMPARACIÓN DE ESCRITURA                │");
        System.out.println("└─────────────────────────────────────────────────────────┘");

        Estudiante estudianteDemo = new Estudiante(9999, "Prueba Demo", "3000000", "demo@prueba.com",
                                                   "Demostracion POO", 1);

        // Escritura en ARCHIVO
        long t5 = System.currentTimeMillis();
        servicioArchivo.insertData(estudianteDemo);
        long t6 = System.currentTimeMillis();
        System.out.println("► Escritura en ARCHIVO: " + (t6 - t5) + " ms  (requiere I/O de disco)");

        // Escritura en ARRAYLIST
        long t7 = System.currentTimeMillis();
        servicioMemoria.insertData(estudianteDemo);
        long t8 = System.currentTimeMillis();
        System.out.println("► Escritura en ARRAYLIST: " + (t8 - t7) + " ms  (solo acceso a RAM)");

        // ─── VERIFICACIÓN DE PERSISTENCIA ────────────────────────────────────────
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│              VERIFICACIÓN DE PERSISTENCIA               │");
        System.out.println("└─────────────────────────────────────────────────────────┘");

        boolean enArchivo = servicioArchivo.existeEntidad(9999);
        boolean enMemoria = servicioMemoria.existeEntidad(9999);

        System.out.println("► ¿El dato demo (ID=9999) está en el ARCHIVO?   " +
                           (enArchivo ? "✓ SÍ (persistió en disco)" : "✗ NO"));
        System.out.println("► ¿El dato demo (ID=9999) está en ARRAYLIST?   " +
                           (enMemoria ? "✓ SÍ (solo en RAM)" : "✗ NO"));

        // ─── CONCLUSIÓN PEDAGÓGICA ───────────────────────────────────────────────
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│                    CONCLUSIÓN                           │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  ARRAYLIST (en memoria RAM):                             ");
        System.out.println("  + Más rápido: solo accede a la RAM del computador       ");
        System.out.println("  + Simple: no requiere leer/escribir archivos            ");
        System.out.println("  - VOLÁTIL: al cerrar el programa, los datos desaparecen ");
        System.out.println("  - No compartible: solo existe en esta ejecución del pgm ");
        System.out.println();
        System.out.println("  ARCHIVO DE TEXTO (.txt):                                ");
        System.out.println("  + PERMANENTE: los datos sobreviven al cerrar el programa");
        System.out.println("  + Compartible: otros programas pueden leer el archivo   ");
        System.out.println("  - Más lento: requiere operaciones de I/O al disco       ");
        System.out.println("  - Más complejo: hay que parsear el texto a objetos Java ");
        System.out.println();
        System.out.println("  En producción: se usa una BASE DE DATOS (MySQL, etc.)   ");
        System.out.println("  que combina lo mejor de ambos: velocidad Y persistencia.");
        System.out.println();

        // Limpieza: eliminar el dato de prueba del archivo para no contaminarlo
        servicioArchivo.deleteData(estudianteDemo);
        System.out.println("  [Demo completada - dato de prueba eliminado del archivo]");
    }

    // ─── Métodos auxiliares ───────────────────────────────────────────────────

    private static void imprimirEncabezado() {
        System.out.println("\n");
        System.out.println("═".repeat(61));
        System.out.println("    DEMO EDUCATIVA: ArrayList en Memoria vs Archivo .txt");
        System.out.println("═".repeat(61));
        System.out.println();
        System.out.println("Esta demo muestra la diferencia fundamental entre:");
        System.out.println("  • Almacenamiento DINÁMICO: ArrayList (RAM, volátil)");
        System.out.println("  • Almacenamiento PERMANENTE: Archivo .txt (disco, persistente)");
        System.out.println();
        System.out.println("Ambos modos usan el MISMO EstudianteServicio con distintos");
        System.out.println("constructores — esto demuestra la Sobrecarga de Constructores.");
        System.out.println("═".repeat(61));
    }
}
