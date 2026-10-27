package singleton.ejercicio07_cola_impresion;

import java.util.ArrayList;
import java.util.List;

public class PergaminosBatallaGondor {

    private static PergaminosBatallaGondor instancia;
    private final List<DocumentoPergamino> cola;

    private PergaminosBatallaGondor() {
        this.cola = new ArrayList<>();
    }

    public static PergaminosBatallaGondor getInstancia() {
        if (instancia == null) {
            instancia = new PergaminosBatallaGondor();
        }
        return instancia;
    }

    public void encolarDocumento(DocumentoPergamino doc) {
        cola.add(doc);
        System.out.println("Encolado: " + doc);
    }

    public DocumentoPergamino procesarSiguiente() {
        if (cola.isEmpty()) {
            System.out.println("La cola de impresión está vacía.");
            return null;
        }
        DocumentoPergamino doc = cola.remove(0);
        System.out.println("Imprimiendo pergamino: " + doc);
        return doc;
    }

    public int getCantidadPendientes() {
        return cola.size();
    }
}
