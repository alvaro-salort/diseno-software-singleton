package singleton.ejercicio13_catalogo_libros;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CatalogoLibrosGondor {

    private static CatalogoLibrosGondor instancia;

    public static class Libro {
        private final String codigo;
        private final String titulo;
        private final String autor;
        private int cantidadEjemplares;

        public Libro(String codigo, String titulo, String autor, int cantidadEjemplares) {
            this.codigo = codigo;
            this.titulo = titulo;
            this.autor = autor;
            this.cantidadEjemplares = cantidadEjemplares;
        }

        public String getCodigo() {
            return codigo;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }

        public int getCantidadEjemplares() {
            return cantidadEjemplares;
        }

        public void setCantidadEjemplares(int cantidadEjemplares) {
            this.cantidadEjemplares = cantidadEjemplares;
        }

        @Override
        public String toString() {
            return "[" + codigo + "] " + titulo + " - " + autor + " (ejemplares: " + cantidadEjemplares + ")";
        }
    }

    private final Map<String, Libro> catalogo;

    private CatalogoLibrosGondor() {
        this.catalogo = new HashMap<>();
    }

    public static CatalogoLibrosGondor getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoLibrosGondor();
        }
        return instancia;
    }

    public boolean agregarLibro(String codigo, String titulo, String autor, int cantidadEjemplares) {
        if (codigo == null || codigo.trim().isEmpty()) {
            System.out.println("Error: El código del libro no puede estar vacío.");
            return false;
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("Error: El título no puede estar vacío.");
            return false;
        }
        if (cantidadEjemplares < 0) {
            System.out.println("Error: La cantidad de ejemplares no puede ser negativa.");
            return false;
        }
        if (catalogo.containsKey(codigo.trim())) {
            System.out.println("Error: Ya existe un libro con el código '" + codigo + "'.");
            return false;
        }
        Libro libro = new Libro(codigo.trim(), titulo.trim(), autor.trim(), cantidadEjemplares);
        catalogo.put(codigo.trim(), libro);
        System.out.println("Libro agregado: " + libro);
        return true;
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : catalogo.values()) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : catalogo.values()) {
            if (libro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public boolean actualizarCantidad(String codigo, int nuevaCantidad) {
        if (nuevaCantidad < 0) {
            System.out.println("Error: La cantidad no puede ser negativa.");
            return false;
        }
        Libro libro = catalogo.get(codigo);
        if (libro == null) {
            System.out.println("Error: No se encontró un libro con código '" + codigo + "'.");
            return false;
        }
        libro.setCantidadEjemplares(nuevaCantidad);
        System.out.println("Cantidad actualizada para '" + codigo + "': " + nuevaCantidad);
        return true;
    }

    public List<Libro> consultarCatalogo() {
        return new ArrayList<>(catalogo.values());
    }
}
