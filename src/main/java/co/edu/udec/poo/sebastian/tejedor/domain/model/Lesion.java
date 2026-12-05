
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Lesion {

    private String tipo;
    private String descripcion;
    private String fecha;
    private int diasRecuperacion;
    private String estado;

    private Jugador jugador;

    public Lesion(String tipo, String descripcion, String fecha,
                  int diasRecuperacion, String estado, Jugador jugador) {

        if (tipo == null || tipo.isBlank()
                || descripcion == null || descripcion.isBlank()
                || fecha == null || fecha.isBlank()
                || estado == null || estado.isBlank()
                || diasRecuperacion < 0) {
            throw new IllegalArgumentException(
                    "Los datos de la lesion deben ser validos.");
        }

        if (jugador == null) {
            throw new IllegalArgumentException(
                    "El jugador es obligatorio.");
        }

        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.diasRecuperacion = diasRecuperacion;
        this.estado = estado;
        this.jugador = jugador;
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacio.");
        }

        this.estado = nuevoEstado.trim();
    }

    public void finalizarRecuperacion() {
        this.estado = "Recuperado";
    }

    public String consultarInformacion() {
        return "Jugador: " + jugador.getNombre()
                + "\nTipo de lesion: " + tipo
                + "\nDescripcion: " + descripcion
                + "\nFecha: " + fecha
                + "\nDias de recuperacion: " + diasRecuperacion
                + "\nEstado: " + estado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public int getDiasRecuperacion() {
        return diasRecuperacion;
    }

    public String getEstado() {
        return estado;
    }

    public Jugador getJugador() {
        return jugador;
    }
}
