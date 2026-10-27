package singleton.ejercicio19_cola_impresion_hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

public class GestorImpresionHospitalMinasTirith {

    private static GestorImpresionHospitalMinasTirith instancia;

    public static class Documento {
        private final String id;
        private final String nombre;
        private final String sector;
        private final int paginas;

        public Documento(String id, String nombre, String sector, int paginas) {
            this.id = id;
            this.nombre = nombre;
            this.sector = sector;
            this.paginas = paginas;
        }

        public String getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public String getSector() {
            return sector;
        }

        public int getPaginas() {
            return paginas;
        }

        @Override
        public String toString() {
            return "Doc[" + id + "] '" + nombre + "' (" + paginas + " págs.) - Sector: " + sector;
        }
    }

    private final ConcurrentLinkedQueue<Documento> cola;
    private final List<Documento> procesados;

    private GestorImpresionHospitalMinasTirith() {
        this.cola = new ConcurrentLinkedQueue<>();
        this.procesados = new ArrayList<>();
    }

    public static synchronized GestorImpresionHospitalMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new GestorImpresionHospitalMinasTirith();
        }
        return instancia;
    }

    public void encolarDocumento(Documento doc) {
        cola.offer(doc);
        System.out.println("[Encolado] " + doc + " | Pendientes: " + cola.size());
    }

    public Documento procesarSiguiente() {
        Documento doc = cola.poll();
        if (doc == null) {
            return null;
        }
        synchronized (procesados) {
            procesados.add(doc);
        }
        System.out.println("[Imprimiendo] " + doc + " ... completado.");
        return doc;
    }

    public int getPendientes() {
        return cola.size();
    }

    public int getProcesados() {
        synchronized (procesados) {
            return procesados.size();
        }
    }

    public void emitirInforme() {
        System.out.println("\n=== Informe de Trabajos Procesados ===");
        synchronized (procesados) {
            for (Documento d : procesados) {
                System.out.println("  " + d);
            }
        }
        System.out.println("Total procesados: " + procesados.size());
        System.out.println("Pendientes en cola: " + cola.size());
    }
}
