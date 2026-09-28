package singleton.ejercicio01_configuracion;

public class MainEjercicio01 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 01: Configuración de la Comarca ===");

        ConfiguracionComarca config1 = ConfiguracionComarca.getInstancia();
        ConfiguracionComarca config2 = ConfiguracionComarca.getInstancia();

        System.out.println("¿Es la misma instancia?: " + (config1 == config2));

        System.out.println("Región: " + config1.getPropiedad("region"));
        System.out.println("Alcalde: " + config2.getPropiedad("alcalde"));
        System.out.println("Segundo desayuno: " + config1.getPropiedad("segundo_desayuno"));
    }
}
