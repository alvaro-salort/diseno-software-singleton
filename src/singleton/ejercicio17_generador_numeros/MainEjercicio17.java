package singleton.ejercicio17_generador_numeros;

import java.util.List;

public class MainEjercicio17 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 17: Generador Central de Números de Atención (Minas Tirith) ===");

        GeneradorNumerosAtencionMinasTirith terminalA = GeneradorNumerosAtencionMinasTirith.getInstancia();
        GeneradorNumerosAtencionMinasTirith terminalB = GeneradorNumerosAtencionMinasTirith.getInstancia();
        GeneradorNumerosAtencionMinasTirith terminalC = GeneradorNumerosAtencionMinasTirith.getInstancia();

        System.out.println("¿Es el mismo generador en las tres terminales?: "
                + (terminalA == terminalB && terminalB == terminalC));

        String[] terminales = {"Terminal-A", "Terminal-B", "Terminal-C"};
        for (int i = 0; i < 20; i++) {
            String terminal = terminales[i % 3];
            switch (i % 3) {
                case 0 -> terminalA.generarNumero(terminal);
                case 1 -> terminalB.generarNumero(terminal);
                default -> terminalC.generarNumero(terminal);
            }
        }

        System.out.println("\nÚltimo número emitido (sin incrementar): " + terminalA.getUltimoNumero());

        System.out.println("\nHistorial completo de números entregados:");
        List<String> historial = terminalB.getHistorial();
        for (String entrada : historial) {
            System.out.println("  " + entrada);
        }

        System.out.println("\nTotal de números entregados: " + historial.size());
        System.out.println("¿Números consecutivos sin repetir (1..N)?: "
                + (terminalA.getUltimoNumero() == historial.size()));
    }
}
