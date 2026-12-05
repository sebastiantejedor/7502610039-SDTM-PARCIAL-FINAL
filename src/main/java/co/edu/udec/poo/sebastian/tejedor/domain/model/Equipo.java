
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Equipo {

    private String nombre;
    private String pais;
    private String estado;

    private List<Jugador> jugadores;
    private DirectorTecnico directorTecnico;
    private List<PersonalLogistico> personalLogistico;

    public Equipo(String nombre, String pais, String estado) {
        this.nombre = nombre;
        this.pais = pais;
        this.estado = estado;

        this.jugadores = new ArrayList<>();
        this.personalLogistico = new ArrayList<>();
    }

    public void agregarJugador(Jugador jugador) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo.");
        }

        jugadores.add(jugador);
    }

    public void asignarEntrenador(DirectorTecnico directorTecnico) {
        if (directorTecnico == null) {
            throw new IllegalArgumentException("El director tecnico no puede ser nulo.");
        }

        this.directorTecnico = directorTecnico;
    }

    public void agregarPersonalLogistico(PersonalLogistico personal) {
        if (personal == null) {
            throw new IllegalArgumentException("El personal no puede ser nulo.");
        }

        personalLogistico.add(personal);
    }

    public List<Jugador> listarJugadores() {
        return List.copyOf(jugadores);
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public String getEstado() {
        return estado;
    }

    public DirectorTecnico getDirectorTecnico() {
        return directorTecnico;
    }

    public List<PersonalLogistico> getPersonalLogistico() {
        return List.copyOf(personalLogistico);
    }
}
