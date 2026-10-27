package singleton.ejercicio08_inyeccion_dependencias;

public class PasarelaPagoErebor implements PasarelaPago {

    private static PasarelaPagoErebor instancia;
    private double totalRecaudado;

    private PasarelaPagoErebor() {
        this.totalRecaudado = 0.0;
    }

    public static PasarelaPagoErebor getInstancia() {
        if (instancia == null) {
            instancia = new PasarelaPagoErebor();
        }
        return instancia;
    }

    @Override
    public boolean procesarPago(String cliente, double monto) {
        if (monto <= 0) {
            return false;
        }
        totalRecaudado += monto;
        System.out.println("Pago procesado en Erebor: " + monto + " monedas de oro de " + cliente);
        return true;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }
}
