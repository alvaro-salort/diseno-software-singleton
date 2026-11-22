# Ejercicio 07: Pergaminos de Guerra de Gondor (Cola Concurrente)

### Consigna y Restricciones Técnicas
* Problema: Coordinar la recepción de trabajos enviados concurrentemente hacia una impresora de alto volumen sin perder documentos, duplicar tareas ni generar condiciones de carrera.
* Restricciones: Estructura de cola encapsulada dentro de la instancia Singleton, mecanismos de seguridad ante concurrencia (Thread-Safety) y procesamiento secuencial con metadatos.

### Ambientación: Los Despachos de Intendencia Militar
El escribano de guerra recibe órdenes de marcha, mapas y edictos desde todos los cuarteles de Gondor de manera simultánea. La central de impresiones encolará cada pergamino con el nombre del oficial y su prioridad, procesándolos uno a uno sin alterar el orden.

### Clases del Paquete
* DocumentoPergamino.java: Objeto de valor con título, autor, páginas y prioridad.
* ColaImpresionGondor.java: Singleton con estructura de cola concurrente thread-safe.
* MainEjercicio07.java: Simula múltiples hilos enviando órdenes de batalla y su procesamiento en orden secuencial estricto.

### Salida en consola

![Salida del ejercicio](salida_ejercicio07.png)
