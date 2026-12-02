
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Reporte {

    private String titulo;
    private String tipo;
    private String descripcion;
    private String fechaGeneracion;
    private String responsable;
    private String estado;

    public Reporte(String titulo, String tipo, String descripcion,
                   String fechaGeneracion, String responsable,
                   String estado) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaGeneracion = fechaGeneracion;
        this.responsable = responsable;
        this.estado = estado;
    }

    public void generarReporte() {
        this.estado = "Generado";
    }

    public void actualizarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion no puede estar vacia.");
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public String consultarInformacion() {
        return "Titulo: " + titulo
                + "\nTipo: " + tipo
                + "\nDescripcion: " + descripcion
                + "\nFecha de generacion: " + fechaGeneracion
                + "\nResponsable: " + responsable
                + "\nEstado: " + estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public String getResponsable() {
        return responsable;
    }

    public String getEstado() {
        return estado;
    }
}
