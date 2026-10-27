package singleton.ejercicio03_logger;

public class MainEjercicio03 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 03: Logger de Eventos (Minas Tirith) ===");

        CronicaMinasTirith logger1 = CronicaMinasTirith.getInstancia();
        CronicaMinasTirith logger2 = CronicaMinasTirith.getInstancia();

        System.out.println("¿Es el mismo logger?: " + (logger1 == logger2));

        logger1.info("Cambio de guardia completado.");
        logger2.warning("Sombras detectadas cerca de Osgiliath.");
        logger1.error("Ataque inminente a los muros.");
    }
}
