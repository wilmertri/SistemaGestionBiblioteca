package modelos;

public abstract class Usuario {

    protected int id;
    protected String nombre;
    protected String telefono;
    protected String email;
    protected int maxLibros;
    protected int diasMaximoPrestamo;

    public Usuario(int id, String nombre, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // Métodos abstractos
    public abstract int getMaxLibros();
    public abstract int getDiasMaximoPrestamo();
    public abstract String getTipoUsuario();

    // Getters
    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getEmail() {
        return this.email;
    }
}
