package java11;

// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   EJERCICIO — GESTIÓN DE VIDEOCLUB                                  ║
// ║                                                                      ║
// ║  Crea una clase Pelicula con:                                        ║
// ║   - titulo (String)                                                  ║
// ║   - genero (String): "accion", "comedia", "terror", etc.            ║
// ║   - copias (int): copias totales que tiene el videoclub              ║
// ║   - alquiladas (int): cuántas están fuera ahora mismo               ║
// ║   - precioPorDia (double)                                            ║
// ║                                                                      ║
// ║  Métodos:                                                            ║
// ║   - alquilar(): reduce copias disponibles. Solo si hay alguna.       ║
// ║   - devolver(): devuelve una copia                                   ║
// ║   - disponibles(): copias - alquiladas                               ║
// ║                                                                      ║
// ║  Crea una clase Videoclub con ArrayList de películas y métodos:      ║
// ║   - añadir(pelicula)                                                 ║
// ║   - buscarPorTitulo(titulo)                                          ║
// ║   - buscarPorGenero(genero): lista todas de ese género               ║
// ║   - alquilar(titulo, dias): alquila y calcula precio                 ║
// ║   - devolver(titulo)                                                 ║
// ║   - mostrarCatalogo()                                                ║
// ║                                                                      ║
// ║  Menú: 1.Ver catálogo  2.Buscar por género  3.Alquilar              ║
// ║        4.Devolver  5.Añadir película  0.Salir                        ║
// ╚══════════════════════════════════════════════════════════════════════╝

import java.util.ArrayList;
import java.util.Scanner;

// Clase que representa una película del videoclub
class Pelicula {

    private String titulo;
    private String genero;
    private int    copias;       // Total de copias físicas
    private int    alquiladas;   // Cuántas están fuera ahora mismo
    private double precioPorDia; // Precio de alquiler por día

    public Pelicula(String titulo, String genero, int copias, double precioPorDia) {
        this.titulo       = titulo;
        this.genero       = genero;
        this.copias       = copias;
        this.alquiladas   = 0;    // Al principio ninguna está alquilada
        this.precioPorDia = precioPorDia;
    }

    public String getTitulo()       { return titulo; }
    public String getGenero()       { return genero; }
    public int    getCopias()       { return copias; }
    public int    getAlquiladas()   { return alquiladas; }
    public double getPrecioPorDia() { return precioPorDia; }

    // Cuántas copias están disponibles ahora mismo
    public int disponibles() {
        return copias - alquiladas;
    }

    // Alquila una copia si hay alguna disponible
    public boolean alquilar() {
        if (disponibles() <= 0) {
            System.out.println("  No quedan copias disponibles de: " + titulo);
            return false;
        }
        alquiladas++;
        return true;
    }

    // Devuelve una copia si realmente había alguna alquilada
    public boolean devolver() {
        if (alquiladas <= 0) {
            System.out.println("  No hay ninguna copia alquilada de: " + titulo);
            return false;
        }
        alquiladas--;
        return true;
    }

    @Override
    public String toString() {
        return "\"" + titulo + "\" [" + genero + "] - "
             + String.format("%.2f", precioPorDia) + "€/día"
             + " | Disponibles: " + disponibles() + "/" + copias;
    }
}

// Clase principal que gestiona el videoclub
public class Videoclub {

    private ArrayList<Pelicula> peliculas;
    private double totalRecaudado;

    public Videoclub() {
        peliculas     = new ArrayList<>();
        totalRecaudado = 0.0;

        // Catálogo inicial de películas
        peliculas.add(new Pelicula("El Padrino",      "drama",   3, 2.50));
        peliculas.add(new Pelicula("Titanic",          "romance", 4, 2.00));
        peliculas.add(new Pelicula("Matrix",           "accion",  5, 2.50));
        peliculas.add(new Pelicula("El Exorcista",     "terror",  2, 3.00));
        peliculas.add(new Pelicula("Superlópez",       "comedia", 3, 1.50));
        peliculas.add(new Pelicula("Avengers",         "accion",  6, 2.50));
        peliculas.add(new Pelicula("La La Land",       "romance", 2, 2.00));
        peliculas.add(new Pelicula("It",               "terror",  3, 3.00));
    }

