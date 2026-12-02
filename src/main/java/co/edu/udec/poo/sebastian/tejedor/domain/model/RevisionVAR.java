
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class RevisionVAR {

    private int minuto;
    private String motivo;
    private String decisionInicial;
    private String decisionFinal;
    private String estado;

    public RevisionVAR(int minuto, String motivo,
                       String decisionInicial, String decisionFinal,
                       String estado) {
        this.minuto = minuto;
        this.motivo = motivo;
        this.decisionInicial = decisionInicial;
        this.decisionFinal = decisionFinal;
        this.estado = estado;
    }

    public void iniciarRevision() {
        this.estado = "En revision";
    }

    public void finalizarRevision(String nuevaDecision) {
        if (nuevaDecision == null || nuevaDecision.isBlank()) {
            throw new IllegalArgumentException("La decision no puede estar vacia.");
        }

        this.decisionFinal = nuevaDecision.trim();
        this.estado = "Finalizada";
    }

    public String consultarRevision() {
        return "Minuto: " + minuto
                + "\nMotivo: " + motivo
                + "\nDecision inicial: " + decisionInicial
                + "\nDecision final: " + decisionFinal
                + "\nEstado: " + estado;
    }

    public int getMinuto() {
        return minuto;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDecisionInicial() {
        return decisionInicial;
    }

    public String getDecisionFinal() {
        return decisionFinal;
    }

    public String getEstado() {
        return estado;
    }
}
