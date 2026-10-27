package singleton.ejercicio02_conexion;

public class GestorConexionPalantir {

    private static GestorConexionPalantir instancia;
    private boolean conectado;
    private int contadorOperaciones;

    private GestorConexionPalantir() {
        this.conectado = true;
        this.contadorOperaciones = 0;
        System.out.println("-> Conexión única con los Palantíri iniciada.");
    }

    public static GestorConexionPalantir getInstancia() {
        if (instancia == null) {
            instancia = new GestorConexionPalantir();
        }
        return instancia;
    }

    public String ejecutarConsulta(String consulta) {
        if (!conectado) {
            return "Error: Conexión cerrada.";
        }
        contadorOperaciones++;
        return "Consulta ejecutada: '" + consulta + "' (Total operaciones: " + contadorOperaciones + ")";
    }

    public void ejecutarActualizacion(String comando) {
        if (!conectado) {
            System.out.println("Error: Conexión cerrada.");
            return;
        }
        contadorOperaciones++;
        System.out.println("Actualización ejecutada: '" + comando + "'");
    }

    public int getContadorOperaciones() {
        return contadorOperaciones;
    }
}
