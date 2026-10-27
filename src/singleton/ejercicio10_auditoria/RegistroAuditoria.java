package singleton.ejercicio10_auditoria;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroAuditoria {

    private final String fechaHora;
    private final String usuario;
    private final String accion;
    private final String detalle;

    public RegistroAuditoria(String usuario, String accion, String detalle) {
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.usuario = usuario;
        this.accion = accion;
        this.detalle = detalle;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getAccion() {
        return accion;
    }

    public String getDetalle() {
        return detalle;
    }

    @Override
    public String toString() {
        return "[" + fechaHora + "] Usuario: " + usuario + " | Acción: " + accion + " | Detalle: " + detalle;
    }
}