    // Busca por título (búsqueda parcial)
    private Pelicula buscarPorTitulo(String titulo) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                return peliculas.get(i);
            }
        }
        return null;
    }

    // Lista todas las películas de un género concreto
    public void buscarPorGenero(String genero) {
        System.out.println("  --- Películas de género: " + genero + " ---");
        boolean hayAlguna = false;
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getGenero().equalsIgnoreCase(genero)) {
                System.out.println("  - " + peliculas.get(i));
                hayAlguna = true;
            }
        }
        if (!hayAlguna) System.out.println("  No hay películas de ese género.");
    }

    // Alquila una película y calcula el precio total por los días indicados
    public void alquilar(String titulo, int dias) {
        Pelicula p = buscarPorTitulo(titulo);
        if (p == null) {
            System.out.println("  Película no encontrada.");
            return;
        }
        if (p.alquilar()) { // alquilar() devuelve true si había copias disponibles
            double precio = p.getPrecioPorDia() * dias;
            totalRecaudado += precio;
            System.out.printf("  Alquiler de \"%s\" por %d días: %.2f€%n",
                    p.getTitulo(), dias, precio);
        }
    }

    // Devuelve una copia de la película
    public void devolver(String titulo) {
        Pelicula p = buscarPorTitulo(titulo);
        if (p == null) {
            System.out.println("  Película no encontrada.");
            return;
        }
        if (p.devolver()) {
            System.out.println("  Devolución de \"" + p.getTitulo() + "\" realizada. Disponibles: " + p.disponibles());
        }
    }

    // Muestra todo el catálogo
    public void mostrarCatalogo() {
        System.out.println("  --- Catálogo completo ---");
        for (int i = 0; i < peliculas.size(); i++) {
            System.out.println("  " + (i+1) + ". " + peliculas.get(i));
        }
    }

    // ─── MENÚ ────────────────────────────────────────────────────────────────

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n================================");
            System.out.println("          VIDEOCLUB");
            System.out.println("================================");
            System.out.println("  1. Ver catálogo completo");
            System.out.println("  2. Buscar por género");
            System.out.println("  3. Alquilar película");
            System.out.println("  4. Devolver película");
            System.out.println("  5. Añadir película al catálogo");
            System.out.println("  6. Ver recaudación total");
            System.out.println("  0. Salir");
            System.out.println("================================");
            System.out.print("  Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                mostrarCatalogo();

            } else if (opcion == 2) {
                sc.nextLine();
                System.out.print("  Género (accion/comedia/terror/romance/drama): ");
                String genero = sc.nextLine();
                buscarPorGenero(genero);

            } else if (opcion == 3) {
                sc.nextLine();
                System.out.print("  Título de la película: ");
                String titulo = sc.nextLine();
                System.out.print("  Número de días: ");
                int dias = sc.nextInt();
                alquilar(titulo, dias);

            } else if (opcion == 4) {
                sc.nextLine();
                System.out.print("  Título a devolver: ");
                String titulo = sc.nextLine();
                devolver(titulo);

            } else if (opcion == 5) {
                sc.nextLine();
                System.out.print("  Título: ");
                String titulo = sc.nextLine();
                System.out.print("  Género: ");
                String genero = sc.nextLine();
                System.out.print("  Número de copias: ");
                int copias = sc.nextInt();
                System.out.print("  Precio por día: ");
                double precio = sc.nextDouble();
                peliculas.add(new Pelicula(titulo, genero, copias, precio));
                System.out.println("  Película añadida correctamente.");

            } else if (opcion == 6) {
                System.out.printf("  Total recaudado: %.2f€%n", totalRecaudado);

            } else if (opcion == 0) {
                System.out.println("  ¡Hasta luego!");

            } else {
                System.out.println("  Opción no válida.");
            }

        } while (opcion != 0);
        sc.close();
    }

    public static void main(String[] args) {
        new Videoclub().menu();
    }
}
