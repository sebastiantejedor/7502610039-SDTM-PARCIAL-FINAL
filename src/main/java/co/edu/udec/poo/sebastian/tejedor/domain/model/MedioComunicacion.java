package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class MedioComunicacion {

    private String nombre;
    private String tipo;
    private String contacto;
    private String sitioWeb;
    private String estado;

    public MedioComunicacion(String nombre, String tipo,
                             String contacto, String sitioWeb,
                             String estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.contacto = contacto;
        this.sitioWeb = sitioWeb;
        this.estado = estado;
    }

    public void activarCobertura() {
        this.estado = "Activo";
    }

    public void finalizarCobertura() {
        this.estado = "Inactivo";
    }

    public String consultarInformacion() {
        return "Medio: " + nombre
                + "\nTipo: " + tipo
                + "\nContacto: " + contacto
                + "\nSitio web: " + sitioWeb
                + "\nEstado: " + estado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getContacto() {
        return contacto;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public String getEstado() {
        return estado;
    }
}
