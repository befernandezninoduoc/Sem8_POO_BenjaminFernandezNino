package model;

/**
 * Representa un centro de cultivo de salmón perteneciente a Salmontt.
 * <p>
 * Hereda los atributos comunes de {@link UnidadOperativa} y agrega
 * la producción anual en toneladas. La clase es inmutable.
 * </p>
 *
 * @author Benjamín Fernández-Niño
 * @version 2.0 Con DatosInvalidosException
 */
public class CentroCultivo extends UnidadOperativa {

    /** Producción anual del centro en toneladas de salmón */
    private final double toneladas;

    /**
     * Constructor completo de un centro de cultivo.
     *
     * @param nombre     nombre del centro
     * @param comuna     comuna de ubicación
     * @param toneladas  toneladas de salmón producidas al año (debe ser mayor o igual a cero)
     * @throws DatosInvalidosException Si el nombre, la comuna o las toneladas son inválidos.
     */
    public CentroCultivo(String nombre, String comuna, double toneladas) {
        // 1. Llama al constructor del padre (UnidadOperativa), que lanza DatosInvalidosException
        super(nombre, comuna);

        // 2. Validación específica para las toneladas de producción
        if (toneladas < 0) {
            throw new DatosInvalidosException("La producción anual (toneladas) no puede ser un valor negativo.");
        }

        this.toneladas = toneladas;
    }

    /**
     * Obtiene la producción anual del centro.
     *
     * @return toneladas de salmón producidas en un año
     */
    public double getToneladas() {
        return toneladas;
    }

    /**
     * Representación completa del centro de cultivo, incluyendo datos heredados.
     *
     * @return cadena descriptiva del objeto
     */
    @Override
    public String toString() {
        return String.format(
                "CentroCultivo{Nombre: %s, Comuna: %s, Toneladas: %.2f}",
                getNombre(),
                getComuna(),
                toneladas
        );
    }
}