<img width="3780" height="1323" alt="3" src="https://github.com/user-attachments/assets/4fe8362e-962d-4c72-8cfd-92fc16c0fbd9" />



> *"Un Patrón para gobernarlos a todos, un Patrón para encontrarlos,*  
> *un Patrón para atraerlos a todos y en las sombras atarlos."*  

Bienvenido viajero! Este repositorio contiene la resolución de la guía práctica **2.E.1**, enfocada en el dominio del patrón creacional **Singleton** utilizando **Java**. 

Así como Sauron forjó en secreto un solo Anillo Único para gobernarlos a todos, la misión de este patrón es garantizar que exista una sola instancia de cada clase crítica y proveer un punto de acceso global e inquebrantable a lo largo de toda la ejecución del sistema.

Para la resolución de los ejercicios, he decidido hacerlos de forma temática y compararlos con el mundo de El Señor de los Anillos.

---

## Mapa de contenido

| # | Ejercicio | Desafío | Mecanismo Clave |
|---|---|---|---|
| **01** | `ejercicio01_configuracion` | Configuración maestra de la Comarca | *Lazy Initialization*, Constructor privado |
| **02** | `ejercicio02_conexion` | Conexión única con los Palantíri | Encapsulamiento de recurso costoso |
| **03** | `ejercicio03_logger` | Crónicas de Minas Tirith | Registro con timestamp y severidad |
| **04** | `ejercicio04_cache` | Depósito élfico de Rivendell | Caché en memoria con carga diferida |
| **05** | `ejercicio05_hardware` | Control del Gran Martillo de la Forja | Control de acceso a dispositivo serial exclusivo |
| **06** | `ejercicio06_tema` | Alternancia Día de Lorien / Noche de Mordor | Propagación de estado visual global |
| **07** | `ejercicio07_cola_impresion` | Pergaminos de batalla de Gondor | Cola segura ante concurrencia (*Thread-Safe*) |
| **08** | `ejercicio08_inyeccion_dependencias` | Comercio en Erebor sin ataduras | Refactorización: Singleton desacoplado con DI |
| **09** | `ejercicio09_metricas` | Red de espías de Saruman | Agregación de métricas de alto rendimiento |
| **10** | `ejercicio10_auditoria` | Libro Negro de Mordor | Auditoría cronológica inmutable y multihilo |

---

## Requisitos del Entorno

Asegurate de contar con lo necesario antes de cruzar las puertas:

* **Java Development Kit (JDK):** 17 o superior
* **Herramienta de compilación:** Maven (opcional si ejecutas directamente desde tu IDE)
* **IDE recomendado:** IntelliJ IDEA / Eclipse / VS Code

---

## Estructura del Código

Cada ejercicio está aislado en su propio paquete para mantener la pureza del diseño, conteniendo:
1. La clase **Singleton** con su ciclo de vida estrictamente protegido (constructores privados, protección contra clonación/reflexión donde aplica).
2. Un ejecutable (`Main`) que somete a prueba la instancia:

```text
src/main/java/com/facultad/diseno/singleton/
├── ejercicio01_configuracion/
│   ├── ConfiguradorApp.java
│   └── MainEjercicio01.java
├── ejercicio02_conexion/
│   ...
└── ejercicio10_auditoria/
