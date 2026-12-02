package co.edu.udec.poo.sebastian.tejedor.domain.model;

public class DirectorTecnico extends Persona {

    private String nacionalidad;
    private int experienciaAnios;
    private String estrategia;

    public DirectorTecnico(String nombre, String identificacion,
                           int edad, String telefono, String correo,
                           String nacionalidad, int experienciaAnios,
                           String estrategia) {

        super(nombre, identificacion, edad, telefono, correo);

        this.nacionalidad = nacionalidad;
        this.experienciaAnios = experienciaAnios;
        this.estrategia = estrategia;
    }

    public void actualizarEstrategia(String nuevaEstrategia) {
        if (nuevaEstrategia == null || nuevaEstrategia.isBlank()) {
            throw new IllegalArgumentException("La estrategia no puede estar vacia.");
        }

        this.estrategia = nuevaEstrategia.trim();
    }

    @Override
    public String consultarInformacion() {
        return super.consultarInformacion()
                + "\nNacionalidad: " + nacionalidad
                + "\nExperiencia: " + experienciaAnios + " anios"
                + "\nEstrategia: " + estrategia;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public int getExperienciaAnios() {
        return experienciaAnios;
    }

    public String getEstrategia() {
        return estrategia;
    }
}
