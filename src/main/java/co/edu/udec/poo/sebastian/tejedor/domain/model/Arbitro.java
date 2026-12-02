
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Arbitro extends Persona {

    private String licencia;
    private String categoria;
    private int experienciaAnios;

    public Arbitro(String nombre, String identificacion,
                   int edad, String telefono, String correo,
                   String licencia, String categoria,
                   int experienciaAnios) {

        super(nombre, identificacion, edad, telefono, correo);

        this.licencia = licencia;
        this.categoria = categoria;
        this.experienciaAnios = experienciaAnios;
    }

    public boolean validarLicencia() {
        return licencia != null && !licencia.isBlank();
    }

    public void actualizarCategoria(String nuevaCategoria) {
        if (nuevaCategoria == null || nuevaCategoria.isBlank()) {
            throw new IllegalArgumentException("La categoria no puede estar vacia.");
        }

        this.categoria = nuevaCategoria.trim();
    }

    @Override
    public String consultarInformacion() {
        return super.consultarInformacion()
                + "\nLicencia: " + licencia
                + "\nCategoria: " + categoria
                + "\nExperiencia: " + experienciaAnios + " anios";
    }

    public String getLicencia() {
        return licencia;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getExperienciaAnios() {
        return experienciaAnios;
    }
}
