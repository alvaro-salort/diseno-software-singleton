package singleton.ejercicio20_turnos_consultorio;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class MainEjercicio20 {

    private static final int NUM_HILOS = 25;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Ejercicio 20: Administrador Concurrente de Turnos (Casas de Curación) ===");

        GestorTurnosCasasCuracion recepcion = GestorTurnosCasasCuracion.getInstancia();
        GestorTurnosCasasCuracion autoservicio = GestorTurnosCasasCuracion.getInstancia();
        System.out.println("¿Es el mismo administrador de turnos?: " + (recepcion == autoservicio));

        String profesional = "Gandalf el Blanco";
        String fecha = "2026-11-01";
        String horario = "10:00";
        recepcion.cargarHorario(profesional, fecha, horario);

        System.out.println("\nSe simulan " + NUM_HILOS + " hilos intentando reservar el mismo turno "
                + "(Gandalf, 2026-11-01, 10:00)...");

        CountDownLatch latch = new CountDownLatch(NUM_HILOS);
        AtomicInteger exitosos = new AtomicInteger(0);
        List<Thread> hilos = new ArrayList<>();

        String[] pacientes = {"Frodo", "Sam", "Merry", "Pippin", "Aragorn", "Legolas", "Gimli", "Boromir"};

        for (int i = 0; i < NUM_HILOS; i++) {
            final String paciente = pacientes[i % pacientes.length] + "-" + i;
            Thread t = new Thread(() -> {
                boolean exito = autoservicio.reservarTurno(paciente, profesional, fecha, horario);
                if (exito) {
                    exitosos.incrementAndGet();
                }
                latch.countDown();
            });
            hilos.add(t);
            t.start();
        }
        latch.await();

        System.out.println("\nTurnos reservados exitosamente: " + exitosos.get());
        System.out.println("¿Solo una solicitud resultó exitosa?: " + (exitosos.get() == 1));

        int turnoAntes = autoservicio.consultarAgenda().size();
        autoservicio.cancelarTurno("Sauron", "2026-11-01", "14:00");
        int turnoDespues = autoservicio.consultarAgenda().size();
        System.out.println("¿Cancelar inexistente no modifica agenda?: " + (turnoAntes == turnoDespues));

        autoservicio.cancelarTurno(profesional, fecha, horario);
        System.out.println("\nAgenda tras cancelar turno válido:");
        for (GestorTurnosCasasCuracion.Turno t : autoservicio.consultarAgenda()) {
            System.out.println("  " + t);
        }
    }
}
