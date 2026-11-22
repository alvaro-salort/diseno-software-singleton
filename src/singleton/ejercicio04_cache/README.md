# Ejercicio 04: Depósito Élfico de Rivendell (Caché)

### Consigna y Restricciones Técnicas
* Problema: Almacenar entidades consultadas frecuentemente en una estructura en memoria compartida para evitar consultas repetitivas al servidor principal bajo espacio limitado.
* Restricciones: Inicialización diferida (Lazy), operaciones de almacenamiento, recuperación y eliminación por clave única, validación de existencia y política de capacidad máxima con desalojo de entradas.

### Ambientación: Las Provisiones del Último Hogar
En Rivendell, las reliquias y provisiones de paso rápido se mantienen a mano en un depósito reservado. Dado que el espacio en los aposentos de Imladris es finito, cuando se alcanza el límite de capacidad, los registros menos solicitados deben retirar sus reservas para dar lugar a nuevos dones.

### Clases del Paquete
* DepositoRivendell.java: Singleton que implementa la caché con límite estricto de capacidad (desalojo por antigüedad/LRU) y métodos sincronizados.
* MainEjercicio04.java: Banco de pruebas que inserta perfiles de viajeros hasta sobrepasar la capacidad máxima para verificar el desalojo y la consistencia.

### Salida en consola

![Salida del ejercicio](salida_ejercicio04.png)
