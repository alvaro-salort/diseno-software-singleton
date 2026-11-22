# Ejercicio 16: Protocolo de las Casas de Curación (Configuración Hospital)

### Consigna y Restricciones Técnicas
* Problema: Módulos de recepción y consultorios médicos requieren acceder a la configuración del establecimiento (horarios de atención y duración de turnos), garantizando que la inicialización del servicio ocurra de forma perezosa (Lazy).
* Restricciones: Construcción de la instancia diferida hasta la primera llamada, atributos con validaciones numéricas estrictas (duración de turnos positiva, cierre posterior a apertura) y prueba de no-reconstrucción en lecturas posteriores.

### Ambientación: Las Reglas de Ioreth
Las Casas de Curación de Minas Tirith se rigen por las directivas de los sanadores reales. Dado que preparar los elixires y el espacio de atención consume tiempo, las reglas operativas se cargan en memoria únicamente cuando el primer herido cruza los umbrales de la sala de auxilio.

### Clases del Paquete
* ConfiguracionCasasCuracionMinasTirith.java: Singleton con inicialización diferida (Lazy Initialization) y validaciones de rango horario.
* MainEjercicio16.java: Demostración que verifica la instanciación tardía y el acceso compartido desde Recepción y Consultorios.

### Salida en consola

![Salida del ejercicio](salida_ejercicio16.png)
