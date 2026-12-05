
package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Encuesta {

    private String titulo;
    private String pregunta;
    private String fechaCreacion;
    private String fechaCierre;
    private String estado;

    private List<RespuestaEncuesta> respuestas;

    public Encuesta(String titulo, String pregunta,
                    String fechaCreacion, String fechaCierre,
                    String estado) {
        this.titulo = titulo;
        this.pregunta = pregunta;
        this.fechaCreacion = fechaCreacion;
        this.fechaCierre = fechaCierre;
        this.estado = estado;
        this.respuestas = new ArrayList<>();
    }

    public void abrirEncuesta() {
        this.estado = "Abierta";
    }

    public void cerrarEncuesta() {
        this.estado = "Cerrada";
    }

    public void agregarRespuesta(RespuestaEncuesta respuesta) {
        if (respuesta == null) {
            throw new IllegalArgumentException("La respuesta no puede ser nula.");
        }

        if (!respuestas.contains(respuesta)) {
            respuestas.add(respuesta);
            respuesta.asignarEncuesta(this);
        }
    }

    public String consultarInformacion() {
        return "Encuesta: " + titulo
                + "\nPregunta: " + pregunta
                + "\nFecha de creacion: " + fechaCreacion
                + "\nFecha de cierre: " + fechaCierre
                + "\nEstado: " + estado
                + "\nCantidad de respuestas: " + respuestas.size();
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

    public List<RespuestaEncuesta> getRespuestas() {
        return new ArrayList<>(respuestas);
    }
}
