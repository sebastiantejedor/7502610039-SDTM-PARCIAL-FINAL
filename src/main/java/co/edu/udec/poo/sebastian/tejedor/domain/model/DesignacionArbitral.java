
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class DesignacionArbitral {

    private String fechaAsignacion;
    private String rolArbitral;
    private String estado;

    public DesignacionArbitral(String fechaAsignacion,
                               String rolArbitral, String estado) {
        this.fechaAsignacion = fechaAsignacion;
        this.rolArbitral = rolArbitral;
        this.estado = estado;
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
}

