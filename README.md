<p align="center">
  <img src="https://github.com/user-attachments/assets/4fe8362e-962d-4c72-8cfd-92fc16c0fbd9" alt="El Patrón Único Banner" width="100%">
</p>


> *"Un Patrón para gobernarlos a todos, un Patrón para encontrarlos,*  
> *un Patrón para atraerlos a todos y en las sombras atarlos."*  

¡Bienvenido, viajero! Este repositorio contiene la resolución integral de la ejercitación sobre el patrón creacional **Singleton** implementado en **Java**, correspondiente a la materia **Diseño de Software**.

Así como Sauron forjó en secreto y en solitario un único Anillo de Poder en las llamas del Monte del Destino para gobernar a todos los demás, la misión de este patrón es garantizar que exista **una sola instancia** de cada clase crítica y proveer un punto de acceso global e inquebrantable a lo largo de toda la ejecución del sistema.

Para la resolución de los problemas, se optó por un enfoque conceptual y temático ambientado en el universo de **El Señor de los Anillos**.

> **Nota sobre el alcance de las guías (2.E.1 y 2.E.2):**  
> El repositorio implementa directamente la especificación **2.E.2**. Al tratarse de una versión extendida que conserva los 10 problemas base de **2.E.1** e incorpora requerimientos técnicos avanzados (desalojo de memoria, validación de hardware en línea, paletas cromáticas, prioridades en colas e inversión de dependencias), cada ejercicio cubre ambas consignas en una sola arquitectura.

---

## Mapa de Contenido

| # | Ejercicio | Desafío en la Tierra Media | Mecanismo Clave (2.E.1 + 2.E.2) |
|---|---|---|---|
| **01** | `ejercicio01_configuracion` | Configuración maestra de la Comarca | *Lazy Initialization*, Constructor privado y lectura inmutable |
| **02** | `ejercicio02_conexion` | Conexión única con los Palantíri | Encapsulamiento de recurso costoso y control de enlace activo |
| **03** | `ejercicio03_logger` | Crónicas de Minas Tirith | Registro con severidad (`INFO`, `WARN`, `ERROR`) y timestamp |
| **04** | `ejercicio04_cache` | Depósito élfico de Rivendell | Caché en memoria con límite estricto de capacidad y desalojo |
| **05** | `ejercicio05_hardware` | Control del Gran Martillo de la Forja | Acceso a puerto serial y validación de estado operativo en línea |
| **06** | `ejercicio06_tema` | Alternancia Día de Lórien / Noche de Mordor | Propagación de estado visual global y paleta de colores asociada |
| **07** | `ejercicio07_cola_impresion` | Pergaminos de batalla de Gondor | Cola concurrente (*Thread-Safe*) con metadatos y prioridad |
| **08** | `ejercicio08_inyeccion_dependencias` | Comercio en Erebor sin ataduras | Refactorización: Singleton desacoplado bajo inversión de dependencias (IoC/DI) |
| **09** | `ejercicio09_metricas` | Red de espías de Saruman | Agregación de métricas de alto rendimiento y control de desbordamiento |
| **10** | `ejercicio10_auditoria` | Libro Negro de Mordor | Auditoría inmutable, sincronización multihilo y blindaje ante Reflection |

---

## Requisitos del Entorno

Asegúrate de contar con lo necesario antes de cruzar las puertas:

* **Java Development Kit (JDK):** 17 o superior
* **Herramienta de compilación:** Maven (o ejecución directa mediante IDE)
* **IDE recomendado:** IntelliJ IDEA / Eclipse / VS Code

---

## Estructura del Proyecto

El código fuente está modularizado en paquetes independientes para garantizar bajo acoplamiento:

```text
src/main/java/com/facultad/diseno/
├── MainPrincipal.java                           <-- Menú interactivo para probar cada ejercicio.
└── singleton/
    ├── ejercicio01_configuracion/
    │   ├── ConfiguracionComarca.java
    │   ├── MainEjercicio01.java
    │   └── README.md
    ├── ejercicio02_conexion/
    │   ├── GestorConexionPalantir.java
    │   ├── MainEjercicio02.java
    │   └── README.md
    ├── ...
    └── ejercicio10_auditoria/
        ├── AuditorSeguridadMordor.java
        ├── MainEjercicio10.java
        └── README.md

```

---

## Ejecución

El proyecto ofrece dos métodos para verificar las soluciones:

### 1. Menú Centralizado (Recomendado)

Ejecutá la clase principal en la raíz del proyecto para acceder a la consola interactiva:

```text
com.facultad.diseno.MainPrincipal

```

Al iniciarse, podés elegir el número del ejercicio (1 al 10) para ver la demostración de unicidad de referencias (`instanciaA == instanciaB`).

### 2. Ejecución Individual

Cada paquete contiene su propio `MainEjercicioXX.java` con pruebas específicas de aislamiento para correrse de manera independiente desde el IDE o vía Maven:

```bash
mvn exec:java -Dexec.mainClass="com.facultad.diseno.singleton.ejercicio01_configuracion.MainEjercicio01"

```

