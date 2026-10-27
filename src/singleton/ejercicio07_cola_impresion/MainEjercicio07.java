package singleton.ejercicio07_cola_impresion;

public class MainEjercicio07 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 07: Cola de Impresión de Pergaminos ===");

        PergaminosBatallaGondor impresora1 = PergaminosBatallaGondor.getInstancia();
        PergaminosBatallaGondor impresora2 = PergaminosBatallaGondor.getInstancia();

        System.out.println("¿Es la misma cola?: " + (impresora1 == impresora2));

        impresora1.encolarDocumento(new DocumentoPergamino("estrategia_defensa.txt", "Faramir"));
        impresora2.encolarDocumento(new DocumentoPergamino("suministros_flechas.txt", "Beregond"));

        System.out.println("Pendientes: " + impresora1.getCantidadPendientes());

        impresora1.procesarSiguiente();
        impresora2.procesarSiguiente();
        impresora1.procesarSiguiente();
    }
}
