package singleton.ejercicio05_hardware;

public class MainEjercicio05 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 05: Controlador de Hardware Único ===");

        GranMartilloForja m1 = GranMartilloForja.getInstancia();
        GranMartilloForja m2 = GranMartilloForja.getInstancia();

        System.out.println("¿Es el mismo controlador de hardware?: " + (m1 == m2));

        m1.enviarComando("FORJAR_ESPADA");

        m1.setEstado(EstadoDispositivo.MANTENIMIENTO);
        m2.enviarComando("FORJAR_ESCUDO");

        m2.setEstado(EstadoDispositivo.DISPONIBLE);
        m1.enviarComando("FORJAR_ESCUDO");
    }
}
