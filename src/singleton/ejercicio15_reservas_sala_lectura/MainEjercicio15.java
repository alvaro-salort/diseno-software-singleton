package singleton.ejercicio15_reservas_sala_lectura;

import java.util.List;

public class MainEjercicio15 implements Runnable {

    private static final int NUM_SOLICITUDES = 35;
    private final String idSocio;

    public MainEjercicio15(String idSocio) {
        this.idSocio = idSocio;
    }

    @Override
    public void run() {
        GestorReservasRivendell gestor = GestorReservasRivendell.getInstancia();
        gestor.reservar(idSocio);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Ejercicio 15: Gestor Concurrente de Reservas (Sala de Lectura, Rivendell) ===");

        GestorReservasRivendell gestor1 = GestorReservasRivendell.getInstancia();
        GestorReservasRivendell gestor2 = GestorReservasRivendell.getInstancia();
        System.out.println("¿Es el mismo gestor?: " + (gestor1 == gestor2));

        Thread[] hilos = new Thread[NUM_SOLICITUDES];
        for (int i = 0; i < NUM_SOLICITUDES; i++) {
            String idSocio = "Socio-" + (i + 1);
            hilos[i] = new Thread(new MainEjercicio15(idSocio));
        }

        for (Thread h : hilos) {
            h.start();
        }
        for (Thread h : hilos) {
            h.join();
        }

        System.out.println("\n--- Resultado final ---");
        System.out.println("Reservas activas: " + gestor1.getReservasActivas());
        System.out.println("Lugares disponibles: " + gestor1.getLugaresDisponibles());
        System.out.println("Socios con reserva: " + gestor1.consultarSociosConReserva());

        boolean reservasValidas = gestor1.getReservasActivas() <= GestorReservasRivendell.LUGARES_TOTALES
                && gestor1.getLugaresDisponibles() >= 0;
        System.out.println("¿Reservas <= 10 y disponibilidad >= 0?: " + reservasValidas);

        int lugaresAntes = gestor1.getLugaresDisponibles();
        gestor1.cancelarReserva("Socio-Inexistente");
        System.out.println("¿Lugares tras cancelar inexistente (debe ser igual): "
                + (lugaresAntes == gestor1.getLugaresDisponibles()) + ")");
    }
}
