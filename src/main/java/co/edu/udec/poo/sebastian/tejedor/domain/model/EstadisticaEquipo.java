
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EstadisticaEquipo {

    private int posesion;
    private int tirosTotales;
    private int tirosAlArco;
    private int faltas;
    private int tirosDeEsquina;
    private int goles;

    private Equipo equipo;
    private Partido partido;

    public EstadisticaEquipo(int posesion, int tirosTotales,
                             int tirosAlArco, int faltas,
                             int tirosDeEsquina, int goles,
                             Equipo equipo, Partido partido) {

        if (posesion < 0 || posesion > 100
                || tirosTotales < 0 || tirosAlArco < 0
                || faltas < 0 || tirosDeEsquina < 0 || goles < 0) {
            throw new IllegalArgumentException(
                    "Las estadisticas deben tener valores validos.");
        }

        if (equipo == null || partido == null) {
            throw new IllegalArgumentException(
                    "El equipo y el partido son obligatorios.");
        }

        this.posesion = posesion;
        this.tirosTotales = tirosTotales;
        this.tirosAlArco = tirosAlArco;
        this.faltas = faltas;
        this.tirosDeEsquina = tirosDeEsquina;
        this.goles = goles;
        this.equipo = equipo;
        this.partido = partido;
    }

    public void registrarGol() {
        goles++;
    }

    public String consultarEstadisticas() {
        return "Equipo: " + equipo.getNombre()
                + "\nPartido: " + partido.consultarResultado()
                + "\nPosesion: " + posesion + "%"
                + "\nTiros totales: " + tirosTotales
                + "\nTiros al arco: " + tirosAlArco
                + "\nFaltas: " + faltas
                + "\nTiros de esquina: " + tirosDeEsquina
                + "\nGoles: " + goles;
    }

    public int getPosesion() {
        return posesion;
    }

    public int getTirosTotales() {
        return tirosTotales;
    }

    public int getTirosAlArco() {
        return tirosAlArco;
    }

    public int getFaltas() {
        return faltas;
    }

    public int getTirosDeEsquina() {
        return tirosDeEsquina;
    }

    public int getGoles() {
        return goles;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Partido getPartido() {
        return partido;
    }
}
