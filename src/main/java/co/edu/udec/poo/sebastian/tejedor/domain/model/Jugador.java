
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Jugador extends Persona {

    private int numeroCamiseta;
    private String posicion;
    private String estado;

    public Jugador(String nombre, String identificacion,
                   int edad, String telefono, String correo,
                   int numeroCamiseta, String posicion, String estado) {

        super(nombre, identificacion, edad, telefono, correo);

        this.numeroCamiseta = numeroCamiseta;
        this.posicion = posicion;
        this.estado = estado;
    }

    public void actualizarPosicion(String nuevaPosicion) {
        if (nuevaPosicion == null || nuevaPosicion.isBlank()) {
            throw new IllegalArgumentException("La posicion no puede estar vacia.");
        }

        this.posicion = nuevaPosicion.trim();
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacio.");
        }

        this.estado = nuevoEstado.trim();
    }

    @Override
    public String consultarInformacion() {
        return super.consultarInformacion()
                + "\nNumero de camiseta: " + numeroCamiseta
                + "\nPosicion: " + posicion
                + "\nEstado: " + estado;
    }

    public int getNumeroCamiseta() {
        return numeroCamiseta;
    }

    public String getPosicion() {
        return posicion;
    }

    public String getEstado() {
        return estado;
    }
}
