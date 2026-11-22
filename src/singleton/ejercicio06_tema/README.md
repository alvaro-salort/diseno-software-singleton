# Ejercicio 06: Visión de Lórien / Sombra de Mordor (Tema Visual)

### Consigna y Restricciones Técnicas
* Problema: Sincronizar el estado de la apariencia visual de la interfaz gráfica a través de múltiples componentes y vistas de manera inmediata al cambiar la preferencia del usuario.
* Restricciones: Singleton con control centralizado de cambios de tema, consulta global y paleta de colores asociada modificable únicamente por métodos controlados.

### Ambientación: Luz de Galadriel y Tinieblas del Monte del Destino
La atmósfera de la travesía alterna entre la luz dorada y plateada del bosque de Lothlórien y la oscuridad cenicienta de las tierras de Mordor. Al mutar el entorno, cada vista, mapa y estandarte de la interfaz debe cambiar sus tonalidades al unísono.

### Clases del Paquete
* TipoTema.java: Enum con las variantes visuales y sus paletas de color asociadas.
* GestorTemaVisual.java: Singleton que almacena y propaga el estado visual activo de manera transversal.
* MainEjercicio06.java: Demuestra cómo dos vistas independientes reflejan de inmediato el cambio de tema sin fragmentar el estado.

### Salida en consola

![Salida del ejercicio](salida_ejercicio06.png)
