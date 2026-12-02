
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Notificacion {

    private String titulo;
    private String mensaje;
    private String fechaEnvio;
    private String tipo;
    private String estado;

    public Notificacion(String titulo, String mensaje,
                        String fechaEnvio, String tipo, String estado) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaEnvio = fechaEnvio;
        this.tipo = tipo;
        this.estado = estado;
    }

    public void marcarComoLeida() {
        this.estado = "Leida";
    }

    public void actualizarMensaje(String nuevoMensaje) {
        if (nuevoMensaje == null || nuevoMensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio.");
        }

        this.mensaje = nuevoMensaje.trim();
    }

    public String consultarInformacion() {
        return "Titulo: " + titulo
                + "\nMensaje: " + mensaje
                + "\nFecha de envio: " + fechaEnvio
                + "\nTipo: " + tipo
                + "\nEstado: " + estado;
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
}
