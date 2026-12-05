
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Partido {

    private LocalDateTime fechaHora;
    private String estado;
    private int golesLocal;
    private int golesVisitante;
    private int espectadores;
    private int minutosSuspension1T;
    private int minutosSuspension2T;
    private String condicionClimatica;
    private String ladoCancha1T;
    private String ladoCancha2T;

    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Estadio estadio;
    private Ronda ronda;

    private List<EventoPartido> eventos;
    private List<RevisionVAR> revisionesVAR;
    private List<DesignacionArbitral> designacionesArbitrales;
    private List<EstadisticaJugador> estadisticasJugadores;

    public Partido(LocalDateTime fechaHora, String estado,
                   Equipo equipoLocal, Equipo equipoVisitante,
                   Estadio estadio) {

        if (fechaHora == null || equipoLocal == null
                || equipoVisitante == null || estadio == null) {
            throw new IllegalArgumentException(
                    "La fecha, los equipos y el estadio son obligatorios."
            );
        }

        if (equipoLocal == equipoVisitante) {
            throw new IllegalArgumentException(
                    "Los equipos local y visitante deben ser diferentes."
            );
        }

        this.fechaHora = fechaHora;
        this.estado = estado;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.estadio = estadio;

        this.golesLocal = 0;
        this.golesVisitante = 0;
        this.espectadores = 0;
        this.minutosSuspension1T = 0;
        this.minutosSuspension2T = 0;

        this.condicionClimatica = "No especificada";
        this.ladoCancha1T = "No definido";
        this.ladoCancha2T = "No definido";

        this.eventos = new ArrayList<>();
        this.revisionesVAR = new ArrayList<>();
        this.designacionesArbitrales = new ArrayList<>();
        this.estadisticasJugadores = new ArrayList<>();
    }

    public void programar() {
        this.estado = "Programado";
    }

    public void programar(LocalDateTime nuevaFechaHora) {
        if (nuevaFechaHora == null) {
            throw new IllegalArgumentException(
                    "La fecha del partido no puede ser nula."
            );
        }

        this.fechaHora = nuevaFechaHora;
        this.estado = "Programado";
    }

    public void iniciar() {
        this.estado = "En curso";
    }

    public void finalizar() {
        this.estado = "Finalizado";
    }

    public void registrarResultado() {
        this.estado = "Resultado registrado";
    }

    public void registrarResultado(int golesLocal, int golesVisitante) {
        if (golesLocal < 0 || golesVisitante < 0) {
            throw new IllegalArgumentException(
                    "Los goles no pueden ser negativos."
            );
        }

        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;

        registrarResultado();
    }

    public void asignarRonda(Ronda ronda) {
        if (ronda == null) {
            throw new IllegalArgumentException(
                    "La ronda no puede ser nula."
            );
        }

        this.ronda = ronda;

        if (!ronda.consultarPartidos().contains(this)) {
            ronda.agregarPartido(this);
        }
    }

    public void registrarEvento(EventoPartido evento) {
        if (evento == null) {
            throw new IllegalArgumentException(
                    "El evento no puede ser nulo."
            );
        }

        if (!eventos.contains(evento)) {
            eventos.add(evento);
            evento.asignarPartido(this);
        }
    }

    public void agregarRevisionVAR(RevisionVAR revision) {
        if (revision == null) {
            throw new IllegalArgumentException(
                    "La revision VAR no puede ser nula."
            );
        }

        revisionesVAR.add(revision);
    }

    public void agregarDesignacion(DesignacionArbitral designacion) {
        if (designacion == null) {
            throw new IllegalArgumentException(
                    "La designacion no puede ser nula."
            );
        }

        designacionesArbitrales.add(designacion);
    }

    public void agregarEstadisticaJugador(EstadisticaJugador estadistica) {
        if (estadistica == null) {
            throw new IllegalArgumentException(
                    "La estadistica no puede ser nula."
            );
        }

        estadisticasJugadores.add(estadistica);
    }

    public String consultarResultado() {
        return golesLocal + " - " + golesVisitante;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public int getEspectadores() {
        return espectadores;
    }

    public int getMinutosSuspension1T() {
        return minutosSuspension1T;
    }

    public int getMinutosSuspension2T() {
        return minutosSuspension2T;
    }

    public String getCondicionClimatica() {
        return condicionClimatica;
    }

    public String getLadoCancha1T() {
        return ladoCancha1T;
    }

    public String getLadoCancha2T() {
        return ladoCancha2T;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public Estadio getEstadio() {
        return estadio;
    }

    public Ronda getRonda() {
        return ronda;
    }

    public List<EventoPartido> getEventos() {
        return List.copyOf(eventos);
    }

    public List<RevisionVAR> getRevisionesVAR() {
        return List.copyOf(revisionesVAR);
    }

    public List<DesignacionArbitral> getDesignacionesArbitrales() {
        return List.copyOf(designacionesArbitrales);
    }

    public List<EstadisticaJugador> getEstadisticasJugadores() {
        return List.copyOf(estadisticasJugadores);
    }
}
