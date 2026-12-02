
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Entrada {

    private String codigo;
    private String localidad;
    private double precio;
    private String fechaCompra;
    private String estado;

    public Entrada(String codigo, String localidad, double precio,
                   String fechaCompra, String estado) {
        this.codigo = codigo;
        this.localidad = localidad;
        this.precio = precio;
        this.fechaCompra = fechaCompra;
        this.estado = estado;
    }

    public void venderEntrada() {
        this.estado = "Vendida";
    }

    public void cancelarEntrada() {
        this.estado = "Cancelada";
    }

    public String consultarInformacion() {
        return "Codigo: " + codigo
                + "\nLocalidad: " + localidad
                + "\nPrecio: " + precio
                + "\nFecha de compra: " + fechaCompra
                + "\nEstado: " + estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getLocalidad() {
        return localidad;
    }

    public double getPrecio() {
        return precio;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public String getEstado() {
        return estado;
    }
}
