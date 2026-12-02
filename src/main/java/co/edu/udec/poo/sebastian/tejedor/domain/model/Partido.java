
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Partido {

    private String fecha;
    private String hora;
    private String estado;
    private int golesEquipoLocal;
    private int golesEquipoVisitante;

    public Partido(String fecha, String hora, String estado) {
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.golesEquipoLocal = 0;
        this.golesEquipoVisitante = 0;
    }

    public void iniciarPartido() {
        this.estado = "En curso";
    }

    public void finalizarPartido() {
        this.estado = "Finalizado";
    }

    public void registrarResultado(int golesLocal, int golesVisitante) {
        if (golesLocal < 0 || golesVisitante < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos.");
        }

        this.golesEquipoLocal = golesLocal;
        this.golesEquipoVisitante = golesVisitante;
    }

    public String consultarResultado() {
        return golesEquipoLocal + " - " + golesEquipoVisitante;
    }

    public String consultarInformacion() {
        return "Fecha: " + fecha
                + "\nHora: " + hora
                + "\nEstado: " + estado
                + "\nResultado: " + consultarResultado();
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getEstado() {
        return estado;
    }

    public int getGolesEquipoLocal() {
        return golesEquipoLocal;
    }

    public int getGolesEquipoVisitante() {
        return golesEquipoVisitante;
    }
}
