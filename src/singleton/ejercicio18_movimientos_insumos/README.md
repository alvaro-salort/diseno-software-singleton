# Ejercicio 18: Boticario Real de Athelas (Registro de Insumos)

### Consigna y Restricciones Técnicas
* Problema: Los depósitos, consultorios y laboratorios necesitan un registro unificado para controlar entradas y salidas de insumos médicos, impidiendo modificaciones o remociones arbitrarias del historial.
* Restricciones: Instancia única, validación de cantidades positivas, restricción de egresos superiores al saldo disponible e inmutabilidad de los movimientos registrados.

### Ambientación: La Reserva de Hoja de Reyes
La Athelas es la planta curativa más valiosa de Gondor. Su flujo desde los valles hasta las salas de cirugía debe registrarse en un libro inmutable. Cada sector (Botica, Cirugía, Campamento) asienta sus ingresos y retiros en la misma lista central, garantizando que nadie pueda retirar más hojas de las que existen en reserva.

### Clases del Paquete
* RegistroMovimientosInsumosMinasTirith.java: Singleton que procesa movimientos de entrada/salida, calcula saldos acumulados y protege la bitácora.
* MainEjercicio18.java: Simulación de carga inicial de insumos y egresos simultáneos desde diferentes sectores de curación.

### Salida en consola

![Salida del ejercicio](salida_ejercicio18.png)
