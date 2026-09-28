package singleton.ejercicio01_configuracion;

public class ConfiguracionComarca {

    private static ConfiguracionComarca instancia;

    private String region;
    private String alcalde;
    private String segundoDesayuno;
    private String tabaco;

    private ConfiguracionComarca() {
        this.region = "La Comarca";
        this.alcalde = "Will Pieblanco";
        this.segundoDesayuno = "Obligatorio";
        this.tabaco = "Viejo Toby";
    }

    public static ConfiguracionComarca getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionComarca();
        }
        return instancia;
    }

    public String getPropiedad(String clave) {
        if (clave == null) {
            return null;
        }
        switch (clave) {
            case "region":
                return region;
            case "alcalde":
                return alcalde;
            case "segundo_desayuno":
                return segundoDesayuno;
            case "tabaco":
                return tabaco;
            default:
                return null;
        }
    }

    public String getRegion() {
        return region;
    }

    public String getAlcalde() {
        return alcalde;
    }

    public String getSegundoDesayuno() {
        return segundoDesayuno;
    }

    public String getTabaco() {
        return tabaco;
    }
}
