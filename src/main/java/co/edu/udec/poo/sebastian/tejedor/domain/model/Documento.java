
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Documento {

    private String nombre;
    private String tipo;
    private String descripcion;
    private String fechaRegistro;
    private String ubicacion;
    private String estado;

    private Campeonato campeonato;
    private Equipo equipo;
    private Persona persona;
    private Estadio estadio;

    public Documento(String nombre, String tipo, String descripcion,
                     String fechaRegistro, String ubicacion, String estado,
                     Campeonato campeonato) {

        this(nombre, tipo, descripcion, fechaRegistro, ubicacion, estado,
                campeonato, null, null, null);
    }

    public Documento(String nombre, String tipo, String descripcion,
                     String fechaRegistro, String ubicacion, String estado,
                     Equipo equipo) {

        this(nombre, tipo, descripcion, fechaRegistro, ubicacion, estado,
                null, equipo, null, null);
    }

    public Documento(String nombre, String tipo, String descripcion,
                     String fechaRegistro, String ubicacion, String estado,
                     Persona persona) {

        this(nombre, tipo, descripcion, fechaRegistro, ubicacion, estado,
                null, null, persona, null);
    }

    public Documento(String nombre, String tipo, String descripcion,
                     String fechaRegistro, String ubicacion, String estado,
                     Estadio estadio) {

        this(nombre, tipo, descripcion, fechaRegistro, ubicacion, estado,
                null, null, null, estadio);
    }

    private Documento(String nombre, String tipo, String descripcion,
                      String fechaRegistro, String ubicacion, String estado,
                      Campeonato campeonato, Equipo equipo,
                      Persona persona, Estadio estadio) {

        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.ubicacion = ubicacion;
        this.estado = estado;

        this.campeonato = campeonato;
        this.equipo = equipo;
        this.persona = persona;
        this.estadio = estadio;
    }

    public void aprobarDocumento() {
        this.estado = "Aprobado";
    }

    public void actualizarUbicacion(String nuevaUbicacion) {
        if (nuevaUbicacion == null || nuevaUbicacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La ubicacion no puede estar vacia."
            );
        }

        this.ubicacion = nuevaUbicacion.trim();
    }

    public String consultarInformacion() {
        String propietario;

        if (campeonato != null) {
            propietario = "Campeonato";
        } else if (equipo != null) {
            propietario = "Equipo";
        } else if (persona != null) {
            propietario = "Persona";
        } else {
            propietario = "Estadio";
        }

        return "Documento: " + nombre
                + "\nTipo: " + tipo
                + "\nDescripcion: " + descripcion
                + "\nFecha de registro: " + fechaRegistro
                + "\nUbicacion: " + ubicacion
                + "\nEstado: " + estado
                + "\nPertenece a: " + propietario;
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

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Persona getPersona() {
        return persona;
    }

    public Estadio getEstadio() {
        return estadio;
    }
}
