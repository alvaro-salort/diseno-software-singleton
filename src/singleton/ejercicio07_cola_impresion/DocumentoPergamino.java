package singleton.ejercicio07_cola_impresion;

public class DocumentoPergamino {

    private final String nombreArchivo;
    private final String autor;

    public DocumentoPergamino(String nombreArchivo, String autor) {
        this.nombreArchivo = nombreArchivo;
        this.autor = autor;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "'" + nombreArchivo + "' enviado por " + autor;
    }
}
