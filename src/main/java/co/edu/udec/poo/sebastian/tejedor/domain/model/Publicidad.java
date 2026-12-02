
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Publicidad {

    private String nombreCampania;
    private String medioDifusion;
    private String descripcion;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    public Publicidad(String nombreCampania, String medioDifusion,
                      String descripcion, String fechaInicio,
                      String fechaFin, String estado) {
        this.nombreCampania = nombreCampania;
        this.medioDifusion = medioDifusion;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public void activarCampania() {
        this.estado = "Activa";
    }

    public void finalizarCampania() {
        this.estado = "Finalizada";
    }

    public String consultarInformacion() {
        return "Campaña: " + nombreCampania
                + "\nMedio de difusion: " + medioDifusion
                + "\nDescripcion: " + descripcion
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado;
    }

    public String getNombreCampania() {
        return nombreCampania;
    }

    public String getMedioDifusion() {
        return medioDifusion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getEstado() {
        return estado;
    }
}
