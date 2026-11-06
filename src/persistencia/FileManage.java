package persistencia;

import java.io.*;
import java.util.ArrayList;

/**
 * OOP: FileManage — gestión de operaciones de I/O sobre archivos de texto.
 *
 * Esta clase encapsula TODAS las operaciones de lectura y escritura sobre archivos.
 * Los repositorios no manipulan archivos directamente — siempre delegan a FileManage.
 *
 * ENCAPSULACIÓN: el atributo nameFile es privado. Nadie fuera de esta clase
 * sabe cómo se construye la ruta del archivo — solo saben que pueden llamar
 * a getDataOfFile(), writeFile(), etc.
 *
 * SEPARACIÓN DE RESPONSABILIDADES: FileManage solo sabe leer y escribir líneas
 * de texto. No sabe nada de Estudiantes, Profesores, ni ningún modelo de datos.
 * Los repositorios saben convertir modelos a líneas de texto y viceversa.
 *
 * Todos los archivos se almacenan en la carpeta: src/files/
 */
public class FileManage {

    // OOP: Encapsulación — el nombre del archivo es privado
    private String nameFile;

    /**
     * Constructor — define el nombre del archivo que este FileManage va a gestionar.
     *
     * @param nameFile nombre del archivo (ej: "estudiantes.txt")
     */
    public FileManage(String nameFile) {
        this.nameFile = nameFile;
    }

    /**
     * Retorna el objeto File apuntando al archivo en la carpeta src/files/.
     *
     * La ruta relativa "src/files/" funciona cuando el programa se ejecuta
     * desde la raíz del proyecto (comportamiento estándar en IntelliJ IDEA).
     *
     * @return objeto File con la ruta completa al archivo
     */
    public File getFile() {
        return new File("src/files/" + this.nameFile);
    }

    /**
     * Lee todas las líneas del archivo y las retorna como ArrayList de Strings.
     *
     * Cada elemento del ArrayList corresponde a una línea del archivo.
     * Las líneas se leen con BufferedReader, que es eficiente para archivos de texto.
     *
     * @return ArrayList con cada línea del archivo, o null si el archivo no existe
     */
    public ArrayList<String> getDataOfFile() {
        ArrayList<String> lines = null;
        try {
            File file = this.getFile();
            if (file.exists()) {
                lines = new ArrayList<>();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    // Solo agrega líneas no vacías para evitar problemas al parsear
                    if (!line.trim().isEmpty()) {
                        lines.add(line);
                    }
                }
                bufferedReader.close();
            } else {
                System.out.println("El archivo '" + nameFile + "' no existe.");
            }
        } catch (IOException e) {
            e.printStackTrace(System.out);
        }
        return lines;
    }

    /**
     * Agrega una nueva línea al final del archivo (modo append).
     *
     * FileWriter con el segundo parámetro 'true' abre el archivo en modo APPEND:
     * no borra el contenido existente, solo agrega al final.
     *
     * @param newLine línea de texto a agregar al archivo
     */
    public void writeFile(String newLine) {
        try {
            // true = modo append (no sobreescribe, agrega al final)
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.getFile(), true));
            writer.write(newLine);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Reemplaza una línea específica del archivo por otra.
     *
     * Proceso:
     * 1. Lee todas las líneas del archivo
     * 2. Encuentra la línea que coincide con oldLine (búsqueda exacta)
     * 3. La reemplaza por newLine
     * 4. Reescribe todo el archivo con las líneas modificadas
     *
     * Limitación: si hay dos líneas idénticas, solo reemplaza la primera.
     *
     * @param oldLine línea con los datos actuales (se usa para encontrarla en el archivo)
     * @param newLine línea con los datos nuevos que reemplazarán a oldLine
     */
    public void updateFile(String oldLine, String newLine) {
        ArrayList<String> lines = this.getDataOfFile();
        if (lines != null) {
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).equals(oldLine)) {
                    lines.set(i, newLine);
                    this.writeAllLinesInFile(lines);
                    break;
                }
            }
        }
    }

    /**
     * Elimina una línea específica del archivo.
     *
     * Proceso:
     * 1. Lee todas las líneas
     * 2. Encuentra la línea que coincide exactamente
     * 3. La elimina de la lista
     * 4. Reescribe el archivo sin esa línea
     *
     * @param line línea de texto a eliminar del archivo
     */
    public void deleteFile(String line) {
        ArrayList<String> lines = this.getDataOfFile();
        if (lines != null) {
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).equals(line)) {
                    lines.remove(i);
                    this.writeAllLinesInFile(lines);
                    break;
                }
            }
        }
    }

    /**
     * Reescribe el archivo completo con la lista de líneas provista.
     *
     * FileWriter sin el segundo parámetro (o con 'false') abre en modo OVERWRITE:
     * borra el contenido anterior y escribe desde cero.
     *
     * Se usa después de un update o delete para guardar el estado actualizado.
     *
     * @param lines lista de líneas que conformarán el nuevo contenido del archivo
     */
    public void writeAllLinesInFile(ArrayList<String> lines) {
        try {
            // Sin segundo parámetro = modo sobreescritura (borra el archivo y lo reescribe)
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.getFile()));
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
