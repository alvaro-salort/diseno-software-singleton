package singleton.ejercicio11_configuracion_biblioteca;

public class MainEjercicio11 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 11: Configuración General de la Biblioteca (Rivendell) ===");

        ConfiguracionBibliotecaRivendell moduloPrestamos = ConfiguracionBibliotecaRivendell.getInstancia();
        ConfiguracionBibliotecaRivendell moduloConsultas = ConfiguracionBibliotecaRivendell.getInstancia();

        System.out.println("¿Es la misma instancia en ambos módulos?: " + (moduloPrestamos == moduloConsultas));

        System.out.println("Configuración inicial:");
        System.out.println("  Nombre: " + moduloPrestamos.getNombreBiblioteca());
        System.out.println("  Máx libros por socio: " + moduloPrestamos.getMaxLibrosPorSocio());
        System.out.println("  Plazo de devolución (días): " + moduloPrestamos.getPlazoDevolucionDias());

        moduloPrestamos.setPlazoDevolucionDias(14);

        System.out.println("\nTras modificar el plazo desde Préstamos (14 días):");
        System.out.println("  Plazo visto desde Consultas: " + moduloConsultas.getPlazoDevolucionDias());

        moduloConsultas.setMaxLibrosPorSocio(0);
        moduloConsultas.setNombreBiblioteca("");

        System.out.println("\nValores tras intentos inválidos (deben mantenerse):");
        System.out.println("  Nombre: " + moduloPrestamos.getNombreBiblioteca());
        System.out.println("  Máx libros: " + moduloPrestamos.getMaxLibrosPorSocio());
    }
}
