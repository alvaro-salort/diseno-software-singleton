# Ejercicio 15: Santuario de Eärendil (Reservas Concurrentes)

### Consigna y Restricciones Técnicas
* Problema: Un recurso de capacidad limitada (10 lugares) recibe peticiones simultáneas desde múltiples puestos de atención en paralelo, arriesgando sobre-reservas si no se sincroniza la disponibilidad.
* Restricciones: Inicialización e interfaz Thread-Safe, verificaciones y reservas ejecutadas como operaciones atómicas, simulación de al menos 30 hilos concurrentes y validación de límites (0 ≤ cupo ≤ 10).

### Ambientación: La Cámara de la Estrella
El rincón más sagrado de la biblioteca dispone de espacio únicamente para 10 sabios traduciendo simultáneamente bajo la luz de Eärendil. Múltiples consejeros (hilos de ejecución) intentan asegurar un asiento para sus señores al mismo tiempo; la arquitectura garantiza que jamás se supere el límite sagrado de 10 plazas.

### Clases del Paquete
* SantuarioEarendil.java: Singleton concurrente que utiliza sincronización atómica para la reserva y cancelación de lugares.
* MainEjercicio15.java: Ejecutable multihilo (ExecutorService) que dispara 30 solicitudes en paralelo para verificar la protección del cupo máximo.

### Salida en consola

![Salida del ejercicio](salida_ejercicio15.png)
