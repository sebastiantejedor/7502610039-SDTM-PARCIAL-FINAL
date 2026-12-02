package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Documento {

    private String nombre;
    private String tipo;
    private String descripcion;
    private String fechaRegistro;
    private String ubicacion;
    private String estado;

    public Documento(String nombre, String tipo, String descripcion,
                     String fechaRegistro, String ubicacion, String estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public void aprobarDocumento() {
        this.estado = "Aprobado";
    }

    public void actualizarUbicacion(String nuevaUbicacion) {
        if (nuevaUbicacion == null || nuevaUbicacion.isBlank()) {
            throw new IllegalArgumentException("La ubicacion no puede estar vacia.");
        }

        this.ubicacion = nuevaUbicacion.trim();
    }

    public String consultarInformacion() {
        return "Documento: " + nombre
                + "\nTipo: " + tipo
                + "\nDescripcion: " + descripcion
                + "\nFecha de registro: " + fechaRegistro
                + "\nUbicacion: " + ubicacion
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getEstado() {
        return estado;
    }
}
