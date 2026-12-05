package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EstadisticaJugador {

    private int goles;
    private int asistencias;
    private int tarjetasAmarillas;
    private int tarjetasRojas;
    private int minutosJugados;

    private Jugador jugador;
    private Partido partido;

    public EstadisticaJugador(int goles, int asistencias,
                              int tarjetasAmarillas, int tarjetasRojas,
                              int minutosJugados, Jugador jugador,
                              Partido partido) {

        if (goles < 0 || asistencias < 0 || tarjetasAmarillas < 0
                || tarjetasRojas < 0 || minutosJugados < 0) {
            throw new IllegalArgumentException(
                    "Las estadisticas no pueden tener valores negativos."
            );
        }

        if (jugador == null || partido == null) {
            throw new IllegalArgumentException(
                    "El jugador y el partido son obligatorios."
            );
        }

        this.goles = goles;
        this.asistencias = asistencias;
        this.tarjetasAmarillas = tarjetasAmarillas;
        this.tarjetasRojas = tarjetasRojas;
        this.minutosJugados = minutosJugados;
        this.jugador = jugador;
        this.partido = partido;
    }

    public String consultarInformacion() {
        return "Jugador: " + jugador.getNombre()
                + "\nPartido: " + partido.consultarResultado()
                + "\nGoles: " + goles
                + "\nAsistencias: " + asistencias
                + "\nTarjetas amarillas: " + tarjetasAmarillas
                + "\nTarjetas rojas: " + tarjetasRojas
                + "\nMinutos jugados: " + minutosJugados;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Partido getPartido() {
        return partido;
    }

    public int getGoles() {
        return goles;
    }

    public int getAsistencias() {
        return asistencias;
    }

    public int getTarjetasAmarillas() {
        return tarjetasAmarillas;
    }

    public int getTarjetasRojas() {
        return tarjetasRojas;
    }

    public int getMinutosJugados() {
        return minutosJugados;
    }
}