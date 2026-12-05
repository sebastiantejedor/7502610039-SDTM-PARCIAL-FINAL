
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class ClasificacionEquipo {

    private int posicion;
    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;
    private int puntos;
    private int golesFavor;
    private int golesContra;

    private Equipo equipo;
    private Campeonato campeonato;

    public ClasificacionEquipo(int posicion, int partidosJugados,
                               int partidosGanados, int partidosEmpatados,
                               int partidosPerdidos, int puntos,
                               int golesFavor, int golesContra,
                               Equipo equipo, Campeonato campeonato) {

        if (posicion < 1 || partidosJugados < 0
                || partidosGanados < 0 || partidosEmpatados < 0
                || partidosPerdidos < 0 || puntos < 0
                || golesFavor < 0 || golesContra < 0) {
            throw new IllegalArgumentException(
                    "Los valores de la clasificacion deben ser validos.");
        }

        if (equipo == null || campeonato == null) {
            throw new IllegalArgumentException(
                    "El equipo y el campeonato son obligatorios.");
        }

        this.posicion = posicion;
        this.partidosJugados = partidosJugados;
        this.partidosGanados = partidosGanados;
        this.partidosEmpatados = partidosEmpatados;
        this.partidosPerdidos = partidosPerdidos;
        this.puntos = puntos;
        this.golesFavor = golesFavor;
        this.golesContra = golesContra;
        this.equipo = equipo;
        this.campeonato = campeonato;
    }

    public void registrarVictoria() {
        partidosJugados++;
        partidosGanados++;
        puntos += 3;
    }

    public void registrarEmpate() {
        partidosJugados++;
        partidosEmpatados++;
        puntos++;
    }

    public void registrarDerrota() {
        partidosJugados++;
        partidosPerdidos++;
    }

    public int calcularDiferenciaGoles() {
        return golesFavor - golesContra;
    }

    public String consultarClasificacion() {
        return "Equipo: " + equipo.getNombre()
                + "\nPosicion: " + posicion
                + "\nPartidos jugados: " + partidosJugados
                + "\nPartidos ganados: " + partidosGanados
                + "\nPartidos empatados: " + partidosEmpatados
                + "\nPartidos perdidos: " + partidosPerdidos
                + "\nPuntos: " + puntos
                + "\nGoles a favor: " + golesFavor
                + "\nGoles en contra: " + golesContra
                + "\nDiferencia de goles: " + calcularDiferenciaGoles();
    }

    public int getPosicion() {
        return posicion;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public int getPartidosGanados() {
        return partidosGanados;
    }

    public int getPartidosEmpatados() {
        return partidosEmpatados;
    }

    public int getPartidosPerdidos() {
        return partidosPerdidos;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getGolesFavor() {
        return golesFavor;
    }

    public int getGolesContra() {
        return golesContra;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }
}
