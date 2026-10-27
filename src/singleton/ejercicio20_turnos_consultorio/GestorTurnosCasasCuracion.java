package singleton.ejercicio20_turnos_consultorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorTurnosCasasCuracion {

    private static GestorTurnosCasasCuracion instancia;

    public static class Turno {
        private final String paciente;
        private final String profesional;
        private final String fecha;
        private final String horario;

        public Turno(String paciente, String profesional, String fecha, String horario) {
            this.paciente = paciente;
            this.profesional = profesional;
            this.fecha = fecha;
            this.horario = horario;
        }

        public String getPaciente() {
            return paciente;
        }

        public String getProfesional() {
            return profesional;
        }

        public String getFecha() {
            return fecha;
        }

        public String getHorario() {
            return horario;
        }

        @Override
        public String toString() {
            return paciente + " | " + profesional + " | " + fecha + " " + horario;
        }
    }

    private final Map<String, Turno> agenda;
    private final List<String> pacientesAtendidos;

    private GestorTurnosCasasCuracion() {
        this.agenda = new HashMap<>();
        this.pacientesAtendidos = new ArrayList<>();
    }

    public static synchronized GestorTurnosCasasCuracion getInstancia() {
        if (instancia == null) {
            instancia = new GestorTurnosCasasCuracion();
        }
        return instancia;
    }

    public void cargarHorario(String profesional, String fecha, String horario) {
        String clave = clave(profesional, fecha, horario);
        if (!agenda.containsKey(clave)) {
            agenda.put(clave, null);
        }
    }

    public synchronized boolean reservarTurno(String paciente, String profesional, String fecha, String horario) {
        String clave = clave(profesional, fecha, horario);
        Turno existente = agenda.get(clave);
        if (existente == null) {
            Turno nuevo = new Turno(paciente, profesional, fecha, horario);
            agenda.put(clave, nuevo);
            pacientesAtendidos.add(paciente);
            System.out.println("[ÉXITO] Turno reservado: " + nuevo);
            return true;
        } else {
            System.out.println("[RECHAZADO] Horario ya ocupado por: " + existente.getPaciente());
            return false;
        }
    }

    public synchronized boolean cancelarTurno(String profesional, String fecha, String horario) {
        String clave = clave(profesional, fecha, horario);
        Turno existente = agenda.get(clave);
        if (existente == null) {
            System.out.println("[RECHAZADO] No existe turno para cancelar en "
                    + profesional + " " + fecha + " " + horario);
            return false;
        }
        agenda.put(clave, null);
        System.out.println("[CANCELADO] Turno liberado: " + existente);
        return true;
    }

    public synchronized List<Turno> consultarAgenda() {
        List<Turno> ocupados = new ArrayList<>();
        for (Turno t : agenda.values()) {
            if (t != null) {
                ocupados.add(t);
            }
        }
        return ocupados;
    }

    private static String clave(String profesional, String fecha, String horario) {
        return profesional + "|" + fecha + "|" + horario;
    }
}
