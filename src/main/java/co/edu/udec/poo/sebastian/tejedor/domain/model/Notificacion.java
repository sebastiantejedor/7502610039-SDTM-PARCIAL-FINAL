
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Notificacion {

    private String titulo;
    private String mensaje;
    private String fechaEnvio;
    private String tipo;
    private String estado;

    private Campeonato campeonato;
    private Partido partido;
    private Persona destinatario;

    public Notificacion(String titulo, String mensaje,
                        String fechaEnvio, String tipo, String estado,
                        Persona destinatario,
                        Campeonato campeonato, Partido partido) {

        if (destinatario == null) {
            throw new IllegalArgumentException(
                    "La notificacion debe tener un destinatario."
            );
        }

        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaEnvio = fechaEnvio;
        this.tipo = tipo;
        this.estado = estado;
        this.destinatario = destinatario;
        this.campeonato = campeonato;
        this.partido = partido;
    }

    public void marcarComoLeida() {
        this.estado = "Leida";
    }

    public void actualizarMensaje(String nuevoMensaje) {
        if (nuevoMensaje == null || nuevoMensaje.isBlank()) {
            throw new IllegalArgumentException(
                    "El mensaje no puede estar vacio."
            );
        }

        this.mensaje = nuevoMensaje.trim();
    }

    public String consultarInformacion() {
        return "Titulo: " + titulo
                + "\nMensaje: " + mensaje
                + "\nFecha de envio: " + fechaEnvio
                + "\nTipo: " + tipo
                + "\nEstado: " + estado
                + "\nDestinatario: " + destinatario.getNombre()
                + "\nCampeonato: " + (campeonato != null ? "Asignado" : "No aplica")
                + "\nPartido: " + (partido != null ? "Asignado" : "No aplica");
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public Partido getPartido() {
        return partido;
    }

    public Persona getDestinatario() {
        return destinatario;
    }
}
