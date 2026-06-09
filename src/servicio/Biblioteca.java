package servicio;

import java.util.ArrayList;
import java.util.List;

import modelo.Libro;

/**
 * Servicio que gestiona la colección de libros de la biblioteca personal.
 */
public class Biblioteca {

    private final List<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    /**
     * Agrega un libro a la biblioteca.
     */
    public void agregar(Libro libro) {
        libros.add(libro);
    }

    /**
     * Devuelve una copia de la lista de libros
     */
    public List<Libro> listar() {
        return new ArrayList<>(libros);
    }

    /**
     * Busca un libro por título (comparación sin distinguir mayúsculas).
     */
    public Libro buscarPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Elimina un libro por título.
     */
    public boolean eliminarPorTitulo(String titulo) {
        Libro libro = buscarPorTitulo(titulo);
        if (libro != null) {
            libros.remove(libro);
            return true;
        }
        return false;
    }

    /**
     * Indica si la biblioteca está vacía.
     */
    public boolean estaVacia() {
        return libros.isEmpty();
    }
}
