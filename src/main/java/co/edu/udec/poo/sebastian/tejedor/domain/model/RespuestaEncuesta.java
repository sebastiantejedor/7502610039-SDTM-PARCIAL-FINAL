
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class RespuestaEncuesta {

    private String respuesta;
    private String fechaRespuesta;
    private String tipoParticipante;
    private String estado;

    public RespuestaEncuesta(String respuesta, String fechaRespuesta,
                             String tipoParticipante, String estado) {
        this.respuesta = respuesta;
        this.fechaRespuesta = fechaRespuesta;
        this.tipoParticipante = tipoParticipante;
        this.estado = estado;
    }

    public void registrarRespuesta() {
        this.estado = "Registrada";
    }

    public void actualizarRespuesta(String nuevaRespuesta) {
        if (nuevaRespuesta == null || nuevaRespuesta.isBlank()) {
            throw new IllegalArgumentException("La respuesta no puede estar vacia.");
        }

        this.respuesta = nuevaRespuesta.trim();
    }

    public String consultarInformacion() {
        return "Respuesta: " + respuesta
                + "\nFecha: " + fechaRespuesta
                + "\nTipo de participante: " + tipoParticipante
                + "\nEstado: " + estado;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public String getFechaRespuesta() {
        return fechaRespuesta;
    }

    public String getTipoParticipante() {
        return tipoParticipante;
    }

    public String getEstado() {
        return estado;
    }
}
