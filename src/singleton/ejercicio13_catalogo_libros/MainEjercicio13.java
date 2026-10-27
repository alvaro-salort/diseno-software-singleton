package singleton.ejercicio13_catalogo_libros;

import java.util.List;

public class MainEjercicio13 {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 13: Catálogo Compartido de Libros (Gondor) ===");

        CatalogoLibrosGondor pantallaPersonal = CatalogoLibrosGondor.getInstancia();
        CatalogoLibrosGondor pantallaConsulta = CatalogoLibrosGondor.getInstancia();

        System.out.println("¿Es el mismo catálogo en ambas pantallas?: " + (pantallaPersonal == pantallaConsulta));

        pantallaPersonal.agregarLibro("L001", "El Hobbit", "J.R.R. Tolkien", 3);
        pantallaPersonal.agregarLibro("L002", "El Señor de los Anillos", "J.R.R. Tolkien", 2);
        pantallaPersonal.agregarLibro("L003", "El Silmarillion", "J.R.R. Tolkien", 1);

        pantallaPersonal.agregarLibro("L001", "Duplicado", "Autor X", 5);
        pantallaPersonal.agregarLibro("L004", "", "Autor Y", 2);
        pantallaPersonal.agregarLibro("L005", "Libro Negativo", "Autor Z", -1);

        System.out.println("\nCatálogo visto desde la pantalla de consulta (sin recargar):");
        List<CatalogoLibrosGondor.Libro> catalogo = pantallaConsulta.consultarCatalogo();
        for (CatalogoLibrosGondor.Libro libro : catalogo) {
            System.out.println("  " + libro);
        }

        pantallaConsulta.actualizarCantidad("L001", 10);
        System.out.println("\nTras actualizar 'El Hobbit' a 10 ejemplares desde Consulta:");
        for (CatalogoLibrosGondor.Libro libro : pantallaPersonal.consultarCatalogo()) {
            System.out.println("  " + libro);
        }
    }
}
