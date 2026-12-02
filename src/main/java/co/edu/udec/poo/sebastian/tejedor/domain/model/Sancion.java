
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Sancion {

    private String tipo;
    private String motivo;
    private String fecha;
    private int partidosSuspendidos;
    private String estado;

    public Sancion(String tipo, String motivo, String fecha,
                   int partidosSuspendidos, String estado) {
        this.tipo = tipo;
        this.motivo = motivo;
        this.fecha = fecha;
        this.partidosSuspendidos = partidosSuspendidos;
        this.estado = estado;
    }

    public void aplicarSancion() {
        this.estado = "Activa";
    }

    public void finalizarSancion() {
        this.estado = "Finalizada";
    }

    public String consultarInformacion() {
        return "Tipo de sancion: " + tipo
                + "\nMotivo: " + motivo
                + "\nFecha: " + fecha
                + "\nPartidos suspendidos: " + partidosSuspendidos
                + "\nEstado: " + estado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public int getPartidosSuspendidos() {
        return partidosSuspendidos;
    }

    public String getEstado() {
        return estado;
    }
}
