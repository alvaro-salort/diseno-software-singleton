package singleton.ejercicio08_inyeccion_dependencias;

public class MainEjercicio08 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 08: Inyección de Dependencias con Singleton ===");

        PasarelaPago pasarelaReal = PasarelaPagoErebor.getInstancia();

        ServicioComercioErebor comercioGondor = new ServicioComercioErebor(pasarelaReal);
        ServicioComercioErebor comercioRohan = new ServicioComercioErebor(pasarelaReal);

        comercioGondor.realizarVenta("Rey Elessar", 1000.0);
        comercioRohan.realizarVenta("Rey Theoden", 500.0);

        PasarelaPago mock = (cliente, monto) -> {
            System.out.println("[Test Mock]: Cobro simulado de " + monto + " a " + cliente);
            return true;
        };

        ServicioComercioErebor comercioTest = new ServicioComercioErebor(mock);
        comercioTest.realizarVenta("Cliente Prueba", 200.0);
    }
}
