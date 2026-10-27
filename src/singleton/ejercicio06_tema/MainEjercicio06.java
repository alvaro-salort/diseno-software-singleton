package singleton.ejercicio06_tema;

public class MainEjercicio06 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 06: Gestor de Temas Visuales ===");

        GestorTemaTierraMedia vista1 = GestorTemaTierraMedia.getInstancia();
        GestorTemaTierraMedia vista2 = GestorTemaTierraMedia.getInstancia();

        System.out.println("¿Es el mismo gestor de tema?: " + (vista1 == vista2));

        System.out.println("Tema inicial en vista 1: " + vista1.getTemaActual());
        System.out.println("Color de fondo en vista 2: " + vista2.getTemaActual().getColorFondo());

        vista1.alternarTema();
        System.out.println("Tema en vista 2 luego de alternar: " + vista2.getTemaActual());
    }
}
