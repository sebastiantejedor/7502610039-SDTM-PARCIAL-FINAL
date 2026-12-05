
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Rol {

    private String nombre;
    private String descripcion;
    private String nivelResponsabilidad;
    private String estado;
    private List<Funcion> funciones;

    public Rol(String nombre, String descripcion,
               String nivelResponsabilidad, String estado) {

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivelResponsabilidad = nivelResponsabilidad;
        this.estado = estado;
        this.funciones = new ArrayList<>();
    }

    public void agregarFuncion(Funcion funcion) {
        if (funcion == null) {
            throw new IllegalArgumentException("La funcion no puede ser nula.");
        }

        if (funcion.getRol() != this) {
            throw new IllegalArgumentException(
                    "La funcion pertenece a otro rol."
            );
        }

        if (!funciones.contains(funcion)) {
            funciones.add(funcion);
        }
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
                + "\nEstado: " + estado
                + "\nCantidad de funciones: " + funciones.size();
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

    public List<Funcion> getFunciones() {
        return new ArrayList<>(funciones);
    }
}
