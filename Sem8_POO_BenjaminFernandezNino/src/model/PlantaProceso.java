package model;

/**
 * Representa una planta de proceso de salmón de la empresa Salmontt.
 * <p>
 * Hereda los atributos básicos de {@link UnidadOperativa} y agrega
 * la capacidad diaria de procesamiento en toneladas.
 * </p>
 *
 * @author Benjamín Fernández-Niño
 * @version 2.0 con datos InvalidosException
 */
public class PlantaProceso extends UnidadOperativa {

    /** Capacidad máxima de procesamiento en toneladas por día (inmutable) */
    private final int capacidadProceso;

    /**
     * Constructor de una planta de proceso.
     *
     * @param nombre           nombre de la planta
     * @param comuna           comuna donde está ubicada
     * @param capacidadProceso toneladas que puede procesar por día
     * @throws DatosInvalidosException Si el nombre, la comuna o la capacidad son inválidos.
     */
    public PlantaProceso(String nombre, String comuna, int capacidadProceso) {
        // 1. Llama al constructor del padre (UnidadOperativa), que lanza DatosInvalidosException
        super(nombre, comuna);

        // 2. Validación específica para la capacidad de la planta
        if (capacidadProceso <= 0) {
            throw new DatosInvalidosException("La capacidad de proceso debe ser un valor positivo.");
        }

        this.capacidadProceso = capacidadProceso;
    }

    /**
     * Obtiene la capacidad diaria de la planta.
     *
     * @return capacidad en toneladas/día
     */
    public int getCapacidadProceso() {
        return capacidadProceso;
    }

    /**
     * Representación completa de la planta, incluyendo atributos heredados.
     *
     * @return cadena con toda la información de la planta
     */
    @Override
    public String toString() {
        return String.format(
                "PlantaProceso{Nombre: %s, Comuna: %s, Capacidad (ton/día): %d}",
                getNombre(),
                getComuna(),
                capacidadProceso
        );
    }


}