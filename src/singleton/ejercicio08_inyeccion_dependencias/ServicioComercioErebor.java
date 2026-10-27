package singleton.ejercicio08_inyeccion_dependencias;

public class ServicioComercioErebor {

    private final PasarelaPago pasarelaPago;

    public ServicioComercioErebor(PasarelaPago pasarelaPago) {
        this.pasarelaPago = pasarelaPago;
    }

    public boolean realizarVenta(String comprador, double monto) {
        return pasarelaPago.procesarPago(comprador, monto);
    }
}
