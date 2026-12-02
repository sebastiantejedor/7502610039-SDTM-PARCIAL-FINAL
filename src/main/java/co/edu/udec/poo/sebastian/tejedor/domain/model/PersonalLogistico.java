
package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class PersonalLogistico extends Persona {

    private String cargo;
    private String areaResponsable;
    private String estado;

    public PersonalLogistico(String nombre, String identificacion,
                             int edad, String telefono, String correo,
                             String cargo, String areaResponsable,
                             String estado) {

        super(nombre, identificacion, edad, telefono, correo);

        this.cargo = cargo;
        this.areaResponsable = areaResponsable;
        this.estado = estado;
    }

    public void asignarFuncion(String nuevaArea) {
        if (nuevaArea == null || nuevaArea.isBlank()) {
            throw new IllegalArgumentException("El area no puede estar vacia.");
        }

        this.areaResponsable = nuevaArea.trim();
    }

    public void actualizarEstado(String nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacio.");
        }

        this.estado = nuevoEstado.trim();
    }

    @Override
    public String consultarInformacion() {
        return super.consultarInformacion()
                + "\nCargo: " + cargo
                + "\nArea responsable: " + areaResponsable
                + "\nEstado: " + estado;
    }

    public String getCargo() {
        return cargo;
    }

    public String getAreaResponsable() {
        return areaResponsable;
    }

    public String getEstado() {
        return estado;
    }
}
