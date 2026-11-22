# Ejercicio 10: Libro Negro de Barad-dûr (Auditoría Inmutable)

### Consigna y Restricciones Técnicas
* Problema: Registrar una traza inmutable y cronológica de eventos críticos de seguridad de grado empresarial, garantizando consistencia en entornos multihilo avanzados.
* Restricciones: Estado inalterable de auditoría, sincronización multihilo y blindaje técnico del Singleton contra intentos de duplicación o ruptura mediante mecanismos de Reflexión (Reflection) y Serialización.

### Ambientación: Las Ordenanzas Inalterables del Señor Oscuro
En la Torre Oscura, cada modificación de privilegios y acceso a las bóvedas se asienta en el Libro de Hierro. Ningún capitán puede borrar una entrada pasada y ningún intruso puede invocar un segundo libro: la arquitectura destruye cualquier intento de duplicación no autorizada.

### Clases del Paquete
* EventoSeguridad.java: Registro inmutable con identificador de sesión, acción y timestamp.
* AuditorLibroNegro.java: Singleton blindado contra accesos por Reflexión y concurrencia pesada.
* MainEjercicio10.java: Simula operadores registrando eventos de alta seguridad y somete a prueba la barrera defensiva contra intentos de instanciación reflectiva.

### Salida en consola

![Salida del ejercicio](salida_ejercicio10.png)
