
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class CambioTactico {

    private int minuto;
    private String formacionAnterior;
    private String nuevaFormacion;
    private String descripcion;
    private String motivo;

    public CambioTactico(int minuto, String formacionAnterior,
                         String nuevaFormacion, String descripcion,
                         String motivo) {
        this.minuto = minuto;
        this.formacionAnterior = formacionAnterior;
        this.nuevaFormacion = nuevaFormacion;
        this.descripcion = descripcion;
        this.motivo = motivo;
    }

    public String consultarCambio() {
        return "Minuto: " + minuto
                + "\nFormacion anterior: " + formacionAnterior
                + "\nNueva formacion: " + nuevaFormacion
                + "\nDescripcion: " + descripcion
                + "\nMotivo: " + motivo;
    }

    public void actualizarFormacion(String nuevaFormacion) {
        if (nuevaFormacion == null || nuevaFormacion.isBlank()) {
            throw new IllegalArgumentException("La formacion no puede estar vacia.");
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
}
