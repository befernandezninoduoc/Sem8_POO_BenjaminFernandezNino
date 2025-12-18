package model;

/**
 * Clase abstracta base para entidades que representan personas (Empleados, Proveedores).
 * Implementa la interfaz Registrable y define atributos comunes.
 *
 * @author Benjamin Fernández-Niño
 * @version 1.0
 */
public abstract class Persona implements Registrable {

    /** Identificador único de la persona o razón social. */
    private final String rut;
    /** Nombre completo o razón social de la persona/entidad. */
    private final String nombre;

    /**
     * Constructor base para una persona.
     *
     * @param rut El RUT o identificador único (no nulo/vacío).
     * @param nombre El nombre completo o razón social (no nulo/vacío).
     * @throws DatosInvalidosException si el rut o el nombre son nulos o vacíos.
     */
    public Persona(String rut, String nombre) {
        if (rut == null || rut.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException("El RUT y el nombre no pueden ser nulos o vacíos.");
        }
        this.rut = rut.trim();
        this.nombre = nombre.trim();
    }


    public String getRut() { return rut; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return String.format("RUT: %s, Nombre: %s", rut, nombre);
    }
}