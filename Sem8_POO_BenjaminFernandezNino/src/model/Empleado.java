package model;

/**
 * Representa a un colaborador interno (empleado) de la empresa Salmontt.
 * Hereda de {@link Persona} e implementa {@link Registrable}.
 *
 * @author Benjamin Fernández-Niño
 * @version 1.0
 */
public class Empleado extends Persona {

    /** Cargo o puesto de trabajo que ocupa el empleado. */
    private final String cargo;

    /**
     * Constructor para un empleado.
     *
     * @param rut El RUT del empleado.
     * @param nombre El nombre completo del empleado.
     * @param cargo El cargo del empleado (no nulo/vacío).
     * @throws DatosInvalidosException si algún campo es nulo o vacío.
     */
    public Empleado(String rut, String nombre, String cargo) {
        super(rut, nombre);
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new DatosInvalidosException("El cargo no puede ser nulo o vacío."); // <-- Excepción personalizada
        }
        this.cargo = cargo.trim();
    }


    public String getCargo() { return cargo; }

    @Override
    public String mostrarResumen() {
        return String.format("EMPLEADO [%s] - %s. Cargo: %s", getRut(), getNombre(), cargo);
    }
}