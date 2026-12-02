
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDate;

public class Campeonato {

    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;

    public Campeonato(String nombre, LocalDate fechaInicio,
                      LocalDate fechaFin, String estado) {

        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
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
}
