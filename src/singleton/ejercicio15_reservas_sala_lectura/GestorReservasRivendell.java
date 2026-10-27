package singleton.ejercicio15_reservas_sala_lectura;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorReservasRivendell {

    private static GestorReservasRivendell instancia;

    public static final int LUGARES_TOTALES = 10;
    private int lugaresDisponibles;
    private final Map<String, String> reservasActivas;

    private GestorReservasRivendell() {
        this.lugaresDisponibles = LUGARES_TOTALES;
        this.reservasActivas = new HashMap<>();
    }

    public static synchronized GestorReservasRivendell getInstancia() {
        if (instancia == null) {
            instancia = new GestorReservasRivendell();
        }
        return instancia;
    }

    public synchronized boolean reservar(String idSocio) {
        if (reservasActivas.containsKey(idSocio)) {
            System.out.println("[Socio " + idSocio + "] RECHAZADO: Ya tiene una reserva activa.");
            return false;
        }
        if (lugaresDisponibles <= 0) {
            System.out.println("[Socio " + idSocio + "] RECHAZADO: No quedan lugares disponibles.");
            return false;
        }
        lugaresDisponibles--;
        String asiento = "Asiento " + (LUGARES_TOTALES - lugaresDisponibles);
        reservasActivas.put(idSocio, asiento);
        System.out.println("[Socio " + idSocio + "] RESERVA ACEPTADA: " + asiento
                + " (lugares restantes: " + lugaresDisponibles + ")");
        return true;
    }

    public synchronized boolean cancelarReserva(String idSocio) {
        if (!reservasActivas.containsKey(idSocio)) {
            System.out.println("[Socio " + idSocio + "] RECHAZADO: No existe reserva para cancelar.");
            return false;
        }
        reservasActivas.remove(idSocio);
        lugaresDisponibles++;
        System.out.println("[Socio " + idSocio + "] Reserva cancelada. Lugar recuperado."
                + " (lugares disponibles: " + lugaresDisponibles + ")");
        return true;
    }

    public synchronized int getLugaresDisponibles() {
        return lugaresDisponibles;
    }

    public synchronized int getReservasActivas() {
        return reservasActivas.size();
    }

    public synchronized List<String> consultarSociosConReserva() {
        return new ArrayList<>(reservasActivas.keySet());
    }
}
