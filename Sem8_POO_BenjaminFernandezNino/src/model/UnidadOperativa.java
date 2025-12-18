package model;

import java.util.Objects;

/**
 * Clase abstracta que representa una unidad operativa genérica de la empresa Salmontt.
 * Todas las unidades operativas comparten un nombre y la comuna donde se ubican.
 * Esta clase implementa la interfaz {@link Registrable} y es inmutable.
 *
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public abstract class UnidadOperativa implements Registrable {

    /** Nombre identificatorio de la unidad operativa (inmutable) */
    private final String nombre;

    /** Comuna de ubicación (inmutable) */
    private final String comuna;

    /**
     * Constructor de la unidad operativa.
     *
     * @param nombre  nombre de la unidad (no puede ser nulo/vacío)
     * @param comuna  comuna donde está ubicada (no puede ser nulo/vacío)
     * @throws DatosInvalidosException si nombre o comuna es nulo o vacío
     */
    public UnidadOperativa(String nombre, String comuna) {

        // 1. Validación de argumentos, ahora lanzando la excepción personalizada
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException("El nombre de la unidad no puede ser nulo o vacío.");
        }
        if (comuna == null || comuna.trim().isEmpty()) {
            throw new DatosInvalidosException("La comuna de la unidad no puede ser nula o vacía.");
        }

        this.nombre = nombre.trim();
        this.comuna = comuna.trim();
    }

    /**
     * Obtiene el nombre de la unidad operativa.
     *
     * @return nombre de la unidad
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la comuna donde se ubica la unidad.
     *
     * @return comuna de ubicación
     */
    public String getComuna() {
        return comuna;
    }

    @Override
    public String mostrarResumen() {
        return String.format("%s - %s en %s.",
                getClass().getSimpleName().toUpperCase(),
                getNombre(),
                getComuna());
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s, Comuna: %s", nombre, comuna);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass().getSuperclass() != o.getClass().getSuperclass()) return false;

        UnidadOperativa that = (UnidadOperativa) o;
        return Objects.equals(nombre, that.nombre) && Objects.equals(comuna, that.comuna);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, comuna);
    }
}