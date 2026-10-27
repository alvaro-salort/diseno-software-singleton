package singleton.ejercicio04_cache;

public class MainEjercicio04 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 04: Caché en Memoria (Rivendell) ===");

        DepositoElficoRivendell cache1 = DepositoElficoRivendell.getInstancia();
        DepositoElficoRivendell cache2 = DepositoElficoRivendell.getInstancia();

        System.out.println("¿Es la misma instancia?: " + (cache1 == cache2));

        cache1.guardar("espada", "Fragmentos de Narsil");
        cache2.guardar("anillo", "Vilya");

        System.out.println("Obtener 'espada': " + cache2.obtener("espada"));
        System.out.println("¿Contiene 'anillo'?: " + cache1.contiene("anillo"));

        cache1.eliminar("anillo");
        System.out.println("¿Contiene 'anillo' luego de eliminar?: " + cache2.contiene("anillo"));
        System.out.println("Cantidad de elementos: " + cache1.getTamano());
    }
}
