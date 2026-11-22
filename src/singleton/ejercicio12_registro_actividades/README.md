# Ejercicio 12: Anales del Traductor (Registro de Actividades)

### Consigna y Restricciones Técnicas
* Problema: Múltiples sectores (Traducción, Archivos, Consultas) registran operaciones de forma independiente, dificultando la reconstrucción cronológica de los eventos del sistema.
* Restricciones: Instancia única obligatoria, incorporación de eventos con marca de tiempo (LocalDateTime), sector de origen y descripción. Exponer filtrado por sector y conteo total protegiendo la colección interna contra modificaciones externas.

### Ambientación: Los Anales de Imladris
En la Casa de Elrond, los escribas y traductores registran cada lectura de pergaminos antiguos, traducciones del Cirth y revisión de mapas en una única crónica unificada. No se permite el uso de clases puramente estáticas: todo evento fluye hacia el libro maestro de la memoria élfica.

### Clases del Paquete
* RegistroActividadesBiblioteca.java: Singleton que administra la lista privada de eventos y ofrece consultas inmutables.
* MainEjercicio12.java: Simulación cliente donde distintos escribas asientan movimientos simultáneos y consultan el historial filtrado.

### Salida en consola

![Salida del ejercicio](salida_ejercicio12.png)
