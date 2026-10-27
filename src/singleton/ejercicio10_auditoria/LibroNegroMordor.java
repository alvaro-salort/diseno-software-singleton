package singleton.ejercicio10_auditoria;

import java.util.ArrayList;
import java.util.List;

public class LibroNegroMordor {

    private static LibroNegroMordor instancia;
    private final List<RegistroAuditoria> registros;

    private LibroNegroMordor() {
        if (instancia != null) {
            throw new RuntimeException("Instancia duplicada no permitida.");
        }
        this.registros = new ArrayList<>();
    }

    public static LibroNegroMordor getInstancia() {
        if (instancia == null) {
            instancia = new LibroNegroMordor();
        }
        return instancia;
    }

    public void registrarEvento(String usuario, String accion, String detalle) {
        RegistroAuditoria nuevoRegistro = new RegistroAuditoria(usuario, accion, detalle);
        registros.add(nuevoRegistro);
        System.out.println("Auditoría: " + nuevoRegistro);
    }

    public List<RegistroAuditoria> getRegistros() {
        return registros;
    }

    public int getTotalRegistros() {
        return registros.size();
    }
}
