
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Funcion {

    private String nombre;
    private String descripcion;
    private String areaResponsable;
    private String estado;
    private Rol rol;

    public Funcion(String nombre, String descripcion,
                   String areaResponsable, String estado, Rol rol) {

        if (rol == null) {
            throw new IllegalArgumentException("La funcion debe pertenecer a un rol.");
        }

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.areaResponsable = areaResponsable;
        this.estado = estado;
        this.rol = rol;
    }

    public void completarFuncion() {
        this.estado = "Completada";
    }

    public void actualizarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion no puede estar vacia.");
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public String consultarInformacion() {
        return "Funcion: " + nombre
                + "\nDescripcion: " + descripcion
                + "\nArea responsable: " + areaResponsable
                + "\nEstado: " + estado
                + "\nRol: " + rol.getNombre();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getAreaResponsable() {
        return areaResponsable;
    }

    public String getEstado() {
        return estado;
    }

    public Rol getRol() {
        return rol;
    }
}
