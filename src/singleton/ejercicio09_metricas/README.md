# Ejercicio 09: Red de Espías de Orthanc (Métricas)

### Consigna y Restricciones Técnicas
* Problema: Recopilar contadores de operaciones y latencias desde componentes distribuidos bajo alta carga, evitando bloqueos globales excesivos y desbordamientos de memoria.
* Restricciones: Sincronización de hilos optimizada (bloqueos finos o contadores atómicos), exportación consolidada de datos y estrategia de control de capacidad o limpieza ante umbrales.

### Ambientación: Las Marcas de Guerra de Saruman
Saruman supervisa el conteo de tropas, marchas y avistamientos reportado por cuervos y espías en Isengard. Para evitar saturar la torre de Orthanc, las métricas se acumulan de forma atómica y los contadores se limpian al alcanzar límites prestablecidos.

### Clases del Paquete
* MonitorMetricasOrthanc.java: Singleton de alto rendimiento con acumuladores atómicos y purga automática por capacidad.
* MainEjercicio09.java: Dispara hilos en paralelo simulando reportes simultáneos de vigilancia y exporta el informe final consolidado.

### Salida en consola

![Salida del ejercicio](salida_ejercicio09.png)
