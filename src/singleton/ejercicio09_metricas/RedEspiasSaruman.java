package singleton.ejercicio09_metricas;

import java.util.HashMap;
import java.util.Map;

public class RedEspiasSaruman {

    private static RedEspiasSaruman instancia;
    private final Map<String, Integer> contadores;

    private RedEspiasSaruman() {
        this.contadores = new HashMap<>();
    }

    public static RedEspiasSaruman getInstancia() {
        if (instancia == null) {
            instancia = new RedEspiasSaruman();
        }
        return instancia;
    }

    public void incrementarContador(String metrica) {
        int valorActual = contadores.getOrDefault(metrica, 0);
        contadores.put(metrica, valorActual + 1);
    }

    public int getContador(String metrica) {
        return contadores.getOrDefault(metrica, 0);
    }

    public void imprimirResumen() {
        System.out.println("--- Resumen de Métricas de Saruman ---");
        for (Map.Entry<String, Integer> entry : contadores.entrySet()) {
            System.out.println(" • " + entry.getKey() + ": " + entry.getValue());
        }
    }

    public void limpiar() {
        contadores.clear();
    }
}
