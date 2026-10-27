package singleton.ejercicio10_auditoria;

public class MainEjercicio10 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 10: Auditoría de Seguridad (Mordor) ===");

        LibroNegroMordor auditor1 = LibroNegroMordor.getInstancia();
        LibroNegroMordor auditor2 = LibroNegroMordor.getInstancia();

        System.out.println("¿Es el mismo auditor?: " + (auditor1 == auditor2));

        auditor1.registrarEvento("BocaDeSauron", "ELEVACION_PRIVILEGIOS", "Mando sobre legiones.");
        auditor2.registrarEvento("ReyBrujo", "MODIFICACION_RUTA", "Avance hacia Minas Tirith.");

        System.out.println("Total de eventos registrados: " + auditor1.getTotalRegistros());
    }
}
