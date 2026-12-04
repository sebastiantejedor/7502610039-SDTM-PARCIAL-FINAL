
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Jugador extends Persona {

    private int numeroCamiseta;
    private String posicion;
    private List<EstadisticaJugador> estadisticas;

    public Jugador(String identificacion, String nombre, String apellido,
                   int edad, String correo, String telefono,
                   int numeroCamiseta, String posicion) {

        super(identificacion, nombre, apellido, edad, correo, telefono);

        this.numeroCamiseta = numeroCamiseta;
        this.posicion = posicion;
        this.estadisticas = new ArrayList<>();
    }

    public void registrarEstadistica(EstadisticaJugador estadistica) {
        if (estadistica == null) {
            throw new IllegalArgumentException("La estadistica no puede ser nula.");
        }

        estadisticas.add(estadistica);
    }

    public int getNumeroCamiseta() {
        return numeroCamiseta;
    }

    public String getPosicion() {
        return posicion;
    }

    public List<EstadisticaJugador> getEstadisticas() {
        return List.copyOf(estadisticas);
    }
}
