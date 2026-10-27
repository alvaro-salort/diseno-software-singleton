package singleton.ejercicio16_configuracion_hospital;

public class ConfiguracionCasasCuracionMinasTirith {

    private static ConfiguracionCasasCuracionMinasTirith instancia;

    private String nombreHospital;
    private int horaApertura;
    private int horaCierre;
    private int duracionTurnoMinutos;

    private ConfiguracionCasasCuracionMinasTirith() {
        this.nombreHospital = "Casas de Curación de Minas Tirith";
        this.horaApertura = 8;
        this.horaCierre = 20;
        this.duracionTurnoMinutos = 30;
    }

    public static ConfiguracionCasasCuracionMinasTirith getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionCasasCuracionMinasTirith();
        }
        return instancia;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public boolean setNombreHospital(String nombreHospital) {
        if (nombreHospital == null || nombreHospital.trim().isEmpty()) {
            System.out.println("Error: El nombre del hospital no puede estar vacío.");
            return false;
        }
        this.nombreHospital = nombreHospital.trim();
        return true;
    }

    public int getHoraApertura() {
        return horaApertura;
    }

    public int getHoraCierre() {
        return horaCierre;
    }

    public boolean setHorarioAtencion(int horaApertura, int horaCierre) {
        if (horaApertura < 0 || horaApertura > 23 || horaCierre < 0 || horaCierre > 23) {
            System.out.println("Error: Las horas deben estar entre 0 y 23.");
            return false;
        }
        if (horaCierre <= horaApertura) {
            System.out.println("Error: El horario de cierre debe ser posterior al de apertura.");
            return false;
        }
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
        return true;
    }

    public int getDuracionTurnoMinutos() {
        return duracionTurnoMinutos;
    }

    public boolean setDuracionTurnoMinutos(int duracionTurnoMinutos) {
        if (duracionTurnoMinutos <= 0) {
            System.out.println("Error: La duración del turno debe ser positiva.");
            return false;
        }
        this.duracionTurnoMinutos = duracionTurnoMinutos;
        return true;
    }
}
