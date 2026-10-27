package singleton.ejercicio14_gestion_prestamos;

import java.time.LocalDate;
import java.util.List;

public class MainEjercicio14 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 14: Administrador Único de Préstamos (Minas Tirith) ===");

        GestorPrestamosMinasTirith mostrador1 = GestorPrestamosMinasTirith.getInstancia();
        GestorPrestamosMinasTirith mostrador2 = GestorPrestamosMinasTirith.getInstancia();

        System.out.println("¿Es el mismo administrador en ambos mostradores?: " + (mostrador1 == mostrador2));

        LocalDate hoy = LocalDate.now();

        mostrador1.registrarPrestamo("E001", "Frodo", hoy);
        mostrador2.registrarPrestamo("E001", "Sam", hoy);
        mostrador1.registrarPrestamo("E002", "Sam", hoy);

        System.out.println("\nPréstamos activos de Frodo:");
        for (GestorPrestamosMinasTirith.Prestamo p : mostrador1.consultarPrestamosSocio("Frodo")) {
            System.out.println("  " + p);
        }

        System.out.println("\nPréstamos activos de Sam:");
        for (GestorPrestamosMinasTirith.Prestamo p : mostrador2.consultarPrestamosSocio("Sam")) {
            System.out.println("  " + p);
        }

        mostrador1.registrarDevolucion("E001");
        mostrador2.registrarDevolucion("E001");
        mostrador2.registrarPrestamo("E001", "Merry", hoy);
    }
}
