
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Liga {

    private String nombre;
    private String ambito;
    private String descripcion;

    private List<Campeonato> campeonatos;

    public Liga(String nombre, String ambito, String descripcion) {
        this.nombre = nombre;
        this.ambito = ambito;
        this.descripcion = descripcion;

        this.campeonatos = new ArrayList<>();
    }

    public void agregarCampeonato(Campeonato campeonato) {
        if (campeonato == null) {
            throw new IllegalArgumentException(
                    "El campeonato no puede ser nulo."
            );
        }

        if (!campeonatos.contains(campeonato)) {
            campeonatos.add(campeonato);
        }

        if (campeonato.getLiga() != this) {
            campeonato.asignarLiga(this);
        }
    }

    public List<Campeonato> consultarCampeonatos() {
        return List.copyOf(campeonatos);
    }

    public String consultarInformacion() {
        return "Liga: " + nombre
                + "\nAmbito: " + ambito
                + "\nDescripcion: " + descripcion;
    }

    public void actualizarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La descripcion no puede estar vacia."
            );
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public void actualizarDatos(String nuevoNombre, String nuevoAmbito,
                                String nuevaDescripcion) {
        this.nombre = nuevoNombre;
        this.ambito = nuevoAmbito;
        this.descripcion = nuevaDescripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAmbito() {
        return ambito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public List<Campeonato> getCampeonatos() {
        return List.copyOf(campeonatos);
    }
}
