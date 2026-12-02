
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EstadisticaEquipo {

    private int posesion;
    private int tirosTotales;
    private int tirosAlArco;
    private int faltas;
    private int tirosDeEsquina;
    private int goles;

    public EstadisticaEquipo(int posesion, int tirosTotales,
                             int tirosAlArco, int faltas,
                             int tirosDeEsquina, int goles) {
        this.posesion = posesion;
        this.tirosTotales = tirosTotales;
        this.tirosAlArco = tirosAlArco;
        this.faltas = faltas;
        this.tirosDeEsquina = tirosDeEsquina;
        this.goles = goles;
    }

    public void registrarGol() {
        goles++;
    }

    public String consultarEstadisticas() {
        return "Posesion: " + posesion + "%"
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
}
