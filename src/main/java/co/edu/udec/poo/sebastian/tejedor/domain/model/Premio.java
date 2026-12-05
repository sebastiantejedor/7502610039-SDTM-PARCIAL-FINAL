
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Premio {

    private String nombre;
    private String categoria;
    private String descripcion;
    private String fechaEntrega;
    private String estado;

    private Jugador jugador;
    private Equipo equipo;

    public Premio(String nombre, String categoria, String descripcion,
                  String fechaEntrega, String estado,
                  Jugador jugador, Equipo equipo) {

        if (nombre == null || nombre.isBlank()
                || categoria == null || categoria.isBlank()
                || descripcion == null || descripcion.isBlank()
                || fechaEntrega == null || fechaEntrega.isBlank()
                || estado == null || estado.isBlank()) {
            throw new IllegalArgumentException(
                    "Los datos del premio deben ser validos.");
        }

        if (jugador == null && equipo == null) {
            throw new IllegalArgumentException(
                    "El premio debe estar asociado a un jugador o equipo.");
        }

        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
        this.jugador = jugador;
        this.equipo = equipo;
    }

    public void entregarPremio() {
        this.estado = "Entregado";
    }

    public String consultarInformacion() {
        return "Premio: " + nombre
                + "\nCategoria: " + categoria
                + "\nDescripcion: " + descripcion
                + "\nFecha de entrega: " + fechaEntrega
                + "\nJugador: " + (jugador != null ? jugador.getNombre() : "No aplica")
                + "\nEquipo: " + (equipo != null ? equipo.getNombre() : "No aplica")
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Equipo getEquipo() {
        return equipo;
    }
}
