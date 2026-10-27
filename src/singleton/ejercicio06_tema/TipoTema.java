package singleton.ejercicio06_tema;

public enum TipoTema {
    CLARO_LORIEN("#FFFFFF", "#2E7D32"),
    OSCURO_MORDOR("#121212", "#D32F2F");

    private final String colorFondo;
    private final String colorPrimario;

    TipoTema(String colorFondo, String colorPrimario) {
        this.colorFondo = colorFondo;
        this.colorPrimario = colorPrimario;
    }

    public String getColorFondo() {
        return colorFondo;
    }

    public String getColorPrimario() {
        return colorPrimario;
    }
}
