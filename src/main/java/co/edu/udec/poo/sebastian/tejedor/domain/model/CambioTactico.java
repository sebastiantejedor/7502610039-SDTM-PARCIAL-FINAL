
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class CambioTactico {

    private int minuto;
    private String formacionAnterior;
    private String nuevaFormacion;
    private String descripcion;
    private String motivo;

    private Partido partido;
    private DirectorTecnico directorTecnico;

    public CambioTactico(int minuto, String formacionAnterior,
                         String nuevaFormacion, String descripcion,
                         String motivo, Partido partido,
                         DirectorTecnico directorTecnico) {

        if (minuto < 0
                || formacionAnterior == null || formacionAnterior.isBlank()
                || nuevaFormacion == null || nuevaFormacion.isBlank()
                || descripcion == null || descripcion.isBlank()
                || motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException(
                    "Los datos del cambio tactico deben ser validos.");
        }

        if (partido == null || directorTecnico == null) {
            throw new IllegalArgumentException(
                    "El partido y el director tecnico son obligatorios.");
        }

        this.minuto = minuto;
        this.formacionAnterior = formacionAnterior;
        this.nuevaFormacion = nuevaFormacion;
        this.descripcion = descripcion;
        this.motivo = motivo;
        this.partido = partido;
        this.directorTecnico = directorTecnico;
    }

    public String consultarCambio() {
        return "Partido: " + partido.consultarResultado()
                + "\nDirector tecnico: " + directorTecnico.getNombre()
                + "\nMinuto: " + minuto
                + "\nFormacion anterior: " + formacionAnterior
                + "\nNueva formacion: " + nuevaFormacion
                + "\nDescripcion: " + descripcion
                + "\nMotivo: " + motivo;
    }

    public void actualizarFormacion(String nuevaFormacion) {
        if (nuevaFormacion == null || nuevaFormacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La formacion no puede estar vacia.");
        }

        this.nuevaFormacion = nuevaFormacion.trim();
    }

    public int getMinuto() {
        return minuto;
    }

    public String getFormacionAnterior() {
        return formacionAnterior;
    }

    public String getNuevaFormacion() {
        return nuevaFormacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getMotivo() {
        return motivo;
    }

    public Partido getPartido() {
        return partido;
    }

    public DirectorTecnico getDirectorTecnico() {
        return directorTecnico;
    }
}
