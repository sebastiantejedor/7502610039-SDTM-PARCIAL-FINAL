
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Lesion {

    private String tipo;
    private String descripcion;
    private String fecha;
    private int diasRecuperacion;
    private String estado;

    public Lesion(String tipo, String descripcion, String fecha,
                  int diasRecuperacion, String estado) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.diasRecuperacion = diasRecuperacion;
        this.estado = estado;
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacio.");
        }

        this.estado = nuevoEstado.trim();
    }

    public void finalizarRecuperacion() {
        this.estado = "Recuperado";
    }

    public String consultarInformacion() {
        return "Tipo de lesion: " + tipo
                + "\nDescripcion: " + descripcion
                + "\nFecha: " + fecha
                + "\nDias de recuperacion: " + diasRecuperacion
                + "\nEstado: " + estado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public int getDiasRecuperacion() {
        return diasRecuperacion;
    }

    public String getEstado() {
        return estado;
    }
}
