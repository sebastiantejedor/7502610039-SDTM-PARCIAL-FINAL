package co.edu.udec.poo.sebastian.tejedor.domain.model;

import java.util.ArrayList;
import java.util.List;

public class DirectorTecnico extends Persona {

    private List<CambioTactico> cambiosTacticos;

    public DirectorTecnico(String identificacion, String nombre,
                           String apellido, int edad,
                           String correo, String telefono) {

        super(identificacion, nombre, apellido, edad, correo, telefono);

        this.cambiosTacticos = new ArrayList<>();
    }

    public void registrarCambioTactico(CambioTactico cambio) {
        if (cambio == null) {
            throw new IllegalArgumentException("El cambio tactico no puede ser nulo.");
        }

        cambiosTacticos.add(cambio);
    }

    public List<CambioTactico> getCambiosTacticos() {
        return List.copyOf(cambiosTacticos);
    }
}
