package singleton.ejercicio04_cache;

import java.util.HashMap;
import java.util.Map;

public class DepositoElficoRivendell {

    private static DepositoElficoRivendell instancia;
    private final Map<String, Object> cache;

    private DepositoElficoRivendell() {
        this.cache = new HashMap<>();
    }

    public static DepositoElficoRivendell getInstancia() {
        if (instancia == null) {
            instancia = new DepositoElficoRivendell();
        }
        return instancia;
    }

    public void guardar(String clave, Object valor) {
        cache.put(clave, valor);
    }

    public Object obtener(String clave) {
        return cache.get(clave);
    }

    public void eliminar(String clave) {
        cache.remove(clave);
    }

    public boolean contiene(String clave) {
        return cache.containsKey(clave);
    }

    public void limpiar() {
        cache.clear();
    }

    public int getTamano() {
        return cache.size();
    }
}
