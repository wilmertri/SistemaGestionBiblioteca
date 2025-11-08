package modelos;

public class Estudiante extends Usuario{

    private String programa;
    private int semestre;

    public Estudiante(int id, String nombre, String telefono,
                      String email, String programa, int semestre) {
        super(id, nombre, telefono, email);
        this.programa = programa;
        this.semestre = semestre;
        this.maxLibros = 3;
        this.diasMaximoPrestamo = 7;
    }

    @Override
    public int getMaxLibros() {
        return maxLibros;
    }

    @Override
    public int getDiasMaximoPrestamo() {
        return diasMaximoPrestamo;
    }

    @Override
    public String getTipoUsuario() {
        return "modelos.Estudiante";
    }

    public String getPrograma() {
        return this.programa;
    }
    public int getSemestre() {
        return this.semestre;
    }
}
