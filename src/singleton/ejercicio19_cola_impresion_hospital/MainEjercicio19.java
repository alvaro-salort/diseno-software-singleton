package singleton.ejercicio19_cola_impresion_hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class MainEjercicio19 {

    private static final int NUM_HILOS = 10;
    private static final int DOCS_POR_HILO = 3;
    private static final int TOTAL_DOCS = NUM_HILOS * DOCS_POR_HILO;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Ejercicio 19: Cola Compartida de Impresión Administrativa (Minas Tirith) ===");

        GestorImpresionHospitalMinasTirith gestorH1 = GestorImpresionHospitalMinasTirith.getInstancia();
        GestorImpresionHospitalMinasTirith gestorH2 = GestorImpresionHospitalMinasTirith.getInstancia();
        System.out.println("¿Es el mismo gestor de impresión?: " + (gestorH1 == gestorH2));

        String[] sectores = {"Recepción", "Facturación", "Archivo"};
        CountDownLatch latch = new CountDownLatch(NUM_HILOS);
        AtomicInteger encolados = new AtomicInteger(0);

        List<Thread> hilos = new ArrayList<>();
        for (int h = 0; h < NUM_HILOS; h++) {
            final int numHilo = h;
            Thread t = new Thread(() -> {
                String sector = sectores[numHilo % sectores.length];
                for (int d = 0; d < DOCS_POR_HILO; d++) {
                    int id = encolados.incrementAndGet();
                    GestorImpresionHospitalMinasTirith.Documento doc =
                            new GestorImpresionHospitalMinasTirith.Documento(
                                    "DOC-" + id,
                                    "Informe_administrativo_" + id + ".pdf",
                                    sector,
                                    (int) (Math.random() * 20 + 1));
                    gestorH1.encolarDocumento(doc);
                }
                latch.countDown();
            });
            hilos.add(t);
            t.start();
        }
        latch.await();

        System.out.println("\nDocumentos encolados: " + gestorH1.getPendientes());

        while (gestorH1.getPendientes() > 0) {
            gestorH2.procesarSiguiente();
        }

        gestorH1.emitirInforme();

        System.out.println("\n¿Todos los documentos procesados exactamente una vez?: "
                + (gestorH1.getProcesados() == TOTAL_DOCS && gestorH1.getPendientes() == 0));
    }
}
