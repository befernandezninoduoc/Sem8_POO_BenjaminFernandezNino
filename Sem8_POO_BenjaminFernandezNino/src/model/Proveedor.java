package model;

/**
 * Representa a un proveedor externo de la empresa Salmontt.
 * Hereda de {@link Persona} e implementa {@link Registrable}.
 *
 * @author Benjamin Fernández-Niño
 * @version 1.0
 */
public class Proveedor extends Persona {

    /** Rubro o área de negocio principal del proveedor. */
    private final String rubro;

    /**
     * Constructor para un proveedor.
     *
     * @param rut El RUT o identificador del proveedor.
     * @param nombre El nombre o razón social del proveedor.
     * @param rubro El rubro de actividad del proveedor (no nulo/vacío).
     * @throws DatosInvalidosException si algún campo es nulo o vacío.
     */
    public Proveedor(String rut, String nombre, String rubro) {
        super(rut, nombre);
        if (rubro == null || rubro.trim().isEmpty()) {
            throw new DatosInvalidosException("El rubro no puede ser nulo o vacío.");
        }
        this.rubro = rubro.trim();
    }


    public String getRubro() { return rubro; }

    @Override
    public String mostrarResumen() {
        return String.format("PROVEEDOR [%s] - %s. Rubro: %s", getRut(), getNombre(), rubro);
    }
}