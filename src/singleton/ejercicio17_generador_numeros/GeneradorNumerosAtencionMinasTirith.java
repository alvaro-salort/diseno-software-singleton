package singleton.ejercicio17_generador_numeros;

import java.util.ArrayList;
import java.util.List;

public class GeneradorNumerosAtencionMinasTirith {

    private static GeneradorNumerosAtencionMinasTirith instancia;

    private int contador;
    private final List<String> historial;

    private GeneradorNumerosAtencionMinasTirith() {
        this.contador = 0;
        this.historial = new ArrayList<>();
    }

    public static GeneradorNumerosAtencionMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new GeneradorNumerosAtencionMinasTirith();
        }
        return instancia;
    }

    public synchronized int generarNumero(String terminal) {
        contador++;
        String entrada = "Número " + contador + " solicitado por terminal: " + terminal;
        historial.add(entrada);
        System.out.println("[Terminal " + terminal + "] Número asignado: " + contador);
        return contador;
    }

    public int getUltimoNumero() {
        return contador;
    }

    public List<String> getHistorial() {
        return new ArrayList<>(historial);
    }
}
