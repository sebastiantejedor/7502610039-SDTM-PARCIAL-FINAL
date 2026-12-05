
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Campeonato {

    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;

    private Liga liga;
    private List<Inscripcion> inscripciones;
    private List<Ronda> rondas;

    public Campeonato(String nombre, LocalDate fechaInicio,
                      LocalDate fechaFin, String estado) {

        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;

        this.inscripciones = new ArrayList<>();
        this.rondas = new ArrayList<>();
    }

    public void asignarLiga(Liga liga) {
        if (liga == null) {
            throw new IllegalArgumentException("La liga no puede ser nula.");
        }

        this.liga = liga;
    }

    public void inscribirEquipo(Inscripcion inscripcion) {
        if (inscripcion == null) {
            throw new IllegalArgumentException("La inscripcion no puede ser nula.");
        }

        if (inscripcion.getCampeonato() != this) {
            throw new IllegalArgumentException(
                    "La inscripcion pertenece a otro campeonato."
            );
        }

        if (!inscripciones.contains(inscripcion)) {
            inscripciones.add(inscripcion);
        }
    }

    public void crearRonda(Ronda ronda) {
        if (ronda == null) {
            throw new IllegalArgumentException("La ronda no puede ser nula.");
        }

        rondas.add(ronda);
    }

    public List<Equipo> consultarEquiposInscritos() {
        List<Equipo> equipos = new ArrayList<>();

        for (Inscripcion inscripcion : inscripciones) {
            Equipo equipo = inscripcion.getEquipo();

            if (!equipos.contains(equipo)) {
                equipos.add(equipo);
            }
        }

        return List.copyOf(equipos);
    }

    public void finalizarCampeonato() {
        this.estado = "Finalizado";
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacio."
            );
        }

        this.estado = nuevoEstado.trim();
    }

    public String consultarInformacion() {
        return "Campeonato: " + nombre
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public Liga getLiga() {
        return liga;
    }

    public List<Inscripcion> getInscripciones() {
        return List.copyOf(inscripciones);
    }

    public List<Ronda> getRondas() {
        return List.copyOf(rondas);
    }
}
