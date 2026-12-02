package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Encuesta {

    private String titulo;
    private String pregunta;
    private String fechaCreacion;
    private String fechaCierre;
    private String estado;

    public Encuesta(String titulo, String pregunta,
                    String fechaCreacion, String fechaCierre,
                    String estado) {
        this.titulo = titulo;
        this.pregunta = pregunta;
        this.fechaCreacion = fechaCreacion;
        this.fechaCierre = fechaCierre;
        this.estado = estado;
    }

    public void abrirEncuesta() {
        this.estado = "Abierta";
    }

    public void cerrarEncuesta() {
        this.estado = "Cerrada";
    }

    public String consultarInformacion() {
        return "Encuesta: " + titulo
                + "\nPregunta: " + pregunta
                + "\nFecha de creacion: " + fechaCreacion
                + "\nFecha de cierre: " + fechaCierre
                + "\nEstado: " + estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPregunta() {
        return pregunta;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public String getFechaCierre() {
        return fechaCierre;
    }

    public String getEstado() {
        return estado;
    }
}
