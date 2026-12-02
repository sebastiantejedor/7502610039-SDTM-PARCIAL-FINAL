
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Aficionado extends Persona {

    private String tipoMembresia;
    private String equipoPreferido;

    public Aficionado(String nombre, String identificacion,
                      int edad, String telefono, String correo,
                      String tipoMembresia, String equipoPreferido) {

        super(nombre, identificacion, edad, telefono, correo);

        this.tipoMembresia = tipoMembresia;
        this.equipoPreferido = equipoPreferido;
    }

    public void actualizarPreferenciaEquipo(String nuevoEquipo) {
        if (nuevoEquipo == null || nuevoEquipo.isBlank()) {
            throw new IllegalArgumentException("El equipo preferido no puede estar vacio.");
        }

        this.equipoPreferido = nuevoEquipo.trim();
    }

    public void actualizarMembresia(String nuevaMembresia) {
        if (nuevaMembresia == null || nuevaMembresia.isBlank()) {
            throw new IllegalArgumentException("La membresia no puede estar vacia.");
        }

        this.tipoMembresia = nuevaMembresia.trim();
    }

    @Override
    public String consultarInformacion() {
        return super.consultarInformacion()
                + "\nTipo de membresia: " + tipoMembresia
                + "\nEquipo preferido: " + equipoPreferido;
    }

    public String getTipoMembresia() {
        return tipoMembresia;
    }

    public String getEquipoPreferido() {
        return equipoPreferido;
    }
}
