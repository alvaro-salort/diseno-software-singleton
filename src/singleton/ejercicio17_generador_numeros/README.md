# Ejercicio 17: Turnero de las Manos del Rey (Generador de Números)

### Consigna y Restricciones Técnicas
* Problema: Tres terminales de recepción entregan números de atención administrativa de forma independiente, generando duplicados y desorden en las colas.
* Restricciones: Contador unificado encapsulado dentro de una instancia Singleton, historial de emisión por terminal y métodos de lectura sin incremento.

### Ambientación: Las Manos del Rey son Manos de Sanador
Tras la Batalla de los Campos del Pelennor, cientos de combatientes se agolpan ante las Casas de Curación buscando la atención de Aragorn y los sanadores. Las tres puertas de acceso registran el orden de llegada mediante un único contador inquebrantable, asignando un turno correlativo e irrepetible.

### Clases del Paquete
* GeneradorNumerosAtencionMinasTirith.java: Singleton que gestiona el contador correlativo y el registro de la terminal solicitante.
* MainEjercicio17.java: Simulación secuencial alternada de 20 peticiones provenientes de 3 puestos de guardia sin generar números repetidos.

### Salida en consola

![Salida del ejercicio](salida_ejercicio17.png)
