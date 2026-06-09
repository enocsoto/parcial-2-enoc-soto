package biblioteca;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import modelo.Libro;
import servicio.Biblioteca;

/**
 * Punto de entrada de la aplicación de consola.
 * Muestra un menú interactivo para gestionar la biblioteca personal.
 */
public class BibliotecaControlador {

    private final Biblioteca biblioteca;
    private final Scanner scanner;

    public BibliotecaControlador() {
        this.biblioteca = new Biblioteca();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        BibliotecaControlador controlador = new BibliotecaControlador();
        controlador.ejecutar();
    }

    /**
     * Ejecuta el menú principal en bucle hasta que el usuario elija salir.
     */
    public void ejecutar() {
        boolean continuar = true;

        System.out.println("=== Biblioteca Personal ===");
        System.out.println("Bienvenido al gestor de libros.\n");

        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    agregarLibro();
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    buscarLibro();
                    break;
                case 4:
                    eliminarLibro();
                    break;
                case 5:
                    System.out.println("\nGracias por usar la biblioteca. ¡Hasta pronto");
                    continuar = false;
                    break;
                default:
                    System.out.println("\nOpción invalida\n");
            }
        }

        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("--- Menú ---");
        System.out.println("1. Agregar libro");
        System.out.println("2. Listar libros");
        System.out.println("3. Buscar por título");
        System.out.println("4. Eliminar por título");
        System.out.println("5. Salir");
    }

    private void agregarLibro() {
        System.out.println("\n--- Agregar libro ---");

        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();
        
        if (titulo.isEmpty()) {
            System.out.println("Error: el título no puede estar vacío.\n");
            return;
        }

        System.out.print("Autor: ");
        String autor = scanner.nextLine().trim();
        
        if (autor.isEmpty()) {
            System.out.println("Error: el autor no puede estar vacío.\n");
            return;
        }

        int anio = leerEntero("Año de publicación: ");
        
        if (anio < 0 || anio > 9999) {
            System.out.println("Error: el año debe estar entre 0 y 9999.\n");
            return;
        }

        System.out.print("Género: ");
        String genero = scanner.nextLine().trim();
        
        if (genero.isEmpty()) {
            System.out.println("Error: el género no puede estar vacío.\n");
            return;
        }

        biblioteca.agregar(new Libro(titulo, autor, anio, genero));
        System.out.println("Libro agregado correctamente.\n");
    }

    private void listarLibros() {
        System.out.println("\n--- Lista de libros ---");
        
        List<Libro> libros = biblioteca.listar();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.\n");
            return;
        }

        for (int i = 0; i < libros.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, libros.get(i));
        }
        
        System.out.println();
    }

    private void buscarLibro() {
        System.out.println("\n--- Buscar por título ---");
        System.out.print("Ingrese el título a buscar: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Error: debe ingresar un título.\n");
            return;
        }

        Libro libro = biblioteca.buscarPorTitulo(titulo);
        
        if (libro != null) {
            System.out.println("Libro encontrado:");
            System.out.println(libro);
        } else {
            System.out.println("No se encontró ningún libro con ese título.");
        }
        
        System.out.println();
    }

    private void eliminarLibro() {
        System.out.println("\n--- Eliminar por título ---");
        System.out.print("Ingrese el título del libro a eliminar: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Error: debe ingresar un título.\n");
            return;
        }

        if (biblioteca.eliminarPorTitulo(titulo)) {
            System.out.println("Libro eliminado correctamente.");
        } else {
            System.out.println("No se encontró ningún libro con ese título.");
        }
        
        System.out.println();
    }

    /**
     * Leer un entero desde la consola con validación.
     * Reintenta si el usuario ingresa texto u otro valor no numérico.
     */
    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine(); // consumir salto de línea pendiente
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
                scanner.nextLine(); // limpiar entrada
            }
        }
    }
}
