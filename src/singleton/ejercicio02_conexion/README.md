# Ejercicio 02: Enlace Único de los Palantíri

### Consigna y Restricciones Técnicas
* Problema: Abrir y cerrar constantemente conexiones físicas a un repositorio de datos reduce el rendimiento operativo. Se requiere un canal centralizado que controle y mantenga activo el acceso al recurso.
* Restricciones: Objeto gestor no duplicable, canal compartido para operaciones de consulta y actualización, y control del estado de sincronización de la conexión.

### Ambientación: La Piedra Vidente de Orthanc
Alinear un Palantír exige una enorme concentración y energía. Abrir múltiples vínculos fragmentaría la visión y agotaría al observador; por ello, toda consulta estratégica sobre el movimiento de huestes en la Tierra Media debe fluir por un único canal activo y centralizado.

### Clases del Paquete
* GestorConexionPalantir.java: Singleton que simula el establecimiento del canal vidente y centraliza las operaciones sobre la piedra.
* MainEjercicio02.java: Simulación donde distintos módulos de inteligencia militar operan sobre la misma piedra sin duplicar conexiones físicas.

### Salida en consola

![Salida del ejercicio](salida_ejercicio02.png)
