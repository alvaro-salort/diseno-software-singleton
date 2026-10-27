package singleton.ejercicio05_hardware;

public class GranMartilloForja {

    private static GranMartilloForja instancia;
    private EstadoDispositivo estado;

    private GranMartilloForja() {
        this.estado = EstadoDispositivo.DISPONIBLE;
    }

    public static GranMartilloForja getInstancia() {
        if (instancia == null) {
            instancia = new GranMartilloForja();
        }
        return instancia;
    }

    public boolean estaDisponible() {
        return estado == EstadoDispositivo.DISPONIBLE;
    }

    public boolean enviarComando(String comando) {
        if (!estaDisponible()) {
            System.out.println("Comando '" + comando + "' rechazado: el martillo está " + estado);
            return false;
        }
        estado = EstadoDispositivo.OCUPADO;
        System.out.println("Ejecutando comando en el martillo: " + comando);
        estado = EstadoDispositivo.DISPONIBLE;
        return true;
    }

    public EstadoDispositivo getEstado() {
        return estado;
    }

    public void setEstado(EstadoDispositivo estado) {
        this.estado = estado;
    }
}
