
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EventoPartido {

    private String tipo;
    private int minuto;
    private String descripcion;
    private String fechaRegistro;

    public EventoPartido(String tipo, int minuto,
                         String descripcion, String fechaRegistro) {
        this.tipo = tipo;
        this.minuto = minuto;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
    }

    public String consultarEvento() {
        return "Evento: " + tipo
                + "\nMinuto: " + minuto
                + "\nDescripcion: " + descripcion
                + "\nFecha de registro: " + fechaRegistro;
    }

    public void actualizarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion no puede estar vacia.");
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public String getTipo() {
        return tipo;
    }

    public int getMinuto() {
        return minuto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }
}
