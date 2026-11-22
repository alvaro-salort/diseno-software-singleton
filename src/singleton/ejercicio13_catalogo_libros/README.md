# Ejercicio 13: Catálogo de Reliquias de Arnor (Catálogo Compartido)

### Consigna y Restricciones Técnicas
* Problema: Dos pantallas independientes (Personal y Consulta) deben visualizar el mismo catálogo de artículos en tiempo real, evitando que los elementos incorporados en una vista no se reflejen en la otra.
* Restricciones: Singleton encapsulado que valide códigos únicos, títulos no vacíos y cantidades de ejemplares no negativas. Demostrar la actualización en tiempo real entre ambas vistas.

### Ambientación: Los Archivos del Reino del Norte
Los mapas de Arnor, los fragmentos de la espada Narsil y los manuscritos del Reino del Norte se catalogan bajo un único registro central. Cuando un archivero añade un volumen desde la trastienda de la biblioteca, la información queda visible de inmediato para los sabios del Gran Salón.

### Clases del Paquete
* CatalogoLibrosGondor.java: Singleton que gestiona la colección interna de manuscritos y previene duplicados o inconsistencias de stock.
* MainEjercicio13.java: Demostración visual donde la pantalla del personal registra un tomo y la pantalla de consulta lo recupera al instante sin recargar datos.

### Salida en consola

![Salida del ejercicio](salida_ejercicio13.png)
