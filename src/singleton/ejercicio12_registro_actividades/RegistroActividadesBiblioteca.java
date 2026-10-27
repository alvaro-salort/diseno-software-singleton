package singleton.ejercicio12_registro_actividades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroActividadesBiblioteca {

    private static RegistroActividadesBiblioteca instancia;

    public static class Actividad {
        private final LocalDateTime fechaHora;
        private final String sector;
        private final String descripcion;

        public Actividad(String sector, String descripcion) {
            this.fechaHora = LocalDateTime.now();
            this.sector = sector;
            this.descripcion = descripcion;
        }

        public LocalDateTime getFechaHora() {
            return fechaHora;
        }

        public String getSector() {
            return sector;
        }

        public String getDescripcion() {
            return descripcion;
        }

        @Override
        public String toString() {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return fechaHora.format(f) + " | " + sector + " | " + descripcion;
        }
    }

    private final List<Actividad> actividades;

    private RegistroActividadesBiblioteca() {
        this.actividades = new ArrayList<>();
    }

    public static RegistroActividadesBiblioteca getInstancia() {
        if (instancia == null) {
            instancia = new RegistroActividadesBiblioteca();
        }
        return instancia;
    }

    public void registrarActividad(String sector, String descripcion) {
        Actividad actividad = new Actividad(sector, descripcion);
        actividades.add(actividad);
        System.out.println("[Registro] " + actividad);
    }

    public List<Actividad> consultarHistorial() {
        return Collections.unmodifiableList(new ArrayList<>(actividades));
    }

    public List<Actividad> filtrarPorSector(String sector) {
        List<Actividad> filtradas = new ArrayList<>();
        for (Actividad a : actividades) {
            if (a.getSector().equalsIgnoreCase(sector)) {
                filtradas.add(a);
            }
        }
        return Collections.unmodifiableList(filtradas);
    }

    public int getTotalEventos() {
        return actividades.size();
    }
}
