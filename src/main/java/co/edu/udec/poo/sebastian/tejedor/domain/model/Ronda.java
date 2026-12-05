
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Ronda {

    private int numero;
    private String nombre;
    private String tipo;
    private String estado;

    private Campeonato campeonato;
    private List<Partido> partidos;
    private List<ClasificacionEquipo> clasificaciones;

    public Ronda(int numero, String nombre, String tipo, String estado) {

        this.numero = numero;
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;

        this.partidos = new ArrayList<>();
        this.clasificaciones = new ArrayList<>();
    }

    public void asignarCampeonato(Campeonato campeonato) {
        if (campeonato == null) {
            throw new IllegalArgumentException(
                    "El campeonato no puede ser nulo."
            );
        }

        this.campeonato = campeonato;
    }

    public void agregarPartido(Partido partido) {
        if (partido == null) {
            throw new IllegalArgumentException(
                    "El partido no puede ser nulo."
            );
        }

        if (!partidos.contains(partido)) {
            partidos.add(partido);
        }
    }

    public void registrarClasificacion(ClasificacionEquipo clasificacion) {
        if (clasificacion == null) {
            throw new IllegalArgumentException(
                    "La clasificacion no puede ser nula."
            );
        }

        if (!clasificaciones.contains(clasificacion)) {
            clasificaciones.add(clasificacion);
        }
    }

    public void programarPartidos() {
        this.estado = "Programada";
    }

    public List<Partido> consultarPartidos() {
        return List.copyOf(partidos);
    }

    public List<ClasificacionEquipo> determinarClasificados() {
        return List.copyOf(clasificaciones);
    }

    public int getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public List<ClasificacionEquipo> getClasificaciones() {
        return List.copyOf(clasificaciones);
    }
}
