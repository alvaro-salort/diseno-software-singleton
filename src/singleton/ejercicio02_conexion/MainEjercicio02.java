package singleton.ejercicio02_conexion;

public class MainEjercicio02 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 02: Conexión Única con los Palantíri ===");

        GestorConexionPalantir enlace1 = GestorConexionPalantir.getInstancia();
        GestorConexionPalantir enlace2 = GestorConexionPalantir.getInstancia();

        System.out.println("¿Es la misma conexión?: " + (enlace1 == enlace2));

        System.out.println(enlace1.ejecutarConsulta("SELECT tropas FROM Mordor"));
        enlace2.ejecutarActualizacion("UPDATE Defensas SET estado = 'ALERTA'");
        System.out.println(enlace2.ejecutarConsulta("SELECT fuegos FROM AmonDin"));

        System.out.println("Operaciones registradas en enlace 1: " + enlace1.getContadorOperaciones());
    }
}
