
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDate;

public class Inscripcion {

    private LocalDate fechaInscripcion;
    private String estado;
    private String numeroRegistro;

    private Campeonato campeonato;
    private Equipo equipo;

    public Inscripcion(LocalDate fechaInscripcion, String estado,
                       String numeroRegistro, Campeonato campeonato,
                       Equipo equipo) {

        if (campeonato == null || equipo == null) {
            throw new IllegalArgumentException(
                    "El campeonato y el equipo son obligatorios."
            );
        }

        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
        this.numeroRegistro = numeroRegistro;
        this.campeonato = campeonato;
        this.equipo = equipo;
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
                + "\nEstado: " + estado
                + "\nEquipo: " + equipo.getNombre()
                + "\nCampeonato: " + campeonato.getNombre();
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

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public Equipo getEquipo() {
        return equipo;
    }
}
