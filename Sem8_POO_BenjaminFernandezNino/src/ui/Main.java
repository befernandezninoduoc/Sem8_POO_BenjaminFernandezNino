package ui;

import data.GestorEntidades;
import model.DatosInvalidosException;
import model.Empleado;
import model.Proveedor;
import javax.swing.JOptionPane;

/**
 * Aplicación principal SalmonttApp, encargada de iniciar el sistema y
 * proveer una interfaz gráfica básica mediante {@link JOptionPane} para
 * interactuar con las {@link model.Registrable entidades}.
 *
 * @author Benjamin Fernández-Niño
 * @version 1.0
 */
public class Main {

    private static final GestorEntidades gestor = new GestorEntidades();

    /**
     * Ejecuta el bucle principal de la aplicación con la interfaz gráfica (GUI).
     */
    public static void ejecutarAppGUI() {
        JOptionPane.showMessageDialog(null,
                "Bienvenido al Sistema de Gestión Salmontt\nIniciando carga de datos...",
                "Sistema Salmontt",
                JOptionPane.INFORMATION_MESSAGE);

        int opcion;
        do {
            String menu = "Seleccione una opción:\n"
                    + "1. Ingresar Nuevo Empleado\n"
                    + "2. Ingresar Nuevo Proveedor\n"
                    + "3. Mostrar Todos los Registros\n"
                    + "0. Salir del Sistema";

            String input = JOptionPane.showInputDialog(null, menu, "Menú Principal", JOptionPane.PLAIN_MESSAGE);

            if (input == null) {
                opcion = 0;
            } else {
                try {
                    opcion = Integer.parseInt(input.trim());
                } catch (NumberFormatException e) {
                    opcion = -1;
                }
            }

            switch (opcion) {
                case 1:
                    ingresarEmpleado();
                    break;
                case 2:
                    ingresarProveedor();
                    break;
                case 3:
                    mostrarRegistros();
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema Salmontt.", "Sistema Salmontt", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.", "Error de Opción", JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion != 0);
    }

    private static void ingresarEmpleado() {
        try {
            String rut = JOptionPane.showInputDialog("Ingrese RUT del Empleado (Ej: 12345678-9):");
            if (rut == null) return;
            String nombre = JOptionPane.showInputDialog("Ingrese Nombre del Empleado:");
            if (nombre == null) return;
            String cargo = JOptionPane.showInputDialog("Ingrese Cargo del Empleado:");
            if (cargo == null) return;

            Empleado nuevoEmpleado = new Empleado(rut, nombre, cargo);
            gestor.agregarRegistro(nuevoEmpleado);
            JOptionPane.showMessageDialog(null, "✅ Empleado agregado:\n" + nuevoEmpleado.mostrarResumen(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (DatosInvalidosException e) { // <-- Captura la excepción de negocio
            JOptionPane.showMessageDialog(null, "❌ Error al ingresar empleado: " + e.getMessage(), "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void ingresarProveedor() {
        try {
            String rut = JOptionPane.showInputDialog("Ingrese RUT/Razón Social del Proveedor:");
            if (rut == null) return;
            String nombre = JOptionPane.showInputDialog("Ingrese Nombre del Proveedor:");
            if (nombre == null) return;
            String rubro = JOptionPane.showInputDialog("Ingrese Rubro (Ej: Pesca, Logística):");
            if (rubro == null) return;

            Proveedor nuevoProveedor = new Proveedor(rut, nombre, rubro);
            gestor.agregarRegistro(nuevoProveedor);
            JOptionPane.showMessageDialog(null, "✅ Proveedor agregado:\n" + nuevoProveedor.mostrarResumen(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (DatosInvalidosException e) { // <-- Captura la excepción de negocio
            JOptionPane.showMessageDialog(null, "❌ Error al ingresar proveedor: " + e.getMessage(), "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void mostrarRegistros() {
        String lista = gestor.listarRegistros();
        JOptionPane.showMessageDialog(null, lista, "Resumen de Entidades Registradas", JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * Método principal.
     */
    public static void main(String[] args) {
        ejecutarAppGUI();
    }
}