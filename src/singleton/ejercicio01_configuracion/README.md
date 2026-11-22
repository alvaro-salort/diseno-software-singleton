# Ejercicio 01: Configuración Maestra de la Comarca

### Consigna y Restricciones Técnicas
* Problema: Una aplicación modular necesita cargar propiedades de configuración clave-valor desde un archivo maestro al inicio de su ejecución, evitando lecturas redundantes de E/S e inconsistencias en memoria.
* Restricciones: Constructor privado, método estático público para obtención de la referencia, instanciación perezosa (Lazy Initialization) y mecanismo de lectura inmutable por clave.

### Ambientación: El Libro Blanco de Bolsón Cerrado
Las costumbres de la Comarca (el calendario de fiestas, los turnos de los Oficiales Fronterizos y las normas del Alcalde de Cavada Grande) se conservan en un único tomo maestro. Cualquier aldea o puesto de guardia debe consultar las mismas reglas sin duplicar pergaminos ni distorsionar la ley hobbit.

### Clases del Paquete
* ConfiguracionComarca.java: Singleton que encapsula el mapa de parámetros cargado una sola vez y expone lecturas seguras.
* MainEjercicio01.java: Cliente de prueba que simula consultas desde Bolsón Cerrado y Delagua, comprobando la igualdad de referencias (instA == instB).

### Salida en consola

![Salida del ejercicio](salida_ejercicio01.png)
