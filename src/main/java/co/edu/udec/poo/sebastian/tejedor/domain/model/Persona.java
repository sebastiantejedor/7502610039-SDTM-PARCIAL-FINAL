
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public abstract class Persona {

    private String identificacion;
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;
    private String telefono;

    public Persona(String identificacion, String nombre, String apellido,
                   int edad, String correo, String telefono) {

        this.identificacion = identificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Constructor temporal para mantener las subclases actuales funcionando.
    protected Persona(String nombre, String identificacion,
                      int edad, String telefono, String correo) {

        this(identificacion, nombre, "", edad, correo, telefono);
    }

    public String obtenerNombreCompleto() {
        if (apellido == null || apellido.isBlank()) {
            return nombre;
        }

        return nombre + " " + apellido;
    }

    public void actualizarDatos(String nombre, String apellido,
                                int edad, String correo, String telefono) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Metodo temporal mientras actualizamos las subclases.
    public String consultarInformacion() {
        return "Nombre: " + obtenerNombreCompleto()
                + "\nIdentificacion: " + identificacion
                + "\nEdad: " + edad
                + "\nCorreo: " + correo
                + "\nTelefono: " + telefono;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }
}
