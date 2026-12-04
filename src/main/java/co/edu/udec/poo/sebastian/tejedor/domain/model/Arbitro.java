package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class Arbitro extends Persona {

    public Arbitro(String identificacion, String nombre,
                   String apellido, int edad,
                   String correo, String telefono) {

        super(identificacion, nombre, apellido, edad, correo, telefono);
    }

    public void registrarEvento() {
        // La logica de registro se implementara al conectar
        // esta clase con los eventos del partido.
    }
}
