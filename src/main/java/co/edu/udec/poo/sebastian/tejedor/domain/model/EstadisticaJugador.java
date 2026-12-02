
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EstadisticaJugador {

    private int goles;
    private int asistencias;
    private int tarjetasAmarillas;
    private int tarjetasRojas;
    private int minutosJugados;
    private int tirosAlArco;

    public EstadisticaJugador(int goles, int asistencias,
                              int tarjetasAmarillas, int tarjetasRojas,
                              int minutosJugados, int tirosAlArco) {
        this.goles = goles;
        this.asistencias = asistencias;
        this.tarjetasAmarillas = tarjetasAmarillas;
        this.tarjetasRojas = tarjetasRojas;
        this.minutosJugados = minutosJugados;
        this.tirosAlArco = tirosAlArco;
    }

    public void registrarGol() {
        goles++;
    }

    public void registrarAsistencia() {
        asistencias++;
    }

    public void registrarTarjetaAmarilla() {
        tarjetasAmarillas++;
    }

    public void registrarTarjetaRoja() {
        tarjetasRojas++;
    }

    public String consultarEstadisticas() {
        return "Goles: " + goles
                + "\nAsistencias: " + asistencias
                + "\nTarjetas amarillas: " + tarjetasAmarillas
                + "\nTarjetas rojas: " + tarjetasRojas
                + "\nMinutos jugados: " + minutosJugados
                + "\nTiros al arco: " + tirosAlArco;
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

    public int getTirosAlArco() {
        return tirosAlArco;
    }
}
