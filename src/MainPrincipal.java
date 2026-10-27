import singleton.ejercicio01_configuracion.MainEjercicio01;
import singleton.ejercicio02_conexion.MainEjercicio02;
import singleton.ejercicio03_logger.MainEjercicio03;
import singleton.ejercicio04_cache.MainEjercicio04;
import singleton.ejercicio05_hardware.MainEjercicio05;
import singleton.ejercicio06_tema.MainEjercicio06;
import singleton.ejercicio07_cola_impresion.MainEjercicio07;
import singleton.ejercicio08_inyeccion_dependencias.MainEjercicio08;
import singleton.ejercicio09_metricas.MainEjercicio09;
import singleton.ejercicio10_auditoria.MainEjercicio10;
import singleton.ejercicio11_configuracion_biblioteca.MainEjercicio11;
import singleton.ejercicio12_registro_actividades.MainEjercicio12;
import singleton.ejercicio13_catalogo_libros.MainEjercicio13;
import singleton.ejercicio14_gestion_prestamos.MainEjercicio14;
import singleton.ejercicio15_reservas_sala_lectura.MainEjercicio15;
import singleton.ejercicio16_configuracion_hospital.MainEjercicio16;
import singleton.ejercicio17_generador_numeros.MainEjercicio17;
import singleton.ejercicio18_movimientos_insumos.MainEjercicio18;
import singleton.ejercicio19_cola_impresion_hospital.MainEjercicio19;
import singleton.ejercicio20_turnos_consultorio.MainEjercicio20;

import java.util.Scanner;

public class MainPrincipal {

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            imprimirMenu();
            System.out.print("Elige una opción [0-21]: ");
            String entrada = scanner.nextLine().trim();
            System.out.println();

            switch (entrada) {
                case "1":
                    MainEjercicio01.main(new String[]{});
                    break;
                case "2":
                    MainEjercicio02.main(new String[]{});
                    break;
                case "3":
                    MainEjercicio03.main(new String[]{});
                    break;
                case "4":
                    MainEjercicio04.main(new String[]{});
                    break;
                case "5":
                    MainEjercicio05.main(new String[]{});
                    break;
                case "6":
                    MainEjercicio06.main(new String[]{});
                    break;
                case "7":
                    MainEjercicio07.main(new String[]{});
                    break;
                case "8":
                    MainEjercicio08.main(new String[]{});
                    break;
                case "9":
                    MainEjercicio09.main(new String[]{});
                    break;
                case "10":
                    MainEjercicio10.main(new String[]{});
                    break;
                case "11":
                    MainEjercicio11.main(new String[]{});
                    break;
                case "12":
                    MainEjercicio12.main(new String[]{});
                    break;
                case "13":
                    MainEjercicio13.main(new String[]{});
                    break;
                case "14":
                    MainEjercicio14.main(new String[]{});
                    break;
                case "15":
                    MainEjercicio15.main(new String[]{});
                    break;
                case "16":
                    MainEjercicio16.main(new String[]{});
                    break;
                case "17":
                    MainEjercicio17.main(new String[]{});
                    break;
                case "18":
                    MainEjercicio18.main(new String[]{});
                    break;
                case "19":
                    MainEjercicio19.main(new String[]{});
                    break;
                case "20":
                    MainEjercicio20.main(new String[]{});
                    break;
                case "21":
                    ejecutarTodos();
                    break;
                case "0":
                    System.out.println("Fin del programa.");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            if (continuar) {
                System.out.println("\nPresiona ENTER para volver al menú...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void ejecutarTodos() throws InterruptedException {
        MainEjercicio01.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio02.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio03.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio04.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio05.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio06.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio07.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio08.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio09.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio10.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio11.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio12.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio13.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio14.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio15.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio16.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio17.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio18.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio19.main(new String[]{});
        System.out.println("\n----------------------------------------\n");
        MainEjercicio20.main(new String[]{});
    }

    private static void imprimirMenu() {
        System.out.println("=============================================");
        System.out.println("     EJERCICIOS PATRÓN SINGLETON EN JAVA     ");
        System.out.println("=============================================");
        System.out.println(" 1. Ejercicio 01: Configuración de la Comarca");
        System.out.println(" 2. Ejercicio 02: Conexión con los Palantíri");
        System.out.println(" 3. Ejercicio 03: Logger de Minas Tirith");
        System.out.println(" 4. Ejercicio 04: Caché en Memoria (Rivendell)");
        System.out.println(" 5. Ejercicio 05: Controlador de Hardware");
        System.out.println(" 6. Ejercicio 06: Gestor de Temas Visuales");
        System.out.println(" 7. Ejercicio 07: Cola de Impresión de Pergaminos");
        System.out.println(" 8. Ejercicio 08: Inyección de Dependencias");
        System.out.println(" 9. Ejercicio 09: Métricas de Rendimiento");
        System.out.println(" 10. Ejercicio 10: Auditoría de Seguridad");
        System.out.println(" 11. Ejercicio 11: Configuración Biblioteca (Rivendell)");
        System.out.println(" 12. Ejercicio 12: Registro Centralizado de Actividades");
        System.out.println(" 13. Ejercicio 13: Catálogo Compartido de Libros");
        System.out.println(" 14. Ejercicio 14: Administrador Único de Préstamos");
        System.out.println(" 15. Ejercicio 15: Reservas Sala de Lectura");
        System.out.println(" 16. Ejercicio 16: Configuración Hospital");
        System.out.println(" 17. Ejercicio 17: Generador de Números de Atención");
        System.out.println(" 18. Ejercicio 18: Movimientos de Insumos");
        System.out.println(" 19. Ejercicio 19: Cola de Impresión Administrativa");
        System.out.println(" 20. Ejercicio 20: Turnos de Consultorio");
        System.out.println(" 21. Ejecutar todos");
        System.out.println("  0. Salir");
        System.out.println("---------------------------------------------");
    }
}
