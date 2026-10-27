package singleton.ejercicio09_metricas;

public class MainEjercicio09 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 09: Métricas de Rendimiento (Saruman) ===");

        RedEspiasSaruman colector1 = RedEspiasSaruman.getInstancia();
        RedEspiasSaruman colector2 = RedEspiasSaruman.getInstancia();

        System.out.println("¿Es el mismo colector?: " + (colector1 == colector2));

        colector1.incrementarContador("avistamiento.jinetes_rohan");
        colector1.incrementarContador("avistamiento.jinetes_rohan");
        colector2.incrementarContador("avistamiento.jinetes_rohan");

        colector2.incrementarContador("mensajes.cuervos_despachados");

        colector1.imprimirResumen();
    }
}
