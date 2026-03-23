package java7;

import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    // ─── ATRIBUTO ─────────────────────────────────────────────────────────────

    private ArrayList<Libro> libros; // Lista con todos los libros de la biblioteca

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    public Biblioteca() {
        libros = new ArrayList<>(); // Empezamos con la lista vacía

        // Cargamos algunos libros de ejemplo
        libros.add(new Libro("El Quijote",          "Cervantes",   3));
        libros.add(new Libro("Harry Potter",         "J.K. Rowling",5));
        libros.add(new Libro("El Señor de los Anillos","Tolkien",   2));
        libros.add(new Libro("1984",                 "Orwell",      4));
    }

    // ─── MÉTODOS ─────────────────────────────────────────────────────────────

    // Añade un libro nuevo a la biblioteca
    public void añadir(Libro l) {
        libros.add(l);
        System.out.println("  Libro \"" + l.getTitulo() + "\" añadido correctamente.");
    }

    // Busca un libro por título (búsqueda parcial, no hace falta escribir todo)
    public Libro buscar(String titulo) {
        for (int i = 0; i < libros.size(); i++) {
            // toLowerCase para que no importe si escribes en mayúsculas o minúsculas
            if (libros.get(i).getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                return libros.get(i); // Devolvemos el primer libro que coincida
            }
        }
        return null; // Si no encontramos nada devolvemos null
    }

    // Muestra todos los libros del catálogo
    public void mostrarTodos() {
        if (libros.isEmpty()) {
            System.out.println("  La biblioteca está vacía.");
            return;
        }
        System.out.println("  --- Catálogo completo ---");
        for (int i = 0; i < libros.size(); i++) {
            System.out.println("  " + (i+1) + ". " + libros.get(i));
        }
    }

    // Muestra solo los libros que tienen al menos 1 ejemplar disponible
    public void mostrarDisponibles() {
        System.out.println("  --- Libros disponibles ---");
        boolean hayAlguno = false;
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).disponibles() > 0) {
                System.out.println("  - " + libros.get(i));
                hayAlguno = true;
            }
        }
        if (!hayAlguno) System.out.println("  No hay ningún libro disponible ahora mismo.");
    }

    // ─── MENÚ ────────────────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("         BIBLIOTECA");
            System.out.println("================================");
            System.out.println("  1. Añadir libro");
            System.out.println("  2. Buscar libro");
            System.out.println("  3. Prestar libro");
            System.out.println("  4. Devolver libro");
            System.out.println("  5. Ver todos los libros");
            System.out.println("  6. Ver libros disponibles");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                sc.nextLine(); // Limpiamos el salto de línea del nextInt anterior
                System.out.print("  Título: ");
                String titulo = sc.nextLine();
                System.out.print("  Autor: ");
                String autor = sc.nextLine();
                System.out.print("  Número de ejemplares: ");
                int ej = sc.nextInt();
                añadir(new Libro(titulo, autor, ej));

            } else if (opcion == 2) {
                sc.nextLine();
                System.out.print("  Título a buscar: ");
                String titulo = sc.nextLine();
                Libro encontrado = buscar(titulo);
                if (encontrado != null) System.out.println("  Encontrado: " + encontrado);
                else                    System.out.println("  No se encontró ningún libro con ese título.");

            } else if (opcion == 3) {
                sc.nextLine();
                System.out.print("  Título a prestar: ");
                String titulo = sc.nextLine();
                Libro l = buscar(titulo);
                if (l != null) l.prestar();
                else           System.out.println("  Libro no encontrado.");

            } else if (opcion == 4) {
                sc.nextLine();
                System.out.print("  Título a devolver: ");
                String titulo = sc.nextLine();
                Libro l = buscar(titulo);
                if (l != null) l.devolver();
                else           System.out.println("  Libro no encontrado.");

            } else if (opcion == 5) {
                mostrarTodos();

            } else if (opcion == 6) {
                mostrarDisponibles();

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);
        sc.close();
    }

    // ─── MAIN ────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        new Biblioteca().menu(); // Creamos la biblioteca y arrancamos el menú
    }
}
