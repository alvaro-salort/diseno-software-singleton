# Ejercicio 14: Custodia de Reliquias de Minas Tirith (Gestión de Préstamos)

### Consigna y Restricciones Técnicas
* Problema: Dos mostradores de atención independientes pueden registrar préstamos sobre la misma unidad física simultáneamente si no comparten un administrador de estado centralizado.
* Restricciones: Control estricto de ejemplares identificados individualmente. Rechazar préstamos sobre unidades ya prestadas y validar que las devoluciones correspondan a registros activos.

### Ambientación: La Bóveda de los Bibliotecarios Reales
En la Torre de Ecthelion, los tomos únicos (como el Relato de Isildur) están custodiados por el bibliotecario mayor. Múltiples guardianes pueden recibir solicitudes, pero solo un centro de control concede la salida física de un texto histórico, impidiendo que dos caballeros se atribuyan la misma copia.

### Clases del Paquete
* GestorPrestamosMinasTirith.java: Singleton que rastrea el estado activo de cada ejemplar e impone las reglas de negocio sobre préstamos y devoluciones.
* MainEjercicio14.java: Banco de pruebas que simula solicitudes cruzadas entre el Mostrador Norte y el Mostrador Sur, demostrando el bloqueo de duplicados.

### Salida en consola

![Salida del ejercicio](salida_ejercicio14.png)
