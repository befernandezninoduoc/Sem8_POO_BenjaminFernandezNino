package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de gestionar una colección unificada de objetos {@link Registrable}.
 * Demuestra el uso de Polimorfismo para tratar las entidades de forma común
 * y {@code instanceof} para aplicar lógica diferenciada.
 *
 * @author Benjamin Fernández-Niño
 * @version 1.0
 */
public class GestorEntidades {

    /**
     * Colección genérica que almacena diferentes tipos de entidades que
     * cumplen con el contrato Registrable.
     */
    private final List<Registrable> registros;

    /**
     * Constructor que inicializa la colección y carga los registros de prueba.
     */
    public GestorEntidades() {
        this.registros = new ArrayList<>();
        inicializarRegistrosDePrueba();
    }

    /**
     * Carga un conjunto inicial de {@link UnidadOperativa}, {@link Empleado} y
     * {@link Proveedor} en la colección.
     */
    private void inicializarRegistrosDePrueba() {
        // 1. Unidades Operativas (cargadas desde archivo, GestorUnidades)
        List<UnidadOperativa> unidades = GestorUnidades.crearUnidadesDePrueba();
        this.registros.addAll(unidades);

        // 2. Nuevas Entidades (creadas directamente)
        this.registros.add(new Empleado("12345678-9", "Juan Pérez", "Jefe de Producción"));
        this.registros.add(new Proveedor("98765432-1", "Servicios Marinos S.A.", "Transporte y Logística"));
        this.registros.add(new Empleado("11223344-5", "Ana Soto", "Analista de Calidad"));
    }

    /**
     * Agrega una entidad que implemente {@link Registrable} a la colección.
     *
     * @param registro El objeto a agregar (puede ser CentroCultivo, Empleado, Proveedor, etc.).
     */
    public void agregarRegistro(Registrable registro) {
        this.registros.add(registro);
    }

    /**
     * Recorre la colección, utiliza el Polimorfismo para obtener el resumen
     * de cada entidad, y usa {@code instanceof} para aplicar lógica específica.
     *
     * @return Una cadena formateada con todos los registros y su información.
     */
    public String listarRegistros() {
        StringBuilder sb = new StringBuilder("=== REGISTROS UNIFICADOS SALMONTT ===\n\n");

        for (Registrable r : registros) {
            // Polimorfismo: Llamada a mostrarResumen()
            sb.append(r.mostrarResumen()).append("\n");

            // Uso de instanceof para diferenciar el tipo de objeto
            if (r instanceof Empleado) {
                Empleado e = (Empleado) r; // Downcasting para acceder a métodos específicos
                sb.append("   -> Lógica interna de EMPLEADO (Cargo: ").append(e.getCargo()).append(")\n");
            } else if (r instanceof Proveedor) {
                sb.append("   -> Lógica interna de PROVEEDOR\n");
            } else if (r instanceof UnidadOperativa) {
                sb.append("   -> Lógica interna de UNIDAD OPERATIVA\n");
            }

            sb.append("--------------------------------------------------\n");
        }
        sb.append("Total de entidades registradas: ").append(registros.size());
        return sb.toString();
    }
}