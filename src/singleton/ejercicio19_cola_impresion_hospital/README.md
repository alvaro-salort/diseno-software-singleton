# Ejercicio 19: Edictos de Sanación de Gondor (Cola Concurrente Hospital)

### Consigna y Restricciones Técnicas
* Problema: Un entorno multihilo envía trabajos de impresión hacia un recurso compartido. Se requiere separar la creación segura del Singleton de la sincronización necesaria para encolar y desencolar tareas sin pérdidas.
* Restricciones: Creación e interacción Thread-Safe, procesamiento FIFO secuencial de al menos 30 documentos enviados por 10 hilos en paralelo.

### Ambientación: La Imprenta de las Casas de Salud
Los médicos de Gondor emiten recetas, partes de alta y decretos de cuarentena en medio de la emergencia. Los asistentes (10 hilos en paralelo) envían 30 edictos urgentes a la única prensa de la ciudadela. El Singleton coordina la cola para que cada documento se imprima una sola vez sin traspapelar registros.

### Clases del Paquete
* GestorImpresionHospitalMinasTirith.java: Singleton multihilo que gestiona una cola segura de impresión con reporte de trabajos procesados.
* MainEjercicio19.java: Ejecutable con concurrencia masiva que verifica el procesamiento sin duplicados ni pérdida de tareas.

### Salida en consola

![Salida del ejercicio](salida_ejercicio19.png)
