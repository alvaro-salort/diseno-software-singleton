package singleton.ejercicio18_movimientos_insumos;

import java.util.List;
import java.util.Map;

public class MainEjercicio18 {

    public static void main(String[] args) {
        System.out.println("Ejercicio 18: Registro Compartido de Movimientos de Insumos (Minas Tirith)");

        RegistroMovimientosInsumosMinasTirith deposito = RegistroMovimientosInsumosMinasTirith.getInstancia();
        RegistroMovimientosInsumosMinasTirith consultorios = RegistroMovimientosInsumosMinasTirith.getInstancia();
        RegistroMovimientosInsumosMinasTirith laboratorio = RegistroMovimientosInsumosMinasTirith.getInstancia();

        System.out.println("¿Es el mismo registro en los tres sectores?: "
                + (deposito == consultorios && consultorios == laboratorio));

        deposito.registrarMovimiento("INS001", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.ENTRADA, 100, "Depósito");
        deposito.registrarMovimiento("INS002", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.ENTRADA, 50, "Depósito");

        consultorios.registrarMovimiento("INS001", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.SALIDA, 30, "Consultorios");
        laboratorio.registrarMovimiento("INS001", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.SALIDA, 20, "Laboratorio");
        deposito.registrarMovimiento("INS002", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.SALIDA, 10, "Depósito");

        laboratorio.registrarMovimiento("INS002", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.SALIDA, 100, "Laboratorio");
        deposito.registrarMovimiento("INS001", RegistroMovimientosInsumosMinasTirith.TipoMovimiento.ENTRADA, -5, "Depósito");

        System.out.println("\nHistorial completo:");
        for (RegistroMovimientosInsumosMinasTirith.Movimiento m : deposito.consultarHistorial()) {
            System.out.println("  " + m);
        }

        System.out.println("\nSaldos por insumo:");
        Map<String, Integer> saldos = deposito.calcularSaldosTodos();
        for (Map.Entry<String, Integer> e : saldos.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        System.out.println("\nFiltrar por insumo INS001:");
        for (RegistroMovimientosInsumosMinasTirith.Movimiento m : laboratorio.filtrarPorInsumo("INS001")) {
            System.out.println("  " + m);
        }

        List<RegistroMovimientosInsumosMinasTirith.Movimiento> historial = consultorios.consultarHistorial();
        try {
            historial.clear();
            System.out.println("[FALLO] La lista devuelta se pudo modificar");
        } catch (UnsupportedOperationException ignored) {
            System.out.println("\nLa lista devuelta es de solo lectura.");
        }
        System.out.println("Total en registro tras el intento (debe mantenerse): "
                + deposito.consultarHistorial().size());
    }
}
