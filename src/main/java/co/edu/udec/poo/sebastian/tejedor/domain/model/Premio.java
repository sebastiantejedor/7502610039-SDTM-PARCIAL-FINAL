
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Premio {

    private String nombre;
    private String categoria;
    private String descripcion;
    private String fechaEntrega;
    private String estado;

    public Premio(String nombre, String categoria, String descripcion,
                  String fechaEntrega, String estado) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
    }

    public void entregarPremio() {
        this.estado = "Entregado";
    }

    public String consultarInformacion() {
        return "Premio: " + nombre
                + "\nCategoria: " + categoria
                + "\nDescripcion: " + descripcion
                + "\nFecha de entrega: " + fechaEntrega
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }
}
