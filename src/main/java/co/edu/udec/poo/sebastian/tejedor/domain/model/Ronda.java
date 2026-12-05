
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Ronda {

    private String nombre;
    private int numero;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    private List<Partido> partidos;

    public Ronda(String nombre, int numero, String fechaInicio,
                 String fechaFin, String estado) {

        this.nombre = nombre;
        this.numero = numero;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;

        this.partidos = new ArrayList<>();
    }

    public void iniciarRonda() {
        this.estado = "En curso";
    }

    public void finalizarRonda() {
        this.estado = "Finalizada";
    }

    public void agregarPartido(Partido partido) {
        if (partido == null) {
            throw new IllegalArgumentException(
                    "El partido no puede ser nulo."
            );
        }

        if (!partidos.contains(partido)) {
            partidos.add(partido);

            if (partido.getRonda() != this) {
                partido.asignarRonda(this);
            }
        }
    }

    public List<Partido> consultarPartidos() {
        return List.copyOf(partidos);
    }

    public String consultarInformacion() {
        return "Ronda: " + nombre
                + "\nNumero: " + numero
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado
                + "\nCantidad de partidos: " + partidos.size();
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
