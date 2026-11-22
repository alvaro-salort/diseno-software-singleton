# Ejercicio 11: Encantamiento de Bruinen (Configuración de Imladris)

### Consigna y Restricciones Técnicas
* Problema: Una aplicación de escritorio para la biblioteca necesita compartir parámetros generales (nombre de la institución, límite de tomos por sabio y plazo de consulta) entre los módulos de préstamos y lectura sin desincronizar los valores.
* Restricciones: Constructor privado, punto de acceso global mediante método estático público, atributos privados inmutables (rechazar valores nulos, vacíos o menores/iguales a cero) y comprobación de identidad entre módulos.

### Ambientación: Las Aguas del Bruinen
Elrond protege las fronteras de Imladris invocando el poder del río Bruinen bajo decretos antiguos. Cualquier sabio que consulte o retire manuscritos de la Gran Biblioteca debe someterse al mismo conjunto inalterable de reglas fijadas desde la Segunda Era.

### Clases del Paquete
* ConfiguracionBibliotecaRivendell.java: Singleton que valida y expone los parámetros institucionales inmutables.
* MainEjercicio11.java: Cliente de prueba que invoca la configuración desde los módulos de Préstamos y Consultas, verificando que operan sobre la misma referencia (instA == instB).

### Salida en consola

![Salida del ejercicio](salida_ejercicio11.png)
