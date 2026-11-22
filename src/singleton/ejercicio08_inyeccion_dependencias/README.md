# Ejercicio 08: Bóvedas de Erebor (Inyección de Dependencias)

### Consigna y Restricciones Técnicas
* Problema: Desacoplar un Singleton rígido consumido mediante invocaciones estáticas globales directas para permitir pruebas unitarias con dobles de prueba e inversión de dependencias.
* Restricciones: Conservar la restricción de instancia única en el proceso, definir abstracciones/interfaces para la pasarela e inyectar la referencia a través de los constructores de las clases consumidoras.

### Ambientación: El Tesoro de la Montaña Solitaria
El banco de Erebor procesa intercambios de oro y gemas. Para evitar que los mercantes queden acoplados de forma rígida a las llamadas de la bóveda, se establece un contrato mercantil (interfaz). Los puestos comerciales reciben la bóveda por inyección, facilitando simulaciones y auditorías.

### Clases del Paquete
* IPasarelaBoveda.java: Interfaz que abstrae las operaciones monetarias.
* PasarelaBovedaErebor.java: Implementación Singleton que respeta la interfaz.
* ServicioComercial.java: Consumidor que recibe la instancia a través del constructor (IoC/DI).
* MainEjercicio08.java: Demuestra el funcionamiento desacoplado con la pasarela real y la facilidad de probar con un doble de prueba.

### Salida en consola

![Salida del ejercicio](salida_ejercicio08.png)
