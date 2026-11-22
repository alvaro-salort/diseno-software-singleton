<p align="center">
  <img src="https://github.com/user-attachments/assets/d9fab266-d9a8-4735-a3fe-26394a7fe79c" alt="El Patrón Único Banner" width="100%">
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

| # | Paquete | Desafío en la Tierra Media | Mecanismo Clave y Lore LOTR |
|---|---|---|---|
| **01** | `ejercicio01_configuracion` | Configuración maestra de la Comarca | *Lazy Initialization*, constructor privado y parámetros globales de la Comarca. |
| **02** | `ejercicio02_conexion` | Conexión única con los Palantíri | Encapsulamiento de recurso costoso y control de enlace vidente activo. |
| **03** | `ejercicio03_logger` | Crónicas de Minas Tirith | Registro centralizado con niveles de severidad (`INFO`, `WARN`, `ERROR`) y timestamp. |
| **04** | `ejercicio04_cache` | Depósito élfico de Rivendell | Caché en memoria con límite estricto de capacidad y desalojo de provisiones. |
| **05** | `ejercicio05_hardware` | Control del Gran Martillo de la Forja | Acceso exclusivo a puerto físico de la fragua enana y validación de estado online. |
| **06** | `ejercicio06_tema` | Alternancia Día de Lórien / Noche de Mordor | Propagación de estado visual global y paleta cromática asociada. |
| **07** | `ejercicio07_cola_impresion` | Pergaminos de batalla de Gondor | Cola concurrente (*Thread-Safe*) con metadatos y priorización de despachos. |
| **08** | `ejercicio08_inyeccion_dependencias` | Comercio en Erebor sin ataduras | Refactorización: Singleton desacoplado bajo inversión de dependencias (IoC/DI). |
| **09** | `ejercicio09_metricas` | Red de espías de Saruman | Agregación de métricas de alto rendimiento y protección ante desbordamiento. |
| **10** | `ejercicio10_auditoria` | Libro Negro de Barad-dûr | Auditoría inmutable, multihilo y blindaje estricto ante Reflection/Serialización. |
| **11** | `ejercicio11_configuracion_biblioteca` | Encantamiento de Bruinen (Config. Imladris) | Singleton con validación estricta de atributos inmutables de la Biblioteca de Elrond. |
| **12** | `ejercicio12_registro_actividades` | Anales del Traductor (Bitácora de Runas) | Registro de eventos por sectores (Traducción, Archivo) sin exponer la colección. |
| **13** | `ejercicio13_catalogo_libros` | Catálogo de Reliquias y Tomos de Arnor | Colección compartida encapsulada con validación de códigos únicos de manuscritos. |
| **14** | `ejercicio14_gestion_prestamos` | Custodia de Reliquias de Minas Tirith | Estado compartido de préstamos con control estricto contra doble entrega de tomos. |
| **15** | `ejercicio15_reservas_sala_lectura` | Santuario de Eärendil (Reservas de Sabios) | Singleton Thread-Safe con operaciones atómicas para cupo límite de 10 sabios. |
| **16** | `ejercicio16_configuracion_hospital` | Protocolo de las Casas de Curación | *Lazy Initialization* para parámetros de apertura y duración de turnos de sanación. |
| **17** | `ejercicio17_generador_numeros` | Turnero de las Manos del Rey (Atención) | Contador secuencial único compartido entre terminales de recepción de heridos. |
| **18** | `ejercicio18_movimientos_insumos` | Boticario Real de Athelas (Insumos) | Registro inmutable de entradas y salidas con cálculo de saldo e histórico protegido. |
| **19** | `ejercicio19_cola_impresion_hospital` | Edictos de Sanación de Gondor | Cola de impresión concurrente multihilo (30 documentos / 10 hilos de médicos). |
| **20** | `ejercicio20_turnos_consultorio` | Asignador de Camillas de Pelennor | Agenda compartida con operaciones atómicas ante concurrencia masiva (20 hilos). |

---

## Requisitos del Entorno

Asegúrate de contar con lo necesario antes de cruzar las puertas:

* **Java Development Kit (JDK):** 17 o superior
* **IDE recomendado:** IntelliJ IDEA / Eclipse / VS Code (o terminal con javac/java)

---

## Estructura del Proyecto

El código fuente está modularizado en paquetes independientes:

```text
src/
├── MainPrincipal.java                           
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
        ├── LibroNegroMordor.java
        ├── MainEjercicio10.java
        └── README.md
```

---

## Ejecución

El proyecto puede ejecutarse directamente desde cualquier IDE (IntelliJ IDEA, VS Code, Eclipse) o mediante la consola con `java`/`javac`:

### 1. Menú Centralizado (Recomendado)

Ejecutá la clase principal para acceder al menú interactivo:

```text
MainPrincipal
```

### 2. Ejecución Individual

Cada paquete contiene su propio `MainEjercicioXX.java` para probarse de forma independiente desde el IDE o por terminal.

---

## Capturas de ejecución

Cada README de ejercicio incluye la salida individual en `salida_ejercicioXX.png` y `salida_ejercicioXX.txt`. La ejecución completa de los 20 ejercicios está en `salida_consola.txt` y `salida_consola.png`.


