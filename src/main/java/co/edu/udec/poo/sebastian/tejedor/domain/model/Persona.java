package co.edu.udec.poo.sebastian.tejedor.domain.model;

public abstract class Persona {

    private String nombre;
    private String identificacion;
    private int edad;
    private String telefono;
    private String correo;

    public Persona(String nombre, String identificacion,
                   int edad, String telefono, String correo) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String consultarInformacion() {
        return "Nombre: " + nombre
                + "\nIdentificacion: " + identificacion
                + "\nEdad: " + edad
                + "\nTelefono: " + telefono
                + "\nCorreo: " + correo;
    }

    public void actualizarTelefono(String nuevoTelefono) {
        if (nuevoTelefono == null || nuevoTelefono.isBlank()) {
            throw new IllegalArgumentException("El telefono no puede estar vacio.");
        }

        this.telefono = nuevoTelefono.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }
}

