
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Ronda {

    private String nombre;
    private int numero;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    public Ronda(String nombre, int numero, String fechaInicio,
                 String fechaFin, String estado) {
        this.nombre = nombre;
        this.numero = numero;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public void iniciarRonda() {
        this.estado = "En curso";
    }

    public void finalizarRonda() {
        this.estado = "Finalizada";
    }

    public String consultarInformacion() {
        return "Ronda: " + nombre
                + "\nNumero: " + numero
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getEstado() {
        return estado;
    }
}
