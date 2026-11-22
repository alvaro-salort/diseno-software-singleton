# Ejercicio 05: El Gran Martillo de la Forja (Hardware)

### Consigna y Restricciones Técnicas
* Problema: Controlar el acceso exclusivo a un puerto serial o dispositivo de hardware único para evitar comandos simultáneos que provoquen fallas mecánicas o de comunicación.
* Restricciones: Unicidad absoluta de la referencia en memoria, exclusión mutua de comandos y validación previa del estado de disponibilidad (online) antes de procesar una instrucción.

### Ambientación: El Yunque Maestro de los Enanos
En las fraguas bajo la montaña, el gran martillo mecánico opera sobre un único yunque maestro. Si dos herreros activaran la palanca al mismo tiempo sin verificar si el mecanismo de vapor está listo, la maquinaria colapsaría. Un solo controlador regula cada golpe.

### Clases del Paquete
* ControladorMartilloForja.java: Singleton que supervisa el estado del enlace, valida la disponibilidad en línea del dispositivo y envía secuencias de impacto.
* MainEjercicio05.java: Simula dos puestos de trabajo intentando emitir instrucciones y comprueba la verificación de estado previo.

### Salida en consola

![Salida del ejercicio](salida_ejercicio05.png)
