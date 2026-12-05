
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Sancion {

    private String tipo;
    private String motivo;
    private String fecha;
    private int partidosSuspendidos;
    private String estado;

    private Jugador jugador;
    private Partido partido;

    public Sancion(String tipo, String motivo, String fecha,
                   int partidosSuspendidos, String estado,
                   Jugador jugador, Partido partido) {

        if (tipo == null || tipo.isBlank()
                || motivo == null || motivo.isBlank()
                || fecha == null || fecha.isBlank()
                || estado == null || estado.isBlank()
                || partidosSuspendidos < 0) {
            throw new IllegalArgumentException(
                    "Los datos de la sancion deben ser validos.");
        }

        if (jugador == null || partido == null) {
            throw new IllegalArgumentException(
                    "El jugador y el partido son obligatorios.");
        }

        this.tipo = tipo;
        this.motivo = motivo;
        this.fecha = fecha;
        this.partidosSuspendidos = partidosSuspendidos;
        this.estado = estado;
        this.jugador = jugador;
        this.partido = partido;
    }

    public void aplicarSancion() {
        this.estado = "Activa";
    }

    public void finalizarSancion() {
        this.estado = "Finalizada";
    }

    public String consultarInformacion() {
        return "Jugador: " + jugador.getNombre()
                + "\nPartido: " + partido.consultarResultado()
                + "\nTipo de sancion: " + tipo
                + "\nMotivo: " + motivo
                + "\nFecha: " + fecha
                + "\nPartidos suspendidos: " + partidosSuspendidos
                + "\nEstado: " + estado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public int getPartidosSuspendidos() {
        return partidosSuspendidos;
    }

    public String getEstado() {
        return estado;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Partido getPartido() {
        return partido;
    }
}
