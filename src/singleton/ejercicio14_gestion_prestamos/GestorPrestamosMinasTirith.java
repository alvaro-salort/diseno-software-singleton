package singleton.ejercicio14_gestion_prestamos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorPrestamosMinasTirith {

    private static GestorPrestamosMinasTirith instancia;

    public static class Prestamo {
        private final String idEjemplar;
        private final String socio;
        private final LocalDate fecha;

        public Prestamo(String idEjemplar, String socio, LocalDate fecha) {
            this.idEjemplar = idEjemplar;
            this.socio = socio;
            this.fecha = fecha;
        }

        public String getIdEjemplar() {
            return idEjemplar;
        }

        public String getSocio() {
            return socio;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        @Override
        public String toString() {
            return "Ejemplar " + idEjemplar + " -> Socio: " + socio + " (fecha: " + fecha + ")";
        }
    }

    private final Map<String, Prestamo> prestamosActivos;

    private GestorPrestamosMinasTirith() {
        this.prestamosActivos = new HashMap<>();
    }

    public static GestorPrestamosMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new GestorPrestamosMinasTirith();
        }
        return instancia;
    }

    public boolean registrarPrestamo(String idEjemplar, String socio, LocalDate fecha) {
        if (prestamosActivos.containsKey(idEjemplar)) {
            System.out.println("RECHAZADO: El ejemplar '" + idEjemplar + "' ya está prestado a "
                    + prestamosActivos.get(idEjemplar).getSocio() + ".");
            return false;
        }
        Prestamo prestamo = new Prestamo(idEjemplar, socio, fecha);
        prestamosActivos.put(idEjemplar, prestamo);
        System.out.println("PRÉSTAMO REGISTRADO: " + prestamo);
        return true;
    }

    public boolean registrarDevolucion(String idEjemplar) {
        Prestamo prestamo = prestamosActivos.remove(idEjemplar);
        if (prestamo == null) {
            System.out.println("RECHAZADO: El ejemplar '" + idEjemplar + "' no tiene un préstamo activo.");
            return false;
        }
        System.out.println("DEVOLUCIÓN REGISTRADA: " + prestamo + " - ejemplar habilitado nuevamente.");
        return true;
    }

    public List<Prestamo> consultarPrestamosSocio(String socio) {
        List<Prestamo> resultado = new ArrayList<>();
        for (Prestamo p : prestamosActivos.values()) {
            if (p.getSocio().equalsIgnoreCase(socio)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
