
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Publicidad {

    private String nombreCampania;
    private String medioDifusion;
    private String descripcion;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    private List<Patrocinio> patrocinios;

    public Publicidad(String nombreCampania, String medioDifusion,
                      String descripcion, String fechaInicio,
                      String fechaFin, String estado) {
        this.nombreCampania = nombreCampania;
        this.medioDifusion = medioDifusion;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.patrocinios = new ArrayList<>();
    }

    public void activarCampania() {
        this.estado = "Activa";
    }

    public void finalizarCampania() {
        this.estado = "Finalizada";
    }

    public void agregarPatrocinio(Patrocinio patrocinio) {
        if (patrocinio == null) {
            throw new IllegalArgumentException("El patrocinio no puede ser nulo.");
        }

        if (!patrocinios.contains(patrocinio)) {
            patrocinios.add(patrocinio);
        }
    }

    public String consultarInformacion() {
        return "Campaña: " + nombreCampania
                + "\nMedio de difusion: " + medioDifusion
                + "\nDescripcion: " + descripcion
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado
                + "\nCantidad de patrocinios: " + patrocinios.size();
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

    public List<Patrocinio> getPatrocinios() {
        return new ArrayList<>(patrocinios);
    }
}
