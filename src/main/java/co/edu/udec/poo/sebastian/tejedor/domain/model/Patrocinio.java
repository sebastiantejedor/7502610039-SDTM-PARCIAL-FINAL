
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Patrocinio {

    private String nombrePatrocinador;
    private String tipoAporte;
    private double valorAporte;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    private Campeonato campeonato;
    private Publicidad publicidad;

    public Patrocinio(String nombrePatrocinador, String tipoAporte,
                      double valorAporte, String fechaInicio,
                      String fechaFin, String estado,
                      Campeonato campeonato, Publicidad publicidad) {

        this.nombrePatrocinador = nombrePatrocinador;
        this.tipoAporte = tipoAporte;
        this.valorAporte = valorAporte;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.campeonato = campeonato;
        this.publicidad = publicidad;
    }

    public void activarPatrocinio() {
        this.estado = "Activo";
    }

    public void finalizarPatrocinio() {
        this.estado = "Finalizado";
    }

    public String consultarInformacion() {
        return "Patrocinador: " + nombrePatrocinador
                + "\nTipo de aporte: " + tipoAporte
                + "\nValor del aporte: " + valorAporte
                + "\nFecha de inicio: " + fechaInicio
                + "\nFecha de finalizacion: " + fechaFin
                + "\nEstado: " + estado
                + "\nCampeonato: " + (campeonato != null ? "Asignado" : "No asignado")
                + "\nPublicidad: " + (publicidad != null ? "Asignada" : "No asignada");
    }

    public String getNombrePatrocinador() {
        return nombrePatrocinador;
    }

    public String getTipoAporte() {
        return tipoAporte;
    }

    public double getValorAporte() {
        return valorAporte;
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

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public Publicidad getPublicidad() {
        return publicidad;
    }
}
