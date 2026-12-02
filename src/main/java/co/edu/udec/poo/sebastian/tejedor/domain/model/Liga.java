
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Liga {

    private String nombre;
    private String ambito;
    private String descripcion;

    public Liga(String nombre, String ambito, String descripcion) {
        this.nombre = nombre;
        this.ambito = ambito;
        this.descripcion = descripcion;
    }

    public String consultarInformacion() {
        return "Liga: " + nombre
                + "\nAmbito: " + ambito
                + "\nDescripcion: " + descripcion;
    }

    public void actualizarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La descripcion no puede estar vacia."
            );
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getAmbito() {
        return ambito;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
