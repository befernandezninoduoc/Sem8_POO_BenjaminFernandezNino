package model;

/**
 * Interfaz que define un contrato común para todas las entidades
 * gestionables (registros) dentro del sistema Salmontt que pueden
 * ser almacenadas en una colección unificada.
 *
 * @author Benjamin Fernández-Niño
 */
public interface Registrable {

    /**
     * Devuelve una cadena de texto personalizada que resume la información
     * esencial de la entidad. Este método es crucial para el Polimorfismo.
     *
     * @return {@code String} Resumen de la entidad para su visualización.
     */
    String mostrarResumen();
}