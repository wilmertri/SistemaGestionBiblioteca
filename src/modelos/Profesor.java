package modelos;

public class Profesor extends Usuario{
    private String departamento;
    private String especialidad;

    public Profesor(int id, String nombreCompleto, String telefono,
                    String email, String departamento, String especialidad) {
        super(id, nombreCompleto, telefono, email);
        this.departamento = departamento;
        this.especialidad = especialidad;
        this.maxLibros = 5;
        this.diasMaximoPrestamo = 15;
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
        return "modelos.Profesor";
    }

    public String getDepartamento() {
        return this.departamento;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }
}
