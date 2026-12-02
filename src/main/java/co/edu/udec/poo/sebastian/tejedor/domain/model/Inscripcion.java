
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDate;

public class Inscripcion {

    private LocalDate fechaInscripcion;
    private String estado;
    private String numeroRegistro;

    public Inscripcion(LocalDate fechaInscripcion, String estado,
                       String numeroRegistro) {

        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
        this.numeroRegistro = numeroRegistro;
    }

    public void registrarInscripcion() {
        this.estado = "Pendiente";
    }

    public void aprobarInscripcion() {
        this.estado = "Aprobada";
    }

    public void cancelarInscripcion() {
        this.estado = "Cancelada";
    }

    public String consultarInformacion() {
        return "Numero de registro: " + numeroRegistro
                + "\nFecha de inscripcion: " + fechaInscripcion
                + "\nEstado: " + estado;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getNumeroRegistro() {
        return numeroRegistro;
    }
}
