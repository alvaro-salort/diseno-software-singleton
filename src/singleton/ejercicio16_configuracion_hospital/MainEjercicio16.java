package singleton.ejercicio16_configuracion_hospital;

public class MainEjercicio16 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 16: Configuración General de un Hospital (Casas de Curación) ===");

        ConfiguracionCasasCuracionMinasTirith recepcion = ConfiguracionCasasCuracionMinasTirith.getInstancia();
        ConfiguracionCasasCuracionMinasTirith consultorios = ConfiguracionCasasCuracionMinasTirith.getInstancia();

        System.out.println("¿Es la misma instancia en Recepción y Consultorios?: " + (recepcion == consultorios));

        System.out.println("Configuración inicial:");
        System.out.println("  Nombre: " + recepcion.getNombreHospital());
        System.out.println("  Apertura: " + recepcion.getHoraApertura() + ":00");
        System.out.println("  Cierre: " + recepcion.getHoraCierre() + ":00");
        System.out.println("  Duración turno: " + recepcion.getDuracionTurnoMinutos() + " min");

        recepcion.setHorarioAtencion(9, 18);
        recepcion.setDuracionTurnoMinutos(20);

        System.out.println("\nTras modificar desde Recepción:");
        System.out.println("  Apertura vista desde Consultorios: " + consultorios.getHoraApertura() + ":00");
        System.out.println("  Cierre visto desde Consultorios: " + consultorios.getHoraCierre() + ":00");
        System.out.println("  Duración vista desde Consultorios: " + consultorios.getDuracionTurnoMinutos() + " min");

        consultorios.setHorarioAtencion(20, 8);
        consultorios.setDuracionTurnoMinutos(0);

        System.out.println("\nTras intentos inválidos (deben mantenerse los valores previos):");
        System.out.println("  Apertura: " + recepcion.getHoraApertura() + ":00");
        System.out.println("  Cierre: " + recepcion.getHoraCierre() + ":00");
        System.out.println("  Duración: " + recepcion.getDuracionTurnoMinutos() + " min");

        ConfiguracionCasasCuracionMinasTirith terceraConsulta = ConfiguracionCasasCuracionMinasTirith.getInstancia();
        System.out.println("\n¿Una tercera consulta crea nueva instancia?: " + (terceraConsulta != recepcion));
    }
}
