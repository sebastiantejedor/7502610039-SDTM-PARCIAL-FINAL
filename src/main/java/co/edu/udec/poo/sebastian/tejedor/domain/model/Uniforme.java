
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Uniforme {

    private String tipo;
    private String colorPrincipal;
    private String colorSecundario;
    private String temporada;
    private String estado;

    public Uniforme(String tipo, String colorPrincipal,
                    String colorSecundario, String temporada,
                    String estado) {
        this.tipo = tipo;
        this.colorPrincipal = colorPrincipal;
        this.colorSecundario = colorSecundario;
        this.temporada = temporada;
        this.estado = estado;
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacio.");
        }

        this.estado = nuevoEstado.trim();
    }

    public String consultarInformacion() {
        return "Tipo: " + tipo
                + "\nColor principal: " + colorPrincipal
                + "\nColor secundario: " + colorSecundario
                + "\nTemporada: " + temporada
                + "\nEstado: " + estado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getColorPrincipal() {
        return colorPrincipal;
    }

    public String getColorSecundario() {
        return colorSecundario;
    }

    public String getTemporada() {
        return temporada;
    }

    public String getEstado() {
        return estado;
    }
}
