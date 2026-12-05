
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class DesignacionArbitral {

    private String fechaAsignacion;
    private String rolArbitral;
    private String estado;

    private Partido partido;
    private Arbitro arbitro;

    public DesignacionArbitral(String fechaAsignacion,
                               String rolArbitral, String estado) {
        this.fechaAsignacion = fechaAsignacion;
        this.rolArbitral = rolArbitral;
        this.estado = estado;
    }

    public void asignarPartido(Partido partido) {
        if (partido == null) {
            throw new IllegalArgumentException(
                    "El partido no puede ser nulo."
            );
        }

        this.partido = partido;
    }

    public void asignarArbitro(Arbitro arbitro) {
        if (arbitro == null) {
            throw new IllegalArgumentException(
                    "El arbitro no puede ser nulo."
            );
        }

        this.arbitro = arbitro;
    }

    public void confirmarDesignacion() {
        this.estado = "Confirmada";
    }

    public void cancelarDesignacion() {
        this.estado = "Cancelada";
    }

    public String consultarInformacion() {
        return "Fecha de asignacion: " + fechaAsignacion
                + "\nRol arbitral: " + rolArbitral
                + "\nEstado: " + estado;
    }

    public String getFechaAsignacion() {
        return fechaAsignacion;
    }

    public String getRolArbitral() {
        return rolArbitral;
    }

    public String getEstado() {
        return estado;
    }

    public Partido getPartido() {
        return partido;
    }

    public Arbitro getArbitro() {
        return arbitro;
    }
}
