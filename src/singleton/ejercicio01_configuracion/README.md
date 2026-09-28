# Ejercicio 01: Configuración maestra de la Comarca

En la Tierra Media, La Comarca es la pacífica región donde habitan los hobbits. Para que toda la comunidad conviva en armonía, deben respetarse costumbres y directivas comunes, tales como el nombre del alcalde oficial, las raciones obligatorias del segundo desayuno o el tabaco preferido de la zona. Si cada rincón de La Comarca intentara leer y crear sus propias normas de forma independiente, desperdiciaríamos recursos y podríamos generar datos contradictorios. El desafío es cargar esta configuración maestra una sola vez y permitir que cualquier habitante o módulo del sistema pueda consultarla desde un único lugar.

## Justificación
Para resolver este problema, implementé el patrón **Singleton**:
- Declaré el constructor como privado (`private ConfiguracionComarca()`), impidiendo que otras clases puedan crear copias accidentales mediante el operador `new`.
- Implementé el método estático `getInstancia()`, el cual crea la instancia únicamente cuando se solicita por primera vez (*inicialización diferida*) y devuelve siempre esa misma referencia en las llamadas siguientes.
