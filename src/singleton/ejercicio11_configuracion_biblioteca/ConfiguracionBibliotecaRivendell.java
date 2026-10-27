package singleton.ejercicio11_configuracion_biblioteca;

public class ConfiguracionBibliotecaRivendell {

    private static ConfiguracionBibliotecaRivendell instancia;

    private String nombreBiblioteca;
    private int maxLibrosPorSocio;
    private int plazoDevolucionDias;

    private ConfiguracionBibliotecaRivendell() {
        this.nombreBiblioteca = "Biblioteca de Rivendell";
        this.maxLibrosPorSocio = 5;
        this.plazoDevolucionDias = 30;
    }

    public static ConfiguracionBibliotecaRivendell getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionBibliotecaRivendell();
        }
        return instancia;
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public boolean setNombreBiblioteca(String nombreBiblioteca) {
        if (nombreBiblioteca == null || nombreBiblioteca.trim().isEmpty()) {
            System.out.println("Error: El nombre de la biblioteca no puede estar vacío.");
            return false;
        }
        this.nombreBiblioteca = nombreBiblioteca.trim();
        return true;
    }

    public int getMaxLibrosPorSocio() {
        return maxLibrosPorSocio;
    }

    public boolean setMaxLibrosPorSocio(int maxLibrosPorSocio) {
        if (maxLibrosPorSocio <= 0) {
            System.out.println("Error: El máximo de libros por socio debe ser mayor a cero.");
            return false;
        }
        this.maxLibrosPorSocio = maxLibrosPorSocio;
        return true;
    }

    public int getPlazoDevolucionDias() {
        return plazoDevolucionDias;
    }

    public boolean setPlazoDevolucionDias(int plazoDevolucionDias) {
        if (plazoDevolucionDias <= 0) {
            System.out.println("Error: El plazo de devolución debe ser mayor a cero.");
            return false;
        }
        this.plazoDevolucionDias = plazoDevolucionDias;
        return true;
    }
}
