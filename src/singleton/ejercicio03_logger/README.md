# Ejercicio 03: Crónicas de Minas Tirith (Logger)

### Consigna y Restricciones Técnicas
* Problema: Registrar eventos, advertencias y fallas en un archivo o flujo de texto centralizado sin generar bloqueos ni corrupción de registros por aperturas independientes.
* Restricciones: Instancia única gestionada rígidamente, invocación a través de punto de acceso estático/único, registro por niveles de severidad (INFO, WARNING, ERROR) y añadido automático de marcas temporales (timestamps).

### Ambientación: Los Pergaminos de la Torre Blanca
En Minas Tirith, cada avistamiento en los Campos del Pelennor y cada alerta de las almenaras debe registrarse en el gran pergamino oficial. Un único Cronista Real añade la hora exacta y la gravedad del suceso, ordenando la información de la ciudadela.

### Clases del Paquete
* NivelSeveridad.java: Enumerador con los niveles INFO, WARNING y ERROR.
* CronistaMinasTirith.java: Singleton que formatea los mensajes con fecha/hora y canaliza la salida de forma ordenada.
* MainEjercicio03.java: Simulación cliente que envía alertas de los centinelas y valida el registro cronológico centralizado.

### Salida en consola

![Salida del ejercicio](salida_ejercicio03.png)
