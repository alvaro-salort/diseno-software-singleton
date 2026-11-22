# Ejercicio 20: Asignador de Camillas de Pelennor (Turnos Concurrentes)

### Consigna y Restricciones Técnicas
* Problema: Puestos de atención independientes solicitan la reserva de horarios de profesionales o camillas al mismo tiempo, arriesgando dobles asignaciones sobre el mismo bloque temporal.
* Restricciones: Operaciones atómicas de verificación y asignación, estructura de agenda compartida, simulación de alta concurrencia (mínimo 20 hilos compitiendo por el mismo turno) donde solo una solicitud sea exitosa.

### Ambientación: Puestos de Socorro en los Campos del Pelennor
Durante la batalla, múltiples sanadores intentan asignar a los heridos graves las pocas camillas y médicos disponibles en horarios específicos. Al competir 20 puestos por el mismo turno médico, la arquitectura atómica del Singleton asegura que exactamente una solicitud sea aprobada y las otras 19 sean rechazadas con elegancia.

### Clases del Paquete
* GestorTurnosCasasCuracion.java: Singleton que encapsula la agenda de profesionales y ejecuta reservas atómicas en entornos concurrentes.
* MainEjercicio20.java: Prueba de estrés con 20 hilos lanzados simultáneamente hacia un único turno, confirmando la asignación exclusiva.

### Salida en consola

![Salida del ejercicio](salida_ejercicio20.png)
