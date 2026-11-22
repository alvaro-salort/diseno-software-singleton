package singleton.ejercicio12_registro_actividades;

import java.util.List;

public class MainEjercicio12 {

    public static void main(String[] args) {
        System.out.println("Ejercicio 12: Registro Centralizado de Actividades (Biblioteca)");

        RegistroActividadesBiblioteca registro = RegistroActividadesBiblioteca.getInstancia();

        registro.registrarActividad("Préstamos", "Socio Aragorn retira 'El Silmarillion'");
        registro.registrarActividad("Devoluciones", "Socio Legolas devuelve 'El Hobbit'");
        registro.registrarActividad("Atención Socios", "Socio Gimli solicita carnet de socio");
        registro.registrarActividad("Préstamos", "Socio Frodo retira 'Señor de los Anillos'");
        registro.registrarActividad("Devoluciones", "Socio Sam devuelve 'Las dos torres'");

        System.out.println("\nHistorial completo (orden de incorporación):");
        List<RegistroActividadesBiblioteca.Actividad> historial = registro.consultarHistorial();
        for (RegistroActividadesBiblioteca.Actividad a : historial) {
            System.out.println("  " + a);
        }

        System.out.println("\nFiltrar por sector 'Préstamos':");
        List<RegistroActividadesBiblioteca.Actividad> prestamos = registro.filtrarPorSector("Préstamos");
        for (RegistroActividadesBiblioteca.Actividad a : prestamos) {
            System.out.println("  " + a);
        }

        System.out.println("\nTotal de eventos registrados: " + registro.getTotalEventos());

        try {
            historial.clear();
            System.out.println("[FALLO] La lista devuelta se pudo modificar");
        } catch (UnsupportedOperationException ignored) {
            System.out.println("\nLa lista devuelta es de solo lectura.");
        }
        System.out.println("Total en el registro tras el intento (debe seguir siendo igual): "
                + registro.getTotalEventos());
    }
}
