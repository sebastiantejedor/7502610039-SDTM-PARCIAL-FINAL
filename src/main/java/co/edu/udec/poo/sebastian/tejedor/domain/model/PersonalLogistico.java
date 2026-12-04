package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class PersonalLogistico extends Persona {

    private Rol rol;

    public PersonalLogistico(String identificacion, String nombre,
                             String apellido, int edad,
                             String correo, String telefono,
                             Rol rol) {

        super(identificacion, nombre, apellido, edad, correo, telefono);

        if (rol == null) {
            throw new IllegalArgumentException("El rol no puede ser nulo.");
        }

        this.rol = rol;
    }

    public void consultarFunciones() {
        System.out.println(rol.consultarRol());
    }

    public Rol getRol() {
        return rol;
    }
}
