![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# Sumativa 3: Integrando Interfaces, Colecciones y GUI – Desarrollo Orientado a Objetos I

## Autor del proyecto
- **Nombre completo:** Benjamín Andrés Fernández-Niño Morales
- **Sección:** 003A
- **Carrera:** Analista Programador Computacional
- **Sede:** Modalidad Online


---

## 🚀 Descripción del Proyecto: SalmonttApp – Semana 8

**SalmonttApp** es la evolución final del sistema de gestión, enfocado en la unificación de entidades y la interacción con el usuario a través de una interfaz visual simple.

En esta entrega se aplicaron los siguientes principios clave de la Programación Orientada a Objetos (POO):

### 🔑 Conceptos Centrales

* **Interfaz de Contrato:** Definición de la interfaz `Registrable` para establecer un comportamiento común (`mostrarResumen()`) entre todas las entidades gestionables.
* **Polimorfismo Avanzado:** Uso de una colección unificada (`List<Registrable>`) que almacena objetos de distintas jerarquías (Unidades Operativas, Empleados, Proveedores).
* **Identificación en Tiempo de Ejecución:** Uso del operador `instanceof` para diferenciar tipos de objetos dentro de la colección y aplicar lógica específica (e.g., *downcasting* seguro para acceder al cargo de un `Empleado`).
* **Excepciones Personalizadas:** Implementación de la excepción `DatosInvalidosException` para manejar y comunicar errores de validación en los constructores de las clases del modelo (`UnidadOperativa`, `Persona`, etc.).
* **Interfaz Gráfica (GUI) Básica:** Implementación de un menú simple utilizando `JOptionPane` para la entrada de datos (`Empleado`, `Proveedor`) y la visualización de los registros.

---

## 📂 Estructura General del Proyecto

```plaintext
Sem8_POO_BenjaminFernandezNino/
├── src/
│   ├── model/
│   │   ├── DatosInvalidosException.java   <-- Excepción Personalizada
│   │   ├── Registrable.java              <-- Interfaz de Contrato
│   │   ├── UnidadOperativa.java
│   │   ├── Persona.java
│   │   ├── CentroCultivo.java
│   │   ├── PlantaProceso.java
│   │   ├── Empleado.java                 <-- Nueva Entidad
│   │   └── Proveedor.java                <-- Nueva Entidad
│   ├── data/
│   │   ├── GestorUnidades.java           <-- Carga de archivos (Utilidad)
│   │   └── GestorEntidades.java          <-- Colección unificada List<Registrable>
│   └── ui/
│       └── Main.java                     <-- Punto de entrada y GUI (JOptionPane)
└── README.md

🛠️ Requisitos del Sistema

    Java JDK 17 o superior

    IntelliJ IDEA (recomendado) o cualquier IDE compatible con Java.

    Archivos de datos: centros.txt y plantas.txt deben estar accesibles en el classpath.

💻 Instrucciones para Compilar y Ejecutar

El sistema se ejecuta a través de la clase ui.Main e inicia inmediatamente la interfaz gráfica con JOptionPane.
Opción Recomendada – IntelliJ IDEA

    Abre IntelliJ IDEA y selecciona Open → carpeta del proyecto.

    Verificación de Recursos: Asegúrate de que los archivos .txt (o la carpeta resources/ que los contiene) estén marcados como "Resources Root" para que el ClassLoader pueda encontrarlos.

    Abre la clase ui.Main.

    Haz clic en el botón verde Run o presiona Shift + F10.

Flujo de Ejecución

    El sistema inicializa la clase GestorEntidades, que a su vez llama a GestorUnidades para precargar las unidades operativas.

    Aparecerá el menú principal de JOptionPane.

    Utiliza las opciones 1 y 2 para ingresar nuevos objetos, probando el manejo de la DatosInvalidosException si ingresas campos vacíos.

    Utiliza la opción 3 para mostrar el reporte polimórfico de todas las entidades.

Bash

# Ejemplo (solo si la ejecución es por terminal)
java -cp "ruta/a/clases;ruta/a/recursos" ui.Main

Repositorio GitHub: [https://github.com/befernandezninoduoc/Sem8_POO_BenjaminFernandezNino.git] Fecha de entrega: [14/12/2025]
/
© Duoc UC | Escuela de Informática y Telecomunicaciones | Sumativa 3: Integrando Interfaces, Colecciones y GUI.