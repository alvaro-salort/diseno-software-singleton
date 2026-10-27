package singleton.ejercicio06_tema;

public class GestorTemaTierraMedia {

    private static GestorTemaTierraMedia instancia;
    private TipoTema temaActual;

    private GestorTemaTierraMedia() {
        this.temaActual = TipoTema.CLARO_LORIEN;
    }

    public static GestorTemaTierraMedia getInstancia() {
        if (instancia == null) {
            instancia = new GestorTemaTierraMedia();
        }
        return instancia;
    }

    public TipoTema getTemaActual() {
        return temaActual;
    }

    public void setTemaActual(TipoTema nuevoTema) {
        this.temaActual = nuevoTema;
    }

    public void alternarTema() {
        if (temaActual == TipoTema.CLARO_LORIEN) {
            temaActual = TipoTema.OSCURO_MORDOR;
        } else {
            temaActual = TipoTema.CLARO_LORIEN;
        }
    }
}
