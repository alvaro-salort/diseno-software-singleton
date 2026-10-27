package singleton.ejercicio03_logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CronicaMinasTirith {

    private static CronicaMinasTirith instancia;
    private final DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CronicaMinasTirith() {
    }

    public static CronicaMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new CronicaMinasTirith();
        }
        return instancia;
    }

    public void log(NivelSeveridad nivel, String mensaje) {
        String timestamp = LocalDateTime.now().format(formateador);
        System.out.println("[" + timestamp + "] [" + nivel + "] " + mensaje);
    }

    public void info(String mensaje) {
        log(NivelSeveridad.INFO, mensaje);
    }

    public void warning(String mensaje) {
        log(NivelSeveridad.WARNING, mensaje);
    }

    public void error(String mensaje) {
        log(NivelSeveridad.ERROR, mensaje);
    }
}
