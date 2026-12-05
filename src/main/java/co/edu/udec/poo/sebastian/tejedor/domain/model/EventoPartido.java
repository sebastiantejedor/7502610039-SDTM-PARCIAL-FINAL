
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class EventoPartido {

    private int minuto;
    private String tipo;
    private String subtipo;
    private String tipoJugador;
    private String descripcion;
    private String periodo;

    private Partido partido;

    public EventoPartido(int minuto, String tipo, String subtipo,
                         String tipoJugador, String descripcion,
                         String periodo) {

        this.minuto = minuto;
        this.tipo = tipo;
        this.subtipo = subtipo;
        this.tipoJugador = tipoJugador;
        this.descripcion = descripcion;
        this.periodo = periodo;
    }

    public void asignarPartido(Partido partido) {
        if (partido == null) {
            throw new IllegalArgumentException(
                    "El partido no puede ser nulo."
            );
        }

        this.partido = partido;
    }


    public String consultarEvento() {
        return "Tipo: " + tipo
                + "\nSubtipo: " + subtipo
                + "\nJugador: " + tipoJugador
                + "\nMinuto: " + minuto
                + "\nPeriodo: " + periodo
                + "\nDescripcion: " + descripcion;
    }

    public void modificarDescripcion(String nuevaDescripcion) {
        if (nuevaDescripcion == null || nuevaDescripcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La descripcion no puede estar vacia."
            );
        }

        this.descripcion = nuevaDescripcion.trim();
    }

    public int getMinuto() {
        return minuto;
    }

    public String getTipo() {
        return tipo;
    }

    public String getSubtipo() {
        return subtipo;
    }

    public String getTipoJugador() {
        return tipoJugador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPeriodo() {
        return periodo;
    }

    public Partido getPartido() {
        return partido;
    }
}
