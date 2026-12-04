
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Rol {

    private String nombre;
    private String descripcion;
    private String nivelResponsabilidad;
    private String estado;

    public Rol(String nombre, String descripcion,
               String nivelResponsabilidad, String estado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivelResponsabilidad = nivelResponsabilidad;
        this.estado = estado;
    }

    public void activarRol() {
        this.estado = "Activo";
    }

    public void desactivarRol() {
        this.estado = "Inactivo";
    }

    public String consultarInformacion() {
        return "Rol: " + nombre
                + "\nDescripcion: " + descripcion
                + "\nNivel de responsabilidad: " + nivelResponsabilidad
                + "\nEstado: " + estado;
    }

    public String consultarRol() {
        return "Nombre del rol: " + nombre
                + "\nDescripcion: " + descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNivelResponsabilidad() {
        return nivelResponsabilidad;
    }

    public String getEstado() {
        return estado;
    }
}
