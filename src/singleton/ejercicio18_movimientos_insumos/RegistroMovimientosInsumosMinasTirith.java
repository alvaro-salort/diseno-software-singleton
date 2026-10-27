package singleton.ejercicio18_movimientos_insumos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegistroMovimientosInsumosMinasTirith {

    private static RegistroMovimientosInsumosMinasTirith instancia;

    public enum TipoMovimiento {
        ENTRADA, SALIDA
    }

    public static class Movimiento {
        private final String codigoInsumo;
        private final TipoMovimiento tipo;
        private final int cantidad;
        private final String sector;
        private final LocalDate fecha;

        public Movimiento(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector, LocalDate fecha) {
            this.codigoInsumo = codigoInsumo;
            this.tipo = tipo;
            this.cantidad = cantidad;
            this.sector = sector;
            this.fecha = fecha;
        }

        public String getCodigoInsumo() {
            return codigoInsumo;
        }

        public TipoMovimiento getTipo() {
            return tipo;
        }

        public int getCantidad() {
            return cantidad;
        }

        public String getSector() {
            return sector;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        @Override
        public String toString() {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return fecha.format(f) + " | " + tipo + " | " + codigoInsumo + " | cant: " + cantidad + " | sector: " + sector;
        }
    }

    private final List<Movimiento> movimientos;

    private RegistroMovimientosInsumosMinasTirith() {
        this.movimientos = new ArrayList<>();
    }

    public static RegistroMovimientosInsumosMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new RegistroMovimientosInsumosMinasTirith();
        }
        return instancia;
    }

    public boolean registrarMovimiento(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector) {
        if (codigoInsumo == null || codigoInsumo.trim().isEmpty()) {
            System.out.println("Error: El código de insumo no puede estar vacío.");
            return false;
        }
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad debe ser positiva.");
            return false;
        }
        if (tipo == TipoMovimiento.SALIDA) {
            int saldoActual = calcularSaldoInsumo(codigoInsumo.trim());
            if (cantidad > saldoActual) {
                System.out.println("RECHAZADO: Salida de " + cantidad + " de '" + codigoInsumo
                        + "' supera el saldo disponible (" + saldoActual + ").");
                return false;
            }
        }
        Movimiento movimiento = new Movimiento(codigoInsumo.trim(), tipo, cantidad, sector.trim(), LocalDate.now());
        movimientos.add(movimiento);
        System.out.println("Movimiento registrado: " + movimiento);
        return true;
    }

    public List<Movimiento> consultarHistorial() {
        return Collections.unmodifiableList(new ArrayList<>(movimientos));
    }

    public List<Movimiento> filtrarPorInsumo(String codigoInsumo) {
        List<Movimiento> filtrados = new ArrayList<>();
        for (Movimiento m : movimientos) {
            if (m.getCodigoInsumo().equalsIgnoreCase(codigoInsumo)) {
                filtrados.add(m);
            }
        }
        return Collections.unmodifiableList(filtrados);
    }

    public List<Movimiento> filtrarPorSector(String sector) {
        List<Movimiento> filtrados = new ArrayList<>();
        for (Movimiento m : movimientos) {
            if (m.getSector().equalsIgnoreCase(sector)) {
                filtrados.add(m);
            }
        }
        return Collections.unmodifiableList(filtrados);
    }

    public int calcularSaldoInsumo(String codigoInsumo) {
        int saldo = 0;
        for (Movimiento m : movimientos) {
            if (m.getCodigoInsumo().equalsIgnoreCase(codigoInsumo)) {
                if (m.getTipo() == TipoMovimiento.ENTRADA) {
                    saldo += m.getCantidad();
                } else {
                    saldo -= m.getCantidad();
                }
            }
        }
        return saldo;
    }

    public Map<String, Integer> calcularSaldosTodos() {
        Map<String, Integer> saldos = new HashMap<>();
        for (Movimiento m : movimientos) {
            saldos.putIfAbsent(m.getCodigoInsumo(), 0);
        }
        for (Map.Entry<String, Integer> entry : saldos.entrySet()) {
            entry.setValue(calcularSaldoInsumo(entry.getKey()));
        }
        return Collections.unmodifiableMap(saldos);
    }
}
