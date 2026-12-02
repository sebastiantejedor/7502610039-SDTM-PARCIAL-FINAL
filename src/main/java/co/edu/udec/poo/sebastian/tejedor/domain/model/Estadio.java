
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Estadio {

    private String nombre;
    private String pais;
    private String ciudad;
    private String direccion;
    private int capacidadMaxima;
    private String descripcion;
    private String estado;

    public Estadio(String nombre, String pais, String ciudad,
                   String direccion, int capacidadMaxima,
                   String descripcion, String estado) {

        this.nombre = nombre;
        this.pais = pais;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.capacidadMaxima = capacidadMaxima;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public boolean consultarDisponibilidad() {
        return "Disponible".equalsIgnoreCase(estado);
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacio."
            );
        }

        this.estado = nuevoEstado.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }
}
