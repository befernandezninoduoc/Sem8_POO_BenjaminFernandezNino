package model;

/**
 * Excepción personalizada lanzada cuando los datos ingresados
 * no cumplen con las reglas de validación del sistema Salmontt.
 *
 * Extiende {@code IllegalArgumentException}, la excepción estándar de Java
 * para argumentos de método ilegales o inapropiados.
 *
 * @author [Benjamín Fernández-Niño]
 * @version 1.0
 * @since 2025
 */
public class DatosInvalidosException extends IllegalArgumentException {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }

    public DatosInvalidosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}