package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Aficionado extends Persona {

    private String preferenciaEquipo;
    private LocalDate fechaRegistro;

    private List<Entrada> entradas;
    private List<RespuestaEncuesta> respuestas;

    public Aficionado(String identificacion, String nombre,
                      String apellido, int edad,
                      String correo, String telefono,
                      String preferenciaEquipo) {

        super(identificacion, nombre, apellido, edad, correo, telefono);

        this.preferenciaEquipo = preferenciaEquipo;
        this.fechaRegistro = LocalDate.now();

        this.entradas = new ArrayList<>();
        this.respuestas = new ArrayList<>();
    }

    public void comprarEntrada(Entrada entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("La entrada no puede ser nula.");
        }

        entradas.add(entrada);
    }

    public void participarEncuesta(RespuestaEncuesta respuesta) {
        if (respuesta == null) {
            throw new IllegalArgumentException("La respuesta no puede ser nula.");
        }

        respuestas.add(respuesta);
    }

    public List<Entrada> consultarEntradas() {
        return List.copyOf(entradas);
    }

    public String getPreferenciaEquipo() {
        return preferenciaEquipo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public List<RespuestaEncuesta> getRespuestas() {
        return List.copyOf(respuestas);
    }
}
